package org.common;

import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumUtils {

	public WebDriver driver;
	public WebDriverWait wait;
	public Actions actions;

	public SeleniumUtils(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, 10);
		this.actions = new Actions(driver);
	}

	// Method to check if an element is displayed
	public boolean isDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (NoSuchElementException | StaleElementReferenceException e) {
			return false;
		}
	}
	

	// Method to check if an element is enabled
	public boolean isEnabled(WebElement element) {
		try {
			return element.isEnabled();
		} catch (NoSuchElementException | StaleElementReferenceException e) {
			return false;
		}
	}

	// Method to check if an element is clickable
	public boolean isClickable(WebElement element) throws TimeoutException {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		return true;
	}       

	// Method to handle simple alert
	public void handleSimpleAlert() {
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
	}
	

	// Method to handle confirm alert
	public void handleConfirmAlert(boolean accept) {
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		if (accept) {
			alert.accept();
		} else {
			alert.dismiss();
		}
	}

	// Method to handle prompt alert
	public String handlePromptAlert(String prompt) {
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.sendKeys("");
		alert.accept();
		return prompt;
	}

	// Method to switch to iframe
	public void switchToIframe(WebElement iframeElement) {
		driver.switchTo().frame(iframeElement);
	}

	// Method to switch back to default content
	public void switchToDefaultContent() {
		driver.switchTo().defaultContent();
	}

	// Method to switch to window by handle
	public void switchToWindow(String windowHandle) {
		driver.switchTo().window(windowHandle);
	}

	// Method to get current window handle
	public String getCurrentWindowHandle() {
		return driver.getWindowHandle();
	}

	// Method to get all window handles
	public Set<String> getAllWindowHandles() {
		return driver.getWindowHandles();
	}

	// Method to perform select dropdown by visible text
	public void selectDropdownByVisibleText(WebElement dropdown, String visibleText) {
		Select select = new Select(dropdown);
		select.selectByVisibleText(visibleText);
	}

	// Method to perform select dropdown by index
	public void selectDropdownByIndex(WebElement dropdown, int index) {
		Select select = new Select(dropdown);
		select.selectByIndex(index);
	}

	// Method to perform select dropdown by value
	public void selectDropdownByValue(WebElement dropdown, String value) {
		Select select = new Select(dropdown);
		select.selectByValue(value);
	}

	// Method to perform mouse hover action
	public void hoverOverElement(WebElement element) {
		actions.moveToElement(element).perform();
	}

	// Method to perform mouse click action
	public void clickElement(WebElement element) {
		actions.click(element).perform();
	}

	// Method to perform right click action
	public void rightClickElement(WebElement element) {
		actions.contextClick(element).perform();
	}

	// Method to perform double click action
	public void doubleClickElement(WebElement element) {
		actions.doubleClick(element).perform();
	}
	
	// Method to perform keyboard action - SendKeys
    public void sendKeysToElement(WebElement element, CharSequence... keysToSend) {
        element.sendKeys("");
    }

    // Method to execute JavaScript
    public void executeJavaScript(String script) {
    	JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,800);");
    }

	// Method to wait for element to be visible
	public void waitForElementVisibility(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Method to wait for element to be clickable
	public void waitForElementToBeClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}


}


