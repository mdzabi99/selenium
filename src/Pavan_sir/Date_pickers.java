package Pavan_sir;

import java.time.*;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Date_pickers {

	public static void main(String[] args) throws InterruptedException {
		// driver.get("https://blazedemo.com/");
		// driver.get("https://www.testautomationpractice.blogspot.com/");
		// driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");
//************************************* date Picker Approch one ***************************//
		String req_year = "2026";
		String req_Month = "February";
		String req_Day = "14";

		ChromeOptions opt = new ChromeOptions();
		opt.setAcceptInsecureCerts(true);

		WebDriver driver = new ChromeDriver(opt);

	    driver.get("https://dummy-tickets.com/buyticket");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Hotel']")).click();

		driver.findElement(By.xpath("(//input[@name='city[]' and @type='text'])[1]")).sendKeys("Abu Dhabi");
		driver.findElement(By.xpath("//input[@placeholder='Check In Date']")).click();
             // selecting Year
		boolean b = true;
		while (b) {
			driver.findElement(By.xpath("//a/span[text()='Next']")).click();
			String Display_year = driver.findElement(By.xpath("//div//span[contains(text(), '20')]")).getText()
					.toString();
			if (req_year.equals(Display_year)) {
				System.out.println("Expected year is selected : "
						+ driver.findElement(By.xpath("//div//span[contains(text(), '20')]")).getText().toString());
				b = false;
			}

		}
        // selecting Month
		WebElement month = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select sc = new Select(month);
		sc.selectByVisibleText("Feb");

		month = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		sc = new Select(month);
		System.out.println("Expected Date is selected : " + sc.getFirstSelectedOption().getText().toString());
        // selecting Date
		WebElement Expected_date = driver.findElement(By.xpath("//td/a[@data-date='14']"));
		System.out.println("Expected Date is selected : " + Expected_date.getText().toString());

		Expected_date.click();
	
/* ******************************************** approach two **********************************************
		
		 driver.navigate().to("https://jqueryui.com/datepicker/");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.manage().window().maximize();
	WebElement frame=	 driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
	driver.switchTo().frame(frame);
		 driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("01/01/2025");*/

		// ******************************************** approach three **********************************************
			}

}
