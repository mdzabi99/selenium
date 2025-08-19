package Pavan_sir;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagination_Table
{

	public static void main(String[] args) 
	{

    WebDriver driver=new ChromeDriver();
    driver.get("https://testautomationpractice.blogspot.com/");
    
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  // selecting no of pages
    List< WebElement> Pages=driver.findElements(By.xpath("//ul[@class='pagination']//a"));
    int l=Pages.size();
 // selecting no of rows
		 List< WebElement> Rows=	driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));
		 int R=Rows.size();
		 System.out.println("Rows size in the Table : "+ R);
		 // selecting no of columns
		 List< WebElement> Col=	driver.findElements(By.xpath("//table[@id='productTable']//td/input"));
		 int C=Col.size();
		 System.out.println("columns size in the Table : "+ C);
        //Reading Table Header
       List<WebElement> header=    driver.findElements(By.xpath("//table[@id='productTable']//th"));
           for (WebElement head : header) {
			System.out.printf("%-20s",head.getText().toString());
		}
           
           
         System.out.println(" ");  
		 
		
         //Reading Table cell Values in each page
		 for(int p=1; p<=l; p++)
			{
		  
			 driver.findElement(By.xpath("(//ul[@class='pagination']//a)["+p+"]")).click();
				 
			 for(int r=1; r<=R; r++)
			 {
				 for(int c=1; c<C; c++)
				 {
					  WebElement  cellvalue=driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]/td["+c+"]"));
					  System.out.printf("%-20s",cellvalue.getText().toString());
					  driver.findElement(By.xpath("(//td/input[@type='checkbox'])["+r+"]")).click();
				 }
				 System.out.println(" ");
			 }
			 System.out.println("*******************************************");
				
			}
			
		 


	}

}
