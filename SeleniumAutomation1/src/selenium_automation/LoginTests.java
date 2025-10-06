package selenium_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests {
//	@Test
//	public static void loginSuccessfullWithCorrectInput() throws Throwable {
//		System.setProperty("webdriver.chrome.driver", "c:\\selenium\\chromedriver.exe");
//		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		
//		Thread.sleep(5000);
//		
//		WebElement userName=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
//		userName.sendKeys("Admin");
//		
//		WebElement pass=  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
//		pass.sendKeys("admin123");
//		
//		WebElement loginBut=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
//		loginBut.click();
//		
//		Thread.sleep(5000);
//		
//		WebElement name = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[2]/ul/li/span/p"));
//		
//		WebElement dashBoard = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[8]/a"));
//		if ((name.isDisplayed() &&dashBoard.isDisplayed())==true) {
//			System.out.println("Login Successfull");
//		}else {
//			System.out.println("Login Unsuccessfull");
//		}
//		driver.quit();
	//}
	@Test
	public static void loginUnsuccessfullWithWrongPassWord() throws Throwable {
		System.setProperty("webdriver.chrome.driver", "c:\\selenium\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Thread.sleep(5000);
		
		WebElement userName=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
		userName.sendKeys("Admin");
		
		WebElement pass=  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
		pass.sendKeys("admi123");
		
		WebElement loginBut=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		loginBut.click();
		
		Thread.sleep(5000);
		
	//	WebElement name = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[2]/ul/li/span/p"));
		
		WebElement errorMsg = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p"));
		
		Assert.assertEquals(errorMsg.isDisplayed(),  "Invalid credentials");
		
		if ((errorMsg.isDisplayed())==true) {
			System.out.println("Login UnSuccessfull test case passsed");
		}else {
			System.out.println("Login successfull test case failed");
		}
		driver.quit();
	}
//	@Test
//	public static void loginUnsuccessfullWithWrongUserName() throws Throwable {
//		System.setProperty("webdriver.chrome.driver", "c:\\selenium\\chromedriver.exe");
//		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		
//		Thread.sleep(5000);
//		
//		WebElement userName=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
//		userName.sendKeys("Admn");
//		
//		WebElement pass=  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
//		pass.sendKeys("admin123");
//		
//		WebElement loginBut=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
//		loginBut.click();
//		
//		Thread.sleep(5000);
//		
//		//WebElement name = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[2]/ul/li/span/p"));
//		
//		WebElement errorMsg = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p"));
//		
//		
//		
//		if ((errorMsg.isDisplayed())==true) {
//			System.out.println("Login UnSuccessfull test case passsed");
//		}else {
//			System.out.println("Login successfull test case failed");
//		}
//		driver.quit();
//	}
//	@Test
//	public static void loginUnsuccessfullWithBlankPasswordAndUserName() throws Throwable {
//		System.setProperty("webdriver.chrome.driver", "c:\\selenium\\chromedriver.exe");
//		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		
//		Thread.sleep(5000);
//		
//		WebElement userName=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
//		userName.sendKeys("");
//		
//		WebElement pass=  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
//		pass.sendKeys("");
//		
//		WebElement loginBut=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
//		loginBut.click();
//		
//		Thread.sleep(5000);
//		
//		//	WebElement name = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[2]/ul/li/span/p"));
//			
//		WebElement errorMsg = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/span"));
//		if ((errorMsg.isDisplayed())==true) {
//			System.out.println("Login UnSuccessfull test case passsed");
//		}else {
//			System.out.println("Login successfull test case failed");
//		}
//		driver.quit();
//	}
//	
}
