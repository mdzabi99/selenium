package Pavan_sir;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class dropdowns {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Venkatesh\\eclipse-workspace\\live_tech\\configurations\\chromedriver.exe");

		System.out.println("******select Dropdown ****");

		ChromeOptions opt = new ChromeOptions();
		opt.setAcceptInsecureCerts(true);

		WebDriver driver = new ChromeDriver(opt);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.testautomationpractice.blogspot.com/");
		WebElement downs = driver.findElement(By.xpath("//option[@value='usa']/parent::select[@id='country']"));

		Select sc = new Select(downs);

		sc.selectByValue("uk");

		Thread.sleep(2000);

		sc.selectByVisibleText("Canada");
		Thread.sleep(2000);
		sc.selectByIndex(3);

		List<WebElement> dropdowns = sc.getOptions();
		System.out.println("***************************");

		System.out.println("Total no drop downs available " + dropdowns.size());
		System.out.println("***************************");

		for (WebElement op : dropdowns) {
			System.out.println(op.getText().toString());
		}

		
		}

		/*
		 * System.out.println("***************************");
		 * System.out.println("******bootstrap Dropdown ****");
		 * System.out.println("***************************");
		 * driver.navigate().to("https://www.google.com/");
		 * driver.manage().window().maximize();
		 * driver.findElement(By.xpath("//div[@class='a4bIc']/child::textarea")).
		 * sendKeys("hello"); driver.findElement(By.
		 * xpath("//div[@class='wM6W7d']/span[normalize-space(text())='Hello Guru Prema Kosame']"
		 * )).click();
		 * 
		 */

	}


