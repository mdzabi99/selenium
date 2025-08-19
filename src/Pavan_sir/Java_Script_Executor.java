package Pavan_sir;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Java_Script_Executor {

	public static void main(String[] args) throws InterruptedException {
	
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com");
			driver.manage().window().maximize();

			//sroll ing the web page to the end 
			
			JavascriptExecutor js=(JavascriptExecutor)driver;
			
			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			
			//using explicit wait
			driver.get("https://www.flipkart.com");
			WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
			WebElement wb=driver.findElement(By.xpath("//a[text()='Contact Us']"));
			mywait.until(ExpectedConditions.visibilityOf(wb));
			wb.click();
			
			//scrolling the page for a specific web Element
			driver.get("https://www.myntra.com");
			WebElement rr=	driver.findElement(By.xpath("//a[normalize-space(text())='ONLINE SHOPPING']"));
		    js.executeScript("arguments[0].scrollIntoView();",rr);
			
			
               //sroll ing the web page to the starting			
			Thread.sleep(2000);
			js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
			driver.get("https://www.ajio.com");
		
			//scrolling the page by using pixcels
			
			System.out.println(js.executeScript("return window.pageYOffset;"));
			Thread.sleep(2000);
			js.executeScript("window.scrollBy(0,1500)");
			
	}

}
