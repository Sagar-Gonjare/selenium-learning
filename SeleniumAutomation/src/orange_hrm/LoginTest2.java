package orange_hrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest2 {
	public static void main(String[] args) throws Throwable {
		System.setProperty("webdriver.chrome.driver", "c:\\selenium\\chromedriver.exe");
		ChromeDriver chrome = new ChromeDriver ();
		chrome.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);

		WebElement userName=chrome.findElement(By.name("username"));
		userName.sendKeys("Admin");
		
		WebElement pass=chrome.findElement(By.name("password"));
		pass.sendKeys("admin123");
		
		WebElement loginbut= chrome.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		loginbut.click();
		
	}

}
