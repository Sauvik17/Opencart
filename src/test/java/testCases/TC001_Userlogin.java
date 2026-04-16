package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Dashboard;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC001_Userlogin extends BaseClass {

	@Test(priority = 2, groups= {"Regression"})
	public void Verify_logo() throws InterruptedException {

		Thread.sleep(10);
		LoginPage lp = new LoginPage(driver);
		Assert.assertTrue(lp.ImgCompany());
	}

	@Test(groups= {"Master"})
	public void Verify_userlogin() {

		logger.info(".....Starting TC001_Userlogin .....");
		try {
			LoginPage lp = new LoginPage(driver);
			Dashboard db = new Dashboard(driver);

			logger.info("Setting username");
			lp.setUsername(p.getProperty("Username"));
			logger.info("Setting password");
			lp.setpassword(p.getProperty("Password"));

			logger.info("Clicking on login");
			lp.clickLogin();

			String Url = driver.getCurrentUrl();

			logger.info("Matchinfg expected URL");
			Assert.assertEquals(Url, db.getDashboardURL());

			logger.info(".....TC001_Userlogin -> Passed .....");
		} catch (Exception e) {
			logger.info(".....TC001_Userlogin -> Failed.....");
			Assert.fail();
		}

	}

}
