package common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverFactory {
	//private static ChromeDriver driver;
// Afetr koowing what is interface we implement Webdriver 
	
	
	private static WebDriver driver;
	public static WebDriver getDriver() {
		return driver;
	}

	public static void setDriver(WebDriver localdriver) {
		driver = localdriver;
	}

	
}
