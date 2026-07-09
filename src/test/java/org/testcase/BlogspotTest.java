package org.testcase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.common.BaseFactory;
import org.common.XLUtility;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pages.BlogspotPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.common.collect.Table.Cell;

public class BlogspotTest extends BaseFactory {

	// WebDriverWait object for explicit waits
	WebDriverWait wait; 

	// Select object for handling dropDowns
	Select obj;

	//private String[][] data;

	// Test method with data provider for user credentials
	@Test(dataProvider="exceldata")     //, dataProviderClass = XLUtility.class)
	public void userCrenditials(String username, String useremail, String userphone, String useraddress, String player, String prompt, String empName, String dob) throws InterruptedException {

		// Wait for a maximum of 10 seconds
		wait = new WebDriverWait(driver,10);
		

		// Creating an instance of BlogspotPage class
		BlogspotPage bsp = new BlogspotPage(driver);

		// Wait for userName element to be visible and then enter userName
		wait.until(ExpectedConditions.visibilityOf(bsp.userNameElement()));
		bsp.userNameElement().sendKeys(username);			
		String textName = bsp.userNameElement().getAttribute("value");

		// Assertion using if-else statement to validate userName
		if (username.equals(textName)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("Username is Valid");
		} else {
			// If condition is false
			throw new AssertionError("Username is Invalid");
		}

		// Wait for userEmail element to be visible and then enter userEmail
		wait.until(ExpectedConditions.visibilityOf(bsp.userEmailElemen()));
		bsp.userEmailElemen().sendKeys(useremail);
		String textEmail = bsp.userEmailElemen().getAttribute("value");

		// Assertion using if-else statement to validate userName
		if (useremail.equals(textEmail)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("userEmail is Valid");
		} else {
			// If condition is false
			throw new AssertionError("userEmail is Invalid");
		}

		// Wait for userPhone element to be visible and then enter userPhone
		wait.until(ExpectedConditions.visibilityOf(bsp.userPhElement()));
		bsp.userPhElement().sendKeys(userphone);
		String textPhone = bsp.userPhElement().getAttribute("value");

		// Assertion using if-else statement to validate userName
		if (userphone.equals(textPhone)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("userPhone is Valid");
		} else {
			// If condition is false
			throw new AssertionError("userPhone is Invalid");
		}


		// Wait for userAddress element to be visible and then enter userAddress
		wait.until(ExpectedConditions.visibilityOf(bsp.userAddElement()));
		bsp.userAddElement().sendKeys(useraddress);
		String textAddress = bsp.userAddElement().getAttribute("value");

		// Assertion using if-else statement to validate userName
		if (useraddress.equals(textAddress)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("userAddress is Valid");
		} else {
			// If condition is false
			throw new AssertionError("userAddress is Invalid");
		}


		// Wait for userGender element to be visible and then enter userGender
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userGenderElement()));
		bsp.userGenderElement().click();

		wait.until(ExpectedConditions.visibilityOf(bsp.userMaleElement()));
		String maleText = bsp.userMaleElement().getText();

		// Assertion using for Validate userGender
		Assert.assertEquals(maleText,"Male","userGender is invalid");

		// Verification for Gender Clicked
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userDayElement()));
		bsp.userDayElement().click();
		boolean selected = bsp.userDayElement().isSelected();
		System.out.println("Male Button is Clicked: "+selected );
		String textDay = bsp.userDaysElement().getText();

		// Assertion using for Validate Day
		Assert.assertEquals(textDay,"Wednesday","Day is invalid");

		// Select by Country using dropDown
		wait.until(ExpectedConditions.visibilityOf(bsp.userCountryElement()));
		WebElement country = bsp.userCountryElement();
		obj = new Select(country);	
		obj.selectByVisibleText("India");

		// Select by color using dropDown
		wait.until(ExpectedConditions.visibilityOf(bsp.userColorsElement()));
		WebElement colors = bsp.userColorsElement();
		obj = new Select(colors);	
		obj.selectByValue("blue");
		
		// Select on userDate 
		bsp.userdatetextElement().click();
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userDateElement()));
		bsp.userDateElement().click();

		// Select all checkBoxes on Table
		List<WebElement> checkboxes = bsp.userCheckElements();	
		// Iterate over each checkbox and click on it
		for (WebElement checkbox : checkboxes) {
			checkbox.click();
		}


		// Clicking 'player' Linktext
		wait.until(ExpectedConditions.visibilityOf(bsp.userWikiElement()));
		bsp.userWikiElement().sendKeys(player);
		bsp.userWikiElement().sendKeys(Keys.ENTER);
		String txt = bsp.userWikiElement().getAttribute("value");

		// Clicking on  Linktext
		List<WebElement> userLinksElements = bsp.userLinksElements();

		for (WebElement link : userLinksElements) {		
			String text = link.getText();		
			if (player.equalsIgnoreCase(txt)) {
				
				link.click();
				System.out.println("user element clicked");
				break;
			}
			else {

				System.out.println("Element is not clicked");
			}

		}


		// Store the handle of the parent window
		String parentWindowHandle = driver.getWindowHandle();

		// Get the handles of all open windows
		Set<String> windowHandles = driver.getWindowHandles();


		// Switch to the new window
		for (String windowHandle : windowHandles) {

			if (!windowHandle.equals(parentWindowHandle)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}


		// WebDriver wait and 
		wait.until(ExpectedConditions.visibilityOf(bsp.userWindowElement()));
		WebElement textDhoni = bsp.userWindowElement();

		String title = driver.getTitle();
		System.out.println("Title Of the Page: "+ title);

		String play = textDhoni.getText();
		System.out.println("Cricket Player: "+ play);

		// Close the child window
		driver.close();

		// Switch back to the main window
		driver.switchTo().window(parentWindowHandle);


		//Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userNewWinElement()));
		bsp.userNewWinElement().click();

		// Get the handles of all open windows

		Thread.sleep(3000);
		Set<String> windowHandles2 = driver.getWindowHandles();
		for(String allid : windowHandles2) {
			driver.switchTo().window(allid);
			JavascriptExecutor jse = (JavascriptExecutor)driver;
			jse.executeScript("window.scrollBy(0,800);");
			//wait.until(ExpectedConditions.elementToBeClickable(bsp.useriphoneElement()));
		}

		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(bsp.useriphoneElement()));
		bsp.useriphoneElement().click();

