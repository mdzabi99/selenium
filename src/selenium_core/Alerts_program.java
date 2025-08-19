package selenium_core;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts_program 
{
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	driver.manage().window().maximize();
 WebElement simple_alert=	driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
simple_alert.click();	
 Thread.sleep(2000);
	Alert al=driver.switchTo().alert();
	al.accept();
	WebElement confirm_alert=	driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
	confirm_alert.click();		
	Thread.sleep(2000);
	al.dismiss();
	WebElement prompt_alert=	driver.findElement(By.xpath("//button[text()='Click for JS Prompt']"));
	prompt_alert.click();	
	Thread.sleep(2000);
	al.sendKeys("hello");
	System.out.println(al.getText());
	al.accept();
}
}
