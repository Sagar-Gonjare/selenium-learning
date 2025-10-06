package orange_hrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args) throws Throwable {
		System.setProperty("webdriver.chrome.driver", "c:\\selenium\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		WebElement userName = driver.findElement(By.name("username"));
		userName.sendKeys("admin");
		
		 WebElement pass=driver.findElement(By.name("password"));
		pass.sendKeys("admin123");
		
		WebElement loginbut= driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		loginbut.click();
		
		WebElement orangeHrm = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[3]/p[2]/a"));
		
		if(orangeHrm.isDisplayed()==true) {
			System.out.println("Login Successfull");
		}else {
			System.out.println("Login Unsuccessfull");
		}
		
		
	}
}
