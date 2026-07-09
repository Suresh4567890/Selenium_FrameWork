package org.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlogspotPage {
	
	public static  WebDriver driver;
	

	// Constructor to initialize WebDriver and WebDriverWait
	public BlogspotPage(WebDriver rdriver) {

		driver=rdriver;
		
		// Initialize elements using PageFactory
		PageFactory.initElements(rdriver,this);		
	}
	
	// Locating userName input element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='name']")
	WebElement userNameElement;
	
	public WebElement userNameElement() {
		
		return userNameElement;
	}

	// Locating userEmail input element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='email']")
	WebElement userEmailElement;
	
	public WebElement userEmailElemen() {
		
		return userEmailElement;
	}

	// Locating userPhone input element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='phone']")
	WebElement userPhElement;
	
	public WebElement userPhElement() {
		
		return userPhElement;
	}
	
	// Locating userAddress input element using XPath and @FindBy annotation
	@FindBy(xpath = "//textarea[@id='textarea']")
	WebElement userAddElement;
	
	public WebElement userAddElement() {
		
		return userAddElement;
	}
	
	// Locating userGender element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='male']")
	WebElement userGenderElement;
	
	public WebElement userGenderElement() {
		
		return userGenderElement;
	}
	
	// Locating userName input element using XPath and @FindBy annotation
	@FindBy(xpath = "//label[text()='Male']")
	WebElement userMaleElement;
	
	public WebElement userMaleElement() {
		
		return userMaleElement;
	}
	
	// Locating userDay input element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='wednesday']")
	WebElement userDayElement;
	
	public WebElement userDayElement() {
		
		return userDayElement;
	}
	
	// Locating userDay element using XPath and @FindBy annotation
	@FindBy(xpath = "//label[text()='Wednesday']")
	WebElement userDaysElement;
	
	public WebElement userDaysElement() {
		
		return userDaysElement;
	}
	
	// Locating userCountry element using XPath and @FindBy annotation
	@FindBy(xpath = "//select[@id='country']")
	WebElement userCountryElement;
	
	public WebElement userCountryElement() {
		
		return userCountryElement;
	}
	
	// Locating userColor element using XPath and @FindBy annotation
	@FindBy(xpath = "//select[@id='colors']")
	WebElement userColorsElement;
	
	public WebElement userColorsElement() {
		
		return userColorsElement;
	}
	
	// Locating userDate text element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='datepicker']")
	WebElement userdatetextElement;
	
	public WebElement userdatetextElement() {
		
		return userdatetextElement;
	}
	
	// Locating userDate input element using XPath and @FindBy annotation
	@FindBy(xpath = "//a[contains(text(),'20')]")
	WebElement userDateElement;
	
	public WebElement userDateElement() {
		
		return userDateElement;
	}
	
	// Locating checkBox table element using XPath and @FindBy annotation
	@FindBy(xpath = "//table//input[@type='checkbox']")
	List<WebElement> userCheckElements;

	public List<WebElement> userCheckElements() {
		
	    return userCheckElements;
	}
	
	// Locating wikiPedia input element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='Wikipedia1_wikipedia-search-input']")
	WebElement userWikiElement;
	
	public WebElement userWikiElement() {
		
		return userWikiElement;
	}
	
	// Locating textBox input element using XPath and @FindBy annotation
	@FindBy(xpath = "//div[@id='wikipedia-search-result-link']/child::a")
	List<WebElement> userLinksElements;

	public List<WebElement> userLinksElements() {
		
	    return userLinksElements;
	}
	
	// Locating parent window element using XPath and @FindBy annotation
	@FindBy(xpath = "//h1[@id='firstHeading']")
	WebElement userWindowElement;
	
	public WebElement userWindowElement() {
		
		return userWindowElement;
	}
	
	// Locating new window input element using XPath and @FindBy annotation
	@FindBy(xpath = "//button[text()='New Browser Window']")
	WebElement userNewWinElement;
	
	public WebElement userNewWinElement() {
		
		return userNewWinElement;
	}
	
	// Locating iPhone linkText element using XPath and @FindBy annotation
	@FindBy(xpath  = "//a[contains(text(),'iPhone')]")
	WebElement useriphoneElement;
	
	public WebElement useriphoneElement() {
		
		return useriphoneElement;
	}
	
	
	//
	@FindBy(xpath = "//span[@class='mark']")
	WebElement userHideElements;

	public WebElement userHideElements() {
		
	    return userHideElements;
	}
	
	// Locating iPhone addToCart button element using XPath and @FindBy annotation
	@FindBy(xpath = "//button[@id='button-cart']")
	WebElement userTocartElement;
	
	public WebElement userTocartElement() {
		
		return userTocartElement;
	}
	
	// Locating message
	@FindBy(xpath = "//div[@id='alert']")
	WebElement userAddmsgElement;
	
	public WebElement userAddmsgElement() {
		
		return userAddmsgElement;
	}
	
	
	// Locating simple alert element using XPath and @FindBy annotation
	@FindBy(xpath = "//button[text()='Alert']")
	WebElement userAlertElement;
	
	public WebElement userAlertElement() {
		
		return userAlertElement;
	}
	
	// Locating confirm alert element using XPath and @FindBy annotation
	@FindBy(xpath = "//button[text()='Confirm Box']")
	WebElement userConfirmAlertElement;
	
	public WebElement userConfirmAlertElement() {
		
		return userConfirmAlertElement;
	}
	
	// Locating alert message element using XPath and @FindBy annotation
	@FindBy(xpath = "//p[@id='demo']")
	WebElement userAlertMsgElement;
	
	public WebElement userAlertMsgElement() {
		
		return userAlertMsgElement;
	}
	
	// Locating prompt alert element using XPath and @FindBy annotation
	@FindBy(xpath = "//button[text()='Prompt']")
	WebElement userPromptElement;
	
	public WebElement userPromptElement() {
		
		return userPromptElement;
	}
	
	
	// Locating prompt alert message element using XPath and @FindBy annotation
	@FindBy(xpath = "//p[@id='demo']")
	WebElement userHelloMsgElement;
	
	public WebElement userHelloMsgElement() {
		
		return userHelloMsgElement;
	}
	
	// Locating 'Hello World' textBox element using XPath and @FindBy annotation
	@FindBy(xpath = "//input[@id='field2']")
	WebElement userCopyElement;
	
	public WebElement userCopyElement() {
		
		return userCopyElement;
	}
	
	// Locating 'Drag' element using XPath and @FindBy annotation
	@FindBy(xpath = "//div[@id='draggable']")
	WebElement userDropElement;
	
	public WebElement userDropElement() {
		
		return userDropElement;
	}
	
	// Locating 'Drop' element using XPath and @FindBy annotation
	@FindBy(xpath = "//div[@id='droppable']")
	WebElement userDownElement;
	
	public WebElement userDownElement() {
		
		return userDownElement;
	}
	
	// Locating 'slider' element using XPath and @FindBy annotation
	@FindBy(xpath = "//div[@id='slider']")
	WebElement userSliderElement;
	
	public WebElement userSliderElement() {
		
		return userSliderElement;
	}
	
	// Locating inside 'Frame' element using XPath and @FindBy annotation
	@FindBy(tagName = "iframe")
	WebElement userIframElement; 
	
	public WebElement userIframElement() {
		
		return userIframElement;
	}
	
	// Locating userInput element using XPath and @FindBy annotation
	@FindBy(xpath = "//div[@id='q0']/child::input")
	WebElement userInputElement;
	
	public WebElement userInputElement() {
		
		return userInputElement;
	}
	
	// Locating 'radioButton' element using XPath and @FindBy annotation
	@FindBy(xpath = "//label[@for='RESULT_RadioButton-1_0']")
	WebElement userRadioElement;
	
	public WebElement userRadioElement() {
		
		return userRadioElement;
	}
	
	// Locating user 'DOB' textBox element using XPath and @FindBy annotation
	@FindBy(xpath = "//div[@id='q4']/child::input")
	WebElement userDobElement;
	
	public WebElement userDobElement() {
		
		return userDobElement;
	}
	
	// Locating userJob input element using XPath and @FindBy annotation
	@FindBy(xpath = "//select[@id='RESULT_RadioButton-3']")
	WebElement userJobElement;
	
	public WebElement userJobElement() {
		
		return userJobElement;
	}
	
	// Locating 'sumbit' element using XPath and @FindBy annotation
	@FindBy(id = "FSsubmit")
	WebElement userSumbitElement;
	
	public WebElement userSumbitElement() {
		
		return userSumbitElement;
	}

}
