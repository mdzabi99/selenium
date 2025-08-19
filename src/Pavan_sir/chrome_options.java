package Pavan_sir;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class chrome_options 
{
public static void main(String[] args) 
{
	     ChromeOptions options =new ChromeOptions();
	     File path=new File("C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\Extensions\\uBlock-Origin-Chrome-Web-Store.crx");
	     options.addExtensions(path);

     WebDriver driver=new ChromeDriver(options);
     driver.get("https://text-compare.com");
     
  //   driver.get("https://www.cricbuzz.com");
     driver.manage().window().maximize();
     // driver.switchTo().frame("textCompareForm");

      WebElement frame=driver.findElement(By.xpath("//textarea[@id='inputText1']"));frame.click();
      System.out.println(frame.getText());
       frame.sendKeys("hello");

       Actions act=new Actions(driver);
      
       act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
       act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
       WebElement fre=driver.findElement(By.xpath("//textarea[@id='inputText2']"));
       
       
      // fre.click();
       act.sendKeys(Keys.TAB);
       act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
       
       
}
}
