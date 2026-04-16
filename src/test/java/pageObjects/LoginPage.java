package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends basePage {

	// Calling constructor from basepage
	public LoginPage(WebDriver driver) {

		super(driver);
		// super is to call parent constructor to child constructor
	}

	// locators

	@FindBy(xpath = "//img[@alt='company-branding']")
	WebElement img_orangehrm;

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement txt_username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement txt_password;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement btn_login;

	// Actionmethods

	public void clickLogin() {
		btn_login.click();
	}

	public void setUsername(String username) {
		txt_username.sendKeys(username);
	}

	public void setpassword(String password) {
		txt_password.sendKeys(password);
	}

	public boolean ImgCompany() {
		
		wait.until(ExpectedConditions.visibilityOf(img_orangehrm));
		return img_orangehrm.isDisplayed();
	}	
	
	
}
