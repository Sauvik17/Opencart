package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class basePage {

	WebDriver driver;
	WebDriverWait wait;
	// base Constructor

	public basePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		// This is paraent constructor to use in all pages
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

}
