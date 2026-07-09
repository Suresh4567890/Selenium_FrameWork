package org.commons;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	public static Properties pro;
	public static String  baseUrl;
	

	public static String setupInitialize(String browser) {

		//PropertyConfigurab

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
		

		
		// Setting up WebDriver based on browser choice
		if (browser.equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver(options);
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--remote-allow-origins=*");
			driver = new EdgeDriver(options);
		}
		
		return browser;

	}
	
	

    // Method to get base URL
    public static String getBaseUrl() {
    	 // Read base URL from properties file
		 baseUrl = pro.getProperty("baseUrl");
        return baseUrl;
    }
    
    


}
