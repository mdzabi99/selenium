package selenium_core;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

public class x_path
{
public static void main(String[] args) 
{

	
	
/*	DesiredCapabilities ds=new DesiredCapabilities();
	ds.setAcceptInsecureCerts(true);
	WebDriver driver =new ChromeDriver(ds); */
	
	ChromeOptions options = new ChromeOptions();
	options.setAcceptInsecureCerts(true);
	WebDriver driver = new ChromeDriver(options);

	
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
/*      driver.navigate().to("https://www.myntra.com");
    //locating child web element by using parent
       driver.findElement(By.xpath("(//div[@class='desktop-navLink']/child::a)[7]")).click();  
    
      driver.navigate().back();
        driver.manage().window().maximize(); 
       
*/       driver.get("https://www.testautomationpractice.blogspot.com/");
      
        
        
       // locating sibling element by using /following-sibling::
       driver.findElement(By.xpath("//label[@for='textbox']/following-sibling::input[@placeholder='Enter Name']")).sendKeys("MD Jabivulla");
       
       driver.findElement(By.xpath("//label[@for='textbox']/preceding-sibling::input[@placeholder='Enter EMail']")).sendKeys("mdjabi99@gmail.com");
       
       
      //normal xpath
       driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("8688468696");
       
  driver.findElement(By.xpath("//input[@class='form-check-input']/following-sibling::label[text()='Male']")).click();
  // locating descendant element by using /ancestor tag
  driver.findElement(By.xpath("//div[@class='form-check form-check-inline']/descendant::label[@for='female']")).click();
  
  //driver.findElement(By.xpath("(//div[@class='form-check form-check-inline'])[3]")).click();
       
   List<WebElement> ee= driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
   
  /* for(int i=0; i<ee.size(); i++)
   {
	   
	   if (i>4)
	   {
	   System.out.println(ee.get(i).toString());
	   ee.get(i).click();
	   }
   }
   
   for(int i=0; i<ee.size(); i++)
   {
	   System.out.println(ee.get(i).toString());
	   ee.get(i).click();
	   
	   if (i<2)
	   {
	   break;
	   }}
   */
   
   
   
   
   
}
}
