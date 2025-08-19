package selenium_core;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class mouse_Actions 
{
public static void main(String[] args) throws InterruptedException 
{
	
	
	ChromeOptions options=new ChromeOptions();
	options.setAcceptInsecureCerts(true);
	ChromeDriver driver=new ChromeDriver(options);
	driver.manage().window().maximize();
	
	driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick2");
	 driver.switchTo().frame("iframeResult");
 WebElement radio=driver.findElement(By.xpath("//p[@id='demo']"));

 
 Actions act=new Actions(driver);
 //using double click method
 act.doubleClick(radio).build().perform();
System.out.println("text is double clicked");
 driver.get("https://www.testautomationpractice.blogspot.com/");
 JavascriptExecutor js=(JavascriptExecutor)driver;

 WebElement we=driver.findElement(By.xpath("//button[@class='dropbtn']"));
 
 Thread.sleep(2000);
 //move to element
 act.moveToElement(we).build().perform();
 System.out.println("cursor is moved to the WebElement");
 
 WebElement butoon=driver.findElement(By.xpath("//button[text()='Copy Text']"));
 js.executeScript("arguments[0].scrollIntoView();", butoon);
       
 
   //double click
     act.doubleClick(butoon).build().perform();
     System.out.println("text is double clicked");

    WebElement drag=driver.findElement(By.xpath("//p[text()='Drag me to my target']"));
    WebElement drop =driver.findElement(By.xpath("//div[@id='droppable']"));
    
    //drag and drop
    act.dragAndDrop(drag, drop).build().perform();
    
    System.out.println("Element  is draged to the drop box");

    Thread.sleep(2000);
    driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
   
    WebElement ww=driver.findElement(By.xpath("//span[text()='right click me']"));
    Thread.sleep(2000);
    
    //right click
    act.contextClick(ww);
    System.out.println("Element  is Right is clicked");

 
    
    
    
    
    
    
    
    
    
   
     
}
}
