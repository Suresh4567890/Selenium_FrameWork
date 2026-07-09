package org.common;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseFactory {

	// WebDriver object to be used across test classes
	public static WebDriver driver;
	public static Properties pro;

	// Method runs before executing any test suite
	@BeforeMethod
	public void setUp() {

		// Define the path to the configuration file
		File src = new File("./Configuration/config.properties");

		// Read the configuration file using FileInputStream
		try {
			FileInputStream fls = new FileInputStream(src);
			pro = new Properties();
			// Load the properties from the file into the Properties object
			pro.load(fls);
		} catch (Exception e) {
			// Print any exceptions that occur during file reading
			System.out.println("Exception is " + e.getMessage());
		}

		// Get the value of the 'browser' property from the properties object
		String browser = pro.getProperty("browser");

		// Setting up WebDriver based on browser choice
		if (browser.equalsIgnoreCase("chrome")) {
			// Setting up ChromeDriver using WebDriverManager
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver(options);

		}

		// Get the value of the 'URL' property from the properties object
		String baseUrl = pro.getProperty("baseUrl");

		// Maximizing the browser window
		driver.manage().window().maximize();
		// Navigating to the application URL
		driver.get(baseUrl);	
		// Setting implicit wait time for WebDriver
		driver.manage().timeouts().pageLoadTimeout(10,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

	}


	// Method runs after executing all test suites
	@AfterMethod
	public void tearDown() {

		// Cleaning up resources - closing browser window and quitting WebDriver
		driver.close();
		driver.quit();
	}



}
