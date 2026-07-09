package org.stepDefinition;


import org.commons.BaseClass;
import org.hooks.HookBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.github.dockerjava.api.model.Driver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCase_01 {	
	
    WebDriver driver;	
	
  
    
	@Given("User am on the Guru99 demo website login page")
	public void userAmOnTheGuru99DemoWebsiteLoginPage() {
	    
		String pageTitle = HookBase.getDriver().getTitle();
		System.out.println(pageTitle);
	   
	}
	@When("User enter valid username {string}")
	public void userEnterValidUsername(String username) {
	    
		 WebElement nameField =  HookBase.getDriver().findElement(By.xpath("//input[@name='uid']"));
		    nameField.sendKeys(username);
	   
	}
	@And("User enter valid password {string}")
	public void userEnterValidPassword(String password) {
	    
		WebElement pwdField = HookBase.getDriver().findElement(By.xpath("//input[@name='password']"));
		pwdField.sendKeys(password);
	}
	@When("User click on the login button")
	public void userClickOnTheLoginButton() {
	    
		 WebElement loginField =  HookBase.getDriver().findElement(By.xpath("//input[@name='btnLogin']"));
		    loginField.click();
	   
	}
	@Then("User should be logged in successfully")
	public void userShouldBeLoggedInSuccessfully() {
	    
		  WebElement textMsg =  HookBase.getDriver().findElement(By.xpath("//marquee[@class='heading3']"));
		    String home = textMsg.getText();
		    System.out.println(home);
	}
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

