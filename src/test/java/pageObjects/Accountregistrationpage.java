package pageObjects;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Accountregistrationpage extends basePage {
	// Calling constructor from basepage
	public Accountregistrationpage(WebDriver driver) {

		super(driver);
		// super is to call parent constructor to child constructor
	}

	// Locators

	@FindBy(xpath = "//input[@id='gender-male']")
	WebElement chk_male;

	@FindBy(xpath = "//input[@id='gender-female']")
	WebElement chk_female;

	@FindBy(xpath = "//input[@id='FirstName']")
	WebElement txt_firstname;

	@FindBy(xpath = "(//input[@id='LastName'])")
	WebElement txt_lastname;

	@FindBy(xpath = "(//input[@id='Email'])")
	WebElement txt_email;

	@FindBy(xpath = "//input[@id='Company']")
	WebElement txt_companyname;

	@FindBy(xpath = "//input[@id='Password']")
	WebElement txt_password;

	@FindBy(xpath = "//input[@id='ConfirmPassword']")
	WebElement txt_confirmPassword;

	@FindBy(xpath = "//input[@id='NewsLetterSubscriptions_0__IsActive']")
	WebElement chk_newsletter;

	@FindBy(xpath = "//button[@id='register-button']")
	WebElement btn_register;

	@FindBy(xpath = "//div[@class='result']")
	WebElement msg_confirmation;
	// Your registration completed

	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement btn_continue;

//Action Methods

	public void clickMale() {

		chk_male.click();

	}

	public void ClickFemale() {

		chk_female.click();

	}

	public void setFirstName(String fname) {

		txt_firstname.sendKeys(fname);

	}

	public void setLastName(String lname) {

		txt_lastname.sendKeys(lname);

	}

	public void setEmail(String email) {

		txt_email.sendKeys(email);

	}

	public void setCompanyName(String companyname) {

		txt_email.sendKeys(companyname);
	}

	public void setpassword(String password) {

		txt_password.sendKeys(password);

	}

	public void setConfirmpassword(String password) {

		txt_password.sendKeys(password);

	}

	public void clickNewsletter() {

		chk_newsletter.click();

	}

	public void clickContinue() {

		btn_continue.click();

		/*
		 * btn_continue.submit();
		 *
		 * 
		 * Actions act=new Actions(driver);
		 * act.moveToElement(btn_continue).click().perform();
		 * 
		 * JavascriptExecutor js =(JavascriptExecutor) driver;
		 * js.executeScript("arguments[0].click(),btn_continue");
		 * 
		 * btn_continue.sendKeys(Keys.RETURN);
		 * 
		 * WebDriverWait mywait = new WebDriverWait(driver, DurationOfSeconds(10));
		 * mywait.until(ExpectedConditions.elementToBeClickable(btn_continue));
		 * 
		 */
	}

	public String getmsgConfirmation() {
		try {
			return (msg_confirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}

	}

	public void clickregister() {

		btn_register.click();

	}

}
