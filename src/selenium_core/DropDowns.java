package selenium_core;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDowns {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();

		WebElement Option = driver.findElement(By.xpath("//select[@id='drop1']"));
		Select sc = new Select(Option);
		// 1 using select by visible text
		sc.selectByVisibleText("doc 1");
		Thread.sleep(2000);
		// 2 using select by value
		sc.selectByValue("jkl");
		Thread.sleep(2000);
		// 3 using select by index
		sc.selectByIndex(3);

		// 4 using getFirstSelectedOption
		WebElement el = sc.getFirstSelectedOption();
		System.out.println("retuns first selected Options  in single dropdown = " + el.getText());

		WebElement Opt = driver.findElement(By.id("multiselect1"));
		Select sec = new Select(Opt);
		// 5 using getOptions
		List<WebElement> pt = sec.getOptions();
		System.out.println("Total No Of Drop Down Options in multiple drop down = " + pt.size());

		for (WebElement dropdowns : pt) {
			dropdowns.click();

		}
		//6 using getAllSelectedOptions
		List<WebElement> ele = sec.getAllSelectedOptions();
		for (WebElement webElement : ele) {
			System.out.println("select multiple9 Drop Down : " + webElement.getText());
		}

		
		List<WebElement> e = sec.getAllSelectedOptions();
		for (WebElement d : e) {
			System.out.println(d.getText());
		}

		// 7 using deselect by index
		Thread.sleep(2000);
		sec.deselectByIndex(0);
		// 8 using deselect by value
		sec.deselectByValue("audix");
		Thread.sleep(2000);
		// 9 using deselect by visible text
		sec.deselectByVisibleText("Hyundai");
		Thread.sleep(2000);
		// 10 using deselct all
		sec.deselectAll();
	}

}
