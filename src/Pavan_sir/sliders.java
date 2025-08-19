package Pavan_sir;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sliders 
{

	private static WebElement min_slider;

	public static void main(String[] args) throws InterruptedException 
	{

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.navigate().to("https://www.jqueryscript.net/demo/text-shadow-css-generator/");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		Actions act=new Actions(driver);
		WebElement ss=driver.findElement(By.xpath("//input[@type='range' and @value='1']"));
		
		
		
		System.out.println(ss.getLocation());
           /*************** handling Horizontal slider   *****************************/
		act.dragAndDropBy(ss, 100, 0).build().perform();

		WebElement cc=	 driver.findElement(By.xpath("//input[@id='blur']"));
		
		System.out.println(cc.getLocation());
		Thread.sleep(2000);
		act.dragAndDropBy(cc, 0, 50).build().perform();
		/****************** handling vertical slider ******************************/

		driver.navigate().to("https://simeydotme.github.io/jQuery-ui-Slider-Pips/#styling-circles");
		WebElement eee=driver.findElement(By.xpath("//*[@id=\"example-vertical\"]/h3/a"));
		WebElement vs=driver.findElement(By.xpath("(//span[@style='bottom: 0%;' and @tabindex='0'])[1]"));
		js.executeScript("arguments[0].scrollIntoView();", eee);
		Thread.sleep(2000);
		 System.out.println("Slider location: " + vs.getLocation());
		 act.dragAndDropBy(vs, 0, -100).build().perform();

		
	}

}


/*
 If you want to move to a specific value, calculate offset based on slider width or height:
 --------------------------------------------------------------------------------------------- 
  int sliderWidth = sliderElement.getSize().width;
int targetPercent = 50; // Example: go to 50%

int xOffset = (sliderWidth * targetPercent) / 100;

--------------------------------------------------------------------------------------------
Slider location: (383, 12334)=(x,y)
Negative Y = move UP, Positive Y = move DOWN
------------------------------------------------------------
| You Want to Move...     | Use This Code                  |
| ----------------------- | ------------------------------ |
| Horizontal Slider Right | `dragAndDropBy(handle, +X, 0)` |
| Horizontal Slider Left  | `dragAndDropBy(handle, -X, 0)` |
| Vertical Slider Up      | `dragAndDropBy(handle, 0, -Y)` |
| Vertical Slider Down    | `dragAndDropBy(handle, 0, +Y)` |
------------------------------------------------------------

--------------------------------------------------------------------------------------------------------------
| Slider Type    | Direction    | Syntax                        | Example                                    |
| -------------- | ------------ | ----------------------------- | ------------------------------------------ |
| **Horizontal** | Left ↔ Right | `dragAndDropBy(handle, x, 0)` | `act.dragAndDropBy(handle, 50, 0)` (right) |
| **Vertical**   | Up ↕ Down    | `dragAndDropBy(handle, 0, y)` | `act.dragAndDropBy(handle, 0, -50)` (up)   |
--------------------------------------------------------------------------------------------------------------


*/
