package Pavan_sir;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class claender {

	public static Month convertMonth(String month) {
		HashMap<String, Month> monthMap = new HashMap<>();

		monthMap.put("January", Month.JANUARY);
		monthMap.put("February", Month.FEBRUARY);
		monthMap.put("March", Month.MARCH);
		monthMap.put("April", Month.APRIL);
		monthMap.put("May", Month.MAY);
		monthMap.put("June", Month.JUNE);
		monthMap.put("July", Month.JULY);
		monthMap.put("August", Month.AUGUST);
		monthMap.put("September", Month.SEPTEMBER);
		monthMap.put("October", Month.OCTOBER);
		monthMap.put("November", Month.NOVEMBER);
		monthMap.put("December", Month.DECEMBER);

		Month vmonth = monthMap.get(month);
		if (vmonth == null) {
			throw new IllegalArgumentException("Invalid month: " + month);
		}
		return vmonth;
	}

	static void select_Date(WebDriver driver, String Req_Year, String Req_Month, String Req_Day)
			throws InterruptedException {

		// selecting Year

		boolean b = true;
		while (b) {
			driver.findElement(By.xpath("//a/span[text()='Next']")).click();
			String Display_year = driver.findElement(By.xpath("//div//span[contains(text(), '20')]")).getText()
					.toString();
			if (Req_Year.equals(Display_year)) {
				System.out.println("Expected year is selected : "
						+ driver.findElement(By.xpath("//div//span[contains(text(), '20')]")).getText().toString());
				b = false;
			}

		}

		// selecting Month
		while (true) {
			String Display_month = driver.findElement(By.xpath("//div//span[@class='ui-datepicker-month']")).getText();
			Month CurrentMonth = convertMonth(Display_month);

			Month ExpectedMonth = convertMonth(Req_Month);

			int result = ExpectedMonth.compareTo(CurrentMonth);
			
			if (result < 0) {
				driver.findElement(By.xpath("//span[text()='Prev']")).click();
			} else if (result > 0) {
				driver.findElement(By.xpath("//span[text()='Next']")).click();
			}

			else {
				break;
			}
			Thread.sleep(1000);
		}

		// selecting Date

		List<WebElement> dates = driver.findElements(By.xpath("//table//td[@data-handler='selectDay']"));
		boolean c = true;
		while (c)
		{
			for (WebElement date : dates) 
			{
				if (date.getText().toString().equals(Req_Day)) 
				{
					date.click();
					c = false;
					
				}
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.setAcceptInsecureCerts(true);

		WebDriver driver = new ChromeDriver(opt);
		driver.navigate().to("https://jqueryui.com/datepicker/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frame);

		String Req_Year = "2026";
		String Req_Month = "March";
		String Req_Day = "18";

		driver.findElement(By.xpath("//input[@id='datepicker']")).click();

		claender.select_Date(driver, Req_Year, Req_Month, Req_Day);
	}

}
