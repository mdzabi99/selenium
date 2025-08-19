package Pavan_sir;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_handle {

	public static void main(String[] args) 
	{
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		String s=driver.getWindowHandle();
		System.out.println("Parent window id is : "+s);

		driver.manage().window().maximize();
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.navigate().to("https://www.youtube.com");
		String y=driver.getWindowHandle();
		Set<String> windows=driver.getWindowHandles();
		
		
		List<String> ids=new ArrayList<>(windows);
		
		for (String id : ids) 
		{
			if(id==y)
			{
				driver.switchTo().window(id);
			}
		}
		String c=driver.getWindowHandle();
		
		System.out.println("wedriver changed to child window id is : "+c);	
		
		
		

		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.navigate().to("https://www.flipkart.com");

		String f=driver.getWindowHandle();
		driver.switchTo().window(f);
		
		
		
		
		
		
	}

}
