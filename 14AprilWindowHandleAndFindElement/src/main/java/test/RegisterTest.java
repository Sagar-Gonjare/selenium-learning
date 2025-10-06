



package test;

import java.util.ArrayList;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import common.IInvolkedMethodListnerImpl;
import page.RegisterPage;

@Listeners(IInvolkedMethodListnerImpl.class)
public class RegisterTest {

	
	@Test
	public void registerSuccess() throws InterruptedException {
		RegisterPage rp = new RegisterPage();
		rp.register("Sagar", "Gonjare", "sagargonjare2004@gmail.com", "dnyanayog ", "12345678", "12345678");
	
			
		//	.loginSuccess("sagargonjare2004@gmail.com", "12345678");
		Thread.sleep(5000);

	
	}
}
