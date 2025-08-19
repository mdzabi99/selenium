package Pavan_sir;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FileUpload 
{

	public static void main(String[] args) 
	{


		System.setProperty("webdriver.edge.driver", "C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\configurations\\msedgedriver.exe");
		
		WebDriver driver=new EdgeDriver();
	//driver.get("http://demo.nopcommerce.com/");
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

  WebElement we=driver.findElement(By.xpath("//form[@class='oxd-form']"));
 // driver.switchTo().frame(we);

	driver.findElement(By.cssSelector("input.oxd-input[name='username']")).sendKeys("Admin");
    driver.findElement(By.cssSelector("input.oxd-input[name='password']")).sendKeys("admin123");
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    
    driver.findElement(By.xpath("( //*[@role='presentation' and  name()='svg' ])[2]")).click();
    
    driver.findElement(By.xpath("//ul//li/a[normalize-space(text())='Corporate Branding']")).click();
    
    WebElement upload=driver.findElement(By.xpath("(//input[@type='file'])[1]"));
    
    String file="C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\file_upload\\BalaVardhan_QA_Resume.pdf";
    String File="C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\file_upload\\md_jabivulla_ASE.pdf";
   
    
    //Approach one 
    
   // upload.sendKeys("C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\file_upload\\BalaVardhan_QA_Resume.pdf");
    upload.sendKeys(File);
    WebElement wg=driver.findElement(By.xpath("(//div[@class='oxd-file-input-div'])[1]"));
    
        System.out.println(" File is sucessfully uploaded : "+ wg.getText());
   //Approach two for multiple files 
        
       // upload.sendKeys(File+ \n + file);
    

	
	}

}
