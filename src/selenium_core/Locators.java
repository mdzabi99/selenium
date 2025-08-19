package selenium_core;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.Duration;
import java.util.Set;
import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Locators 
{

	public static void main(String[] args)  throws Exception
	{
		 ChromeOptions opt=new ChromeOptions();
	     opt.setAcceptInsecureCerts(true);
     ChromeDriver driver=new ChromeDriver(opt);
    
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.get("https://www.facebook.com/");
     driver.manage().window().maximize();
     // findElement with ID Locator
     driver.findElement(By.id("email")).sendKeys("mdjabi99@gmail.com");
    // findElement with name Locator
     driver.findElement(By.name("pass")).sendKeys("Boi@123$*");
    // findElement with x-path Locator
     driver.findElement(By.xpath("//div[@class='_9lsb _9ls8']")).click();
	 driver.findElement(By.xpath("//button[@type='submit']")).click();
	// findElement with class Locator
 
	 WebElement frame=   driver.findElement(By.xpath("//iframe[@id='captcha-recaptcha' and @height='337.9750061035156']"));
	 driver.switchTo().frame(frame);
	 driver.switchTo().frame(0);
 
 
  WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(15));
WebElement myele=  mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class, 'recaptcha-checkbox-border')])[1]")));
  myele.click();

  
  
	}

	}
  
/*  
  Thread.sleep(60000); // Adjust time as needed

  // Get all cookies
  Set<Cookie> cookies = driver.manage().getCookies();

  // Create a file to store cookies
  File file = new File("facebook_cookies.txt");
  BufferedWriter writer = new BufferedWriter(new FileWriter(file));

  for (Cookie ck : cookies) {
      writer.write(
              ck.getName() + ";" +
              ck.getValue() + ";" +
              ck.getDomain() + ";" +
              ck.getPath() + ";" +
              ck.getExpiry() + ";" +
              ck.isSecure());
      writer.newLine();
  }

  writer.close();
  driver.navigate().refresh();
 
  
  
  
  
  
  
  
  
     
//     WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(
//             By.xpath("//div[contains(@class, 'recaptcha-checkbox-border')]")));
//     checkbox.click();
//  driver.switchTo().defaultContent();
  
    /* List<WebElement> captchaFrames = driver.findElements(By.cssSelector("iframe[title='reCAPTCHA']"));

     if (!captchaFrames.isEmpty()) {
         driver.switchTo().frame(captchaFrames.get(0));
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(
             By.cssSelector("div.recaptcha-checkbox-border")));
         checkbox.click();
         driver.switchTo().defaultContent();
     } else {
         System.out.println("✅ CAPTCHA not present — skipping.");
     }*/

  
	
