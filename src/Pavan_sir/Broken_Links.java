package Pavan_sir;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Links {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("http://www.deadlinkCity.com");

		int count = 0;
		driver.manage().window().maximize();
		List<WebElement> ele = driver.findElements(By.tagName("a"));

		for (WebElement element : ele) {
			String link = element.getAttribute("href");

			if (link == null || link.isEmpty()) {
				System.out.println(" Empty link can't be validated");
				continue;
			}
			try {
				URL linkurl = new URL(link);

				HttpURLConnection conn = (HttpURLConnection) linkurl.openConnection();
				conn.connect();
				if (conn.getResponseCode() >= 400) {
					count++;
					System.out.println("Broken Link " + link);
				} else {
					System.out.println("It Is not a Broken Link " + link);
				}
			} catch (Exception e) {

			}

		}
		System.out.println("***********************************");
		System.out.println("Total No of  Broken Links " + count);

	}

}
