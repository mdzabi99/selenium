package selenium_core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames 
{
public static void main(String[] args) {
	
	
	
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://the-internet.herokuapp.com/nested_frames");
	 driver.switchTo().frame("frame-top");
	 driver.switchTo().frame("frame-left");
      WebElement WE=	driver.findElement(By.xpath("//body[normalize-space(text())='LEFT']"));
	  System.out.println(WE.getText());
	  driver.switchTo().defaultContent();
	  
	  driver.switchTo().frame("frame-top");
		 driver.switchTo().frame("frame-middle");
	
		 WebElement WC=	driver.findElement(By.xpath("//html/body/div[text()='MIDDLE']"));
		 System.out.println(WC.getText());
		 
		 driver.switchTo().defaultContent();
		 driver.switchTo().frame("frame-top");

		 WebElement s=	driver.findElement(By.xpath("//frame[@name='frame-right']"));

		 driver.switchTo().frame(s);	 
		 
		 WebElement WR=	driver.findElement(By.xpath("//body[normalize-space(text())='RIGHT']"));
		  System.out.println(WR.getText()); 
		  
		  driver.switchTo().defaultContent();
		  
			
			 driver.switchTo().frame("frame-bottom");
			
			 WebElement v=	driver.findElement(By.xpath("//body[normalize-space(text())='BOTTOM']"));
			 System.out.println(v.getText());


}
}
