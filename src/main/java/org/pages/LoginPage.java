package org.pages;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public static  WebDriver driver;
	

	// Constructor
	public LoginPage(WebDriver rdriver) {

		driver=rdriver;

		// Initialize elements using PageFactory
		PageFactory.initElements(rdriver,this);	
		
	}
	
	
	@FindBy(xpath = "//a[text()=' Login']")
	public WebElement loginLinkField;
	
	public WebElement loginlinkField() {
		
		return loginLinkField;
	}
	
	@FindBy(xpath = "//a[text()='Employee']")
	public WebElement registerField;
	
	public WebElement registerField() {
		
		return registerField;
	}
	
	@FindBy(xpath = "//input[@id='userId']")
	public WebElement userNameField;
	
	public WebElement userNameField() {
		
		return userNameField;
	}
	
	@FindBy(xpath = "//input[@name='password']")
	public WebElement userPwdField;
	
	public WebElement userPwdField() {
		
		return userPwdField;
	}
	
	
	@FindBy(xpath = "(//input[@value='Login'])[2]")
	public WebElement userloginField;
	
	public WebElement userloginField() {
		
		return userloginField;
	}
	
	@FindBy(xpath = "//a[@id='navbarDropdownMenuLink']//span[1]")
	public WebElement userHomeField;
	
	public WebElement userHomeField() {
		
		return userHomeField;
	}
	
	
	@FindBy(xpath = "//a[contains(text(),'Underwriting')]")
	public WebElement userUnderTitleField;
	
	public WebElement userUnderTitleField() {
		
		return userUnderTitleField;
	}
	
	@FindBy(xpath = "//a[text()[normalize-space()='Home Care']]")
	public WebElement userHomeCareField;
	
	public WebElement userHomeCareField() {
		
		return userHomeCareField;
	}
	
	@FindBy(xpath = "//select[@id='customerTypeId']")
	public WebElement userCustomerTypeField;
	
	public WebElement userCustomerTypeField() {
		
		return userCustomerTypeField;
	}
	
	
	@FindBy(xpath = "//input[@name='customerCode']")
	public WebElement userCustomerField;
	
	public WebElement userCustomerField() {
		
		return userCustomerField;
	}
	
	@FindBy(xpath = "//input[@name='civilId']")
	public WebElement userCivilidField;
	
	public WebElement userCivilidField() {
		
		return userCivilidField;
	}
	
	
	@FindBy(xpath = "//select[@id='businesssource']")
	public WebElement userBusinessSourceField;
	
	public WebElement userBusinessSourceField() {
		
		return userBusinessSourceField;
	}
	
	@FindBy(xpath = "//input[@name='assuredCode']")
	public WebElement userAssureField;
	
	public WebElement userAssureField() {
		
		return userAssureField;
	}
	
	
	
	@FindBy(xpath = "//input[@name='insuredname']")
	public WebElement userQNBField;
	
	public WebElement userQNBField() {
		
		return userQNBField;
	}
	
	@FindBy(xpath = "//input[@name='mobileNo']")
	public WebElement userPhoneField;
	
	public WebElement userPhoneField() {
		
		return userPhoneField;
	}
	
	@FindBy(xpath = "//input[@name='sumInsured1']")
	public WebElement userAppx1Value;
	
	public WebElement userAppx1Value() {
		
		return userAppx1Value;
	}
	
	@FindBy(xpath = "//input[@name='sumInsured2']")
	public WebElement userAppx2Value;
	
	public WebElement userAppx2Value() {
		
		return userAppx2Value;
	}
	
	@FindBy(xpath = "//select[@name='totChild']")
	public WebElement userChildField;
	
	public WebElement userChildField() {
		
		return userChildField;
	}
	
	@FindBy(xpath = "//select[@name='totAdult']")
	public WebElement userServentsField;
	
	public WebElement userServentsField() {
		
		return userServentsField;
	}
	
	
	@FindBy(xpath = "//input[@name='Proceed']")
	public WebElement userProceedField;
	
	public WebElement userProceedField() {
		
		return userProceedField;
	}
	
	@FindBy(xpath = "//td[contains(.,'Quote')]/following-sibling::td[contains(.,'2410000')]") 
	public WebElement userQuoteNoField;
	
	public WebElement userQuoteNoField() {
		
		return userQuoteNoField;
	}
	
	// Validate the conditions
	
	
	@FindBy(xpath = "//input[@id='policyFmDt']")
	public WebElement policyStartDate;
	
	public WebElement policyStartDate() {
		
		return policyStartDate;
	}
	
	@FindBy(xpath = "//input[@name='policyToDate']")
	public WebElement policyToDate;
	
	public WebElement policyToDate() {
		
		return policyToDate;
	}
	
		
	@FindBy(xpath = "//td[text()[normalize-space()='Policy Start Date']]/following::td[1]")
	public WebElement fromDateValidation;
	
	public WebElement fromDateValidation() {
		
		return fromDateValidation;
	}
	
	@FindBy(xpath = "//td[text()[normalize-space()='Policy End Date']]/following::td[1]")
	public WebElement toDateValidation;
	
	public WebElement toDateValidation() {
		
		return toDateValidation;
	}
	
	@FindBy(xpath = "(//td[text()='Assured ']/following-sibling::td)[3]")
	public WebElement civilIdValidation;
	
	public WebElement civilIdValidation() {
		
		return civilIdValidation;
	}
	
	@FindBy(xpath = "//table[contains(@class,'table table-striped')]")
	public WebElement quoteIssueDate;
	
	public WebElement quoteIssueDate() {
		
		return quoteIssueDate;
	}
	
	
	@FindBy(tagName = "tr")
	List<WebElement> userProcessField;

	public List<WebElement> userProcessField() {
		
	    return userProcessField;
	}
	

	@FindBy(xpath = "//div[@id='netPrmAmtDiv0']")
	public WebElement textAmountOne;
	
	public WebElement textAmountOne() {
		
		return textAmountOne;
	}

	
	@FindBy(xpath = "//input[@class='btn_previous pull-left']/following::input[1]")
	public WebElement userSubmitFieldOne;

	public WebElement userSubmitFieldOne() {
		
	    return userSubmitFieldOne;
	}
	

	@FindBy(xpath = "//div[@id='netPrmAmtDiv1']")
	public WebElement textAmountTwo;
	
	public WebElement textAmountTwo() {
		
		return textAmountTwo;
	}
	
	@FindBy(xpath = "//input[@class='btn_previous pull-left']/following::input[2]")
	public WebElement userSubmitFieldTwo;

	public WebElement userSubmitFieldTwo() {
		
	    return userSubmitFieldTwo;
	}

}
