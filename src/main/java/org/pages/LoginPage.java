package org.pages;

import org.commons.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	private SeleniumUtils seleniumUtils;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver,this);
		seleniumUtils = new SeleniumUtils(driver);
		
	}
	

}
