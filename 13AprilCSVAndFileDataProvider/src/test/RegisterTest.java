package test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import common.BaseSeleniumTest;
import common.IInvolkedMethodListnerImpl;
import page.RegisterPage;

@Listeners(IInvolkedMethodListnerImpl.class)
public class RegisterTest extends BaseSeleniumTest{

	
	//@Test(dataProvider="registerData")
	@Test(dataProvider="CSVDataProvider")
	public void registerSuccess(String strFirstName,String strLastName,String strEmail
			,String strCompanyName,String strPassWord,String strConfirmPassWord) throws InterruptedException {
		
		
		RegisterPage rp = new RegisterPage();
		rp.register(strFirstName,strLastName,strEmail,strCompanyName,
				strPassWord,strConfirmPassWord);
		
		Thread.sleep(5000);

	
	
	}
}
