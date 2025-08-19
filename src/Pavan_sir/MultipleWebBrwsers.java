package Pavan_sir;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MultipleWebBrwsers 
{

	public static void main(String[] args) 
	{
		WebDriver driver=null;
    
		String browser[]=new String[3];
	       browser[0]="chrome";
	     browser[1]="edge";
	     browser[2]="firefox";
		
    // String browser[]= {"chrome","edge","firefox"};

    
    
     for(int i=0; i<browser.length; i++)
     {
    	 if (browser[i].equalsIgnoreCase("chrome"))
    	 {
    		 System.setProperty("webdriver.chrome.driver", "C:\\Users\\Venkatesh\\eclipse-workspace\\live_tech\\configurations\\chromedriver.exe");
    		  driver=new ChromeDriver();
    		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    		  driver.navigate().to("https://www.google.com");
    		
    	 }
    	 else if (browser[i].equalsIgnoreCase("edge"))
    	 {
    		 System.setProperty("webdriver.edge.driver", "C:\\Users\\Venkatesh\\eclipse-workspace\\live_tech\\configurations\\msedgedriver.exe");
               driver= new EdgeDriver();
     		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

               driver.navigate().to("https://www.flipkart.com");
             
    	 }
    	 else if (browser[i].equalsIgnoreCase("firefox"))
    	 {
    		 System.setProperty("webdriver.gecko.driver", "C:\\Users\\Venkatesh\\eclipse-workspace\\live_tech\\configurations\\geckodriver.exe");
    		 FirefoxOptions opt=new FirefoxOptions(); 
    		 opt.setAcceptInsecureCerts(true);
    		 driver =new FirefoxDriver(opt);
                     
            		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                      driver.get("https://www.firefox.com");
    		 
    	 }

         
     }
     
		

	}

}
