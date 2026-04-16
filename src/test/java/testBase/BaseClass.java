package testBase;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger; // for loggers


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public WebDriver driver;
	public Logger logger; // For logs log4j2
	public Properties p;

	@BeforeTest(groups= {"Master", "Regression"})
	@Parameters({"Os","browser"})
	public void setup(String os,String br) throws IOException {

		//Loading config.properties files
		FileReader file =new FileReader("src/test/resources/config.Properties");
		p = new Properties();   // initialization
        p.load(file);
		
		// logger configurations
		logger=LogManager.getLogger(this.getClass());
		
		switch(br)
		{
			case "chrome" : driver = new ChromeDriver();break;
			case "edge" : driver = new EdgeDriver();break;
			case "firefox" : driver = new FirefoxDriver();break;
			default : System.out.println("Inavlid browser..."); 
			return;
		}
		
		
		driver.manage().deleteAllCookies(); // It is used to delete existance cookies
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));// getting url value form config file
		driver.manage().window().maximize();
	}
	

	@AfterTest(groups= {"Master", "Regression"})
	public void tearDown() {

		driver.quit();

	}
	

}
