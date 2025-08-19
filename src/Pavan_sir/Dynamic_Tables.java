package Pavan_sir;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Dynamic_Tables {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Venkatesh\\eclipse-workspace\\live_tech\\configurations\\chromedriver.exe");

		ChromeOptions opt = new ChromeOptions();
		opt.setAcceptInsecureCerts(true);

		WebDriver driver = new ChromeDriver(opt);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		List<WebElement> Departure = driver.findElements(By.xpath("//select[@name='fromPort']/option"));

		for (WebElement Depart : Departure) {
			if (Depart.getText().equals("Mexico City")) {
				Depart.click();
				break;
			}
		}

		List<WebElement> destination = driver.findElements(By.xpath("//select[@name='toPort']//option"));

		for (WebElement Destinations : destination) {
			if (Destinations.getText().equals("Berlin")) {
				Destinations.click();
				break;
			}
		}

		driver.findElement(By.xpath("//input[@type='submit']")).click();

		// storing all rows
		List<WebElement> rows = driver.findElements(By.xpath("//tbody/tr"));

		int R = rows.size();
		// storing all the columns
		List<WebElement> columns = driver.findElements(By.xpath("//table[@class='table']//tr"));
		int C = columns.size();

		System.out.println("Row size " + R + "\n" + "column size " + C);
// printing Header
		List<WebElement> Header = driver.findElements(By.xpath("//table[@class='table']//th"));
		for (WebElement Head : Header) {
			System.out.printf("%-20s|", Head.getText());
		}
		System.out.println(" ");
   // reading Table cell Values
		for (int i = 1; i <= R; i++) {
			for (int j = 1; j <= C; j++) {
				// ******* Aprroach one ********
				String cellvalues = driver
						.findElement(By.xpath("//table[@class='table']//tr[" + i + "]//td[" + j + "]")).getText();
				System.out.printf("%-20s|", cellvalues);

			}
			System.out.println(" ");
		}

		boolean Ele_found = false;
		for (int i = 1; i <= R; i++) {
			for (int j = 1; j <= C; j++) {

				String cellvalue = driver.findElement(By.xpath("//table[@class='table']//tr[" + i + "]//td[" + j + "]"))
						.getText();

				if (cellvalue.equalsIgnoreCase("$200.98")) {
					driver.findElement(By.xpath("//table[@class='table']//tr[3]//td[1]/input[@type='submit']")).click();
					Ele_found = true;
					break;
				}

			}
			System.out.println(" ");
			if (Ele_found) {
				break; // break outer loop
			}
		}

		// entering Name

		driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("MD ZABI");

		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("moosapet");

		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Hyderabad");
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Telangana");

		driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("521301");
		WebElement EE = driver.findElement(By.xpath("//select[@id='cardType']"));
		Select sc = new Select(EE);

		sc.selectByValue("amex");
		driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("555555555555");
		driver.findElement(By.xpath("//input[@id='creditCardMonth']")).sendKeys("12");
		driver.findElement(By.xpath("//input[@id='creditCardYear']")).sendKeys("2024");
		driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("MD ZABI");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();

		String G = driver.getTitle();
		System.out.println("Title of the Web Page is : " + G);

		String MSG = driver.findElement(By.tagName("h1")).getText();

		System.out.println(MSG);

		if (MSG.equals("Thank you for your purchase today!")) {
			System.out.println("This " + G + " Web Application is successfully Automated ");
		} else {
			System.out.println("This " + G + " Web Application is not Automated correctly Please ReTest Once Again ");

		}

	}
}

/*
 * **** Approach two ***** String cellValue =
 * rows.get(i).findElements(By.xpath("//table[@class='table']//td")).get(j).
 * getText(); System.out.print(cellValue+ " ");
 * 
 * 
 * /* **** Approach three ***** /*
 *  for (WebElement row : rows) 
 *  {
 *  for (WebElement cell : columns) 
 * { // Print the text in each cell
 * System.out.print(cell.getText() + "\t"); 
 * } System.out.println(); // Newline
 * after each row }
 * 
 */
