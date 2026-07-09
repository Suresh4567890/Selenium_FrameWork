package org.hooks;


import org.commons.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class HookBase {

	// WebDriver object 
	public static WebDriver driver;
    

	@Before
	public void setUp(String browser) {
		
		
		 // Set up driver and base URL using BaseClass methods
        BaseClass.setupInitialize(browser);    // Set browser type
        
        String baseUrl = BaseClass.getBaseUrl(); // Get base URL
        
        driver.get(baseUrl);
        driver.manage().window().maximize();
        
		 
	}


	@After
	public void tearDown(Scenario scenario) {
		if(scenario.isFailed()) {
			//take screenshot
			String screenshotName = scenario.getName().replace(" ","_");
			byte[] sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(sourcePath,"image/png", screenshotName);
		}

		driver.close();
		//driver.quit();
	}
	
	 // Method to get WebDriver instance
    public static WebDriver getDriver() {
        return driver;
    }
	
	
	






}
