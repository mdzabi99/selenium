package Pavan_sir;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class KeyBoard_Actions 
{
public static void main(String[] args)
{
	
	ChromeOptions options=new ChromeOptions();
	options.addExtensions();
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.navigate().to("https://text-compare.com/");
	driver.manage().window().maximize();	
		
	driver.findElement(By.xpath("//textarea[1]")).sendKeys("hello");
	
	
	Actions act=new Actions(driver);
	
	act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
	
	act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
	// act.sendKeys(Keys.TAB).perform();
	driver.findElement(By.xpath("//textarea[@id='inputText2']")).click();

	act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	
	
	
}
}
