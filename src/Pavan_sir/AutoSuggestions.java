package Pavan_sir;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Venkatesh\\eclipse-workspace\\selenium_core\\configurations\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.youtube.com");
		driver.get("https://www.youtube.com");
		driver.manage().window().maximize();
		driver.findElement(By.name("search_query")).sendKeys("SDET QA");
		//storing all the Auto suggesstions in a search Box web element
		List<WebElement> search_Box=driver.findElements(By.xpath("//div[@role='listbox' and @id='i0']/div[@role='presentation']"));
		
		for (WebElement AllElements : search_Box)
		{
			System.out.println(AllElements.getText()+ "  "+ AllElements.getTagName());
			if (AllElements.getText().equalsIgnoreCase("sdet qa selenium with java"))
			{
				AllElements.click();
				break;
			}
		}
		
		
		

	}

}