/*		// Clicking on Hidden element
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userHideElements()));
		bsp.userHideElements().click();

		// Clicking to the AddToCart Button
		
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userTocartElement()));
		bsp.userTocartElement().click();    */


		// Close the child window
		driver.close();

		//Switch back to the main window
		driver.switchTo().window(parentWindowHandle);

		// To Handle Simple alert
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userAlertElement()));
		bsp.userAlertElement().click();	
		Alert alert = driver.switchTo().alert();
		alert.accept();

		// To Handle the Confirm alert
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userConfirmAlertElement()));
		bsp.userConfirmAlertElement().click();
		alert.dismiss();

		// Verify the Alert message using Assert
		WebElement msgElement = bsp.userAlertMsgElement();
		String alertMsg = msgElement.getText();
		System.out.println("Alert Message: "+ alertMsg);

		// Assertion using if-else statement to validate userName
		if (alertMsg.equals("You pressed Cancel!")) {
			// If condition is true
			Assert.assertTrue(true);
		} else {
			// If condition is false
			throw new AssertionError("Alert Message Can't Handle");
		}

		// WebDriver wait and  pass the sendKeys to prompt alert
		wait.until(ExpectedConditions.elementToBeClickable(bsp.userPromptElement()));
		bsp.userPromptElement().click();	
		alert.sendKeys(prompt);
		alert.accept();

		// Validate Prompt message 
		WebElement helloMsgElement = bsp.userHelloMsgElement();
		String promptmsg = helloMsgElement.getText();
		System.out.println("Prompt Alert Message: "+ promptmsg);
		System.out.println("Prompt message Received: "+"Hello"  + prompt +"!" +"How are you today?");

		// Assertion using if-else statement to validate userName
		if (promptmsg.toLowerCase().contains(promptmsg.toLowerCase())) {
			// If condition is true
			Assert.assertTrue(true);		
		} else {
			// If condition is false
			throw new AssertionError("Prompt message not Received");
		}


		// Action Class
		Actions act = new Actions(driver);

		// Copy and Paste the text using Keyboard Actions Perform
		act.sendKeys(bsp.userCopyElement(),"Hello World!").perform();

		// copy the 'Text'
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();   //select all a ctrl+a
		act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).build().perform();   //copy ctrl+c

		// perform 'Tab' key
		act.sendKeys(Keys.TAB).perform();                                                //move to the next tab

		// Paste the 'Text'
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();   //paste ctrl=v

		// Drag&Drop perform
		WebElement source = bsp.userDropElement();
		WebElement dest = bsp.userDownElement();

		// DragandDrop perform on mouse actions
		act.dragAndDrop(source, dest).perform();

		// Determine the width of the slider track
		WebElement sliderElement = bsp.userSliderElement();
		int width = sliderElement.getSize().getWidth();

		// Instantiate the Actions class
		Actions actions = new Actions(driver);

		// Move the slider to the desired position (e.g., 50%)
		actions.clickAndHold(sliderElement)
		.moveByOffset((int)(width * 0.5), 0)
		.release()
		.perform();

		// Switch to Inside frame
		WebElement iframElement = bsp.userIframElement();
		driver.switchTo().frame(iframElement);

		wait.until(ExpectedConditions.elementToBeClickable( bsp.userInputElement()));
		bsp.userInputElement().sendKeys(empName);

		wait.until(ExpectedConditions.elementToBeClickable( bsp.userRadioElement()));
		bsp.userRadioElement().click();

		// SendKeys pass to DOB Input
		wait.until(ExpectedConditions.elementToBeClickable( bsp.userDobElement()));
		bsp.userDobElement().sendKeys(dob);

		// Select by Job Options
		wait.until(ExpectedConditions.elementToBeClickable( bsp.userJobElement()));
		WebElement jobElement = bsp.userJobElement();        
		Select jobs = new Select(jobElement);
		jobs.selectByIndex(2);


		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,800);");

		// sumBit button
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable( bsp.userSumbitElement()));
		bsp.userSumbitElement().click();

		// Switch back to the parent frame
		driver.switchTo().defaultContent();
		
		



	}

	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	


































	// Data provider method to provide test data from an Excel sheet
	@DataProvider(name="exceldata")
	public String[][] getData() throws IOException {

		// Getting path of the Excel file
		String path = System.getProperty("user.dir")+"/ExcelData/testdata.xlsx";

		// Getting row count and column count from the Excel sheet
		int rownum = XLUtility.getRowCount(path,"sheet1");
		int colcount = XLUtility.getCellCount(path,"sheet1",1);

		// Initializing array to store test data
		String logindata[][] = new String[rownum][colcount];

		// Fetching data from Excel and storing in the array
		for(int i=1; i<=rownum; i++)
		{
			for(int j=0; j<colcount; j++)
			{
				logindata[i-1][j] = XLUtility.getCellData(path,"sheet1",i,j);   //1 0
			}
		}

		// Close the workbook
		XLUtility.closeWorkbook();
		
		return logindata;

	}     




}
