package Pavan_sir;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;

public class LoadExtensionWithCrx {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\configurations\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();

     // Only load unpacked extension if manifest is valid
     String ext = new File("configurations/MyExtensionFolder").getAbsolutePath();
     options.addArguments("--load-extension=" + ext);

     // Workaround for Chrome 137+ (may or may not work)
     options.addArguments("--disable-features=DisableLoadExtensionCommandLineSwitch");

    	// Or for .crx packed extension
    	options.addExtensions(new File("C:\\Users\\Venkatesh\\eclipse-workspace\\SDET_QA\\Extensions\\SelectorsHub-Chrome-Web-Store"));

    	options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://text-compare.com"); // Verify extension loaded

        
    }
}
