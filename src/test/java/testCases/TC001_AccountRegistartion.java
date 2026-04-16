package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
 
import pageObjects.Accountregistrationpage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC001_AccountRegistartion extends BaseClass{


	@Test(priority = 2)
	public void verify_account_registration() {

		LoginPage hp = new LoginPage(driver);
		Accountregistrationpage arp = new Accountregistrationpage(driver);
		// Importing all methods from homepage pageObject class
		// we have to invoker constructor first (driver) first in run time

	//	hp.clickRegister();

		arp.clickMale();
		arp.setFirstName("john");
		arp.setLastName("doe");
		arp.setEmail("123demo@email.com");
		arp.setCompanyName("company");

		arp.clickNewsletter();

		arp.setpassword("Rony@888");
		arp.setConfirmpassword("Rony@888");

		arp.clickregister();

		String confirm = arp.getmsgConfirmation();

		Assert.assertEquals(confirm, "Your Account Has Been Created!");

		arp.clickContinue();

	}

}
