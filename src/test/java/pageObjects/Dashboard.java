package pageObjects;

import org.openqa.selenium.WebDriver;

public class Dashboard extends basePage{
	
	// Calling constructor from basepage
		public Dashboard(WebDriver driver) {

			super(driver);
			// super is to call parent constructor to child constructor
		}

		//locators
		
		
		// Action methods
		
		public String getDashboardURL()
		{
			String dashUrl = driver.getCurrentUrl();
			return dashUrl;
		}		
		
		
}
