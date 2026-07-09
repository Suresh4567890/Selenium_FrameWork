package org.testcase;

import org.testng.annotations.Test;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.common.BaseClass;
import org.common.XLUtility;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTGapAmount;
import org.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

	// WebDriverWait object for explicit waits
	public WebDriverWait wait; 

	public static Select select;


	@Test(dataProvider="exceldata")	
	public void userRegister(String userName,String passWord,String userField,String customer,String userCivilId,String userWork,String userPhone,String userMoney,String userCash,String userChildren,String userWorkers) throws InterruptedException {

		// WebDriverwait 
		wait = new WebDriverWait(driver,10);

		// Login page object
		LoginPage register = new LoginPage(driver);

		// Click Login Link
		wait.until(ExpectedConditions.elementToBeClickable(register.loginLinkField));
		register.loginLinkField.click();

		// Click Employee Link
		wait.until(ExpectedConditions.elementToBeClickable(register.registerField));
		register.registerField.click();

		Thread.sleep(2000);

		// To Pass the userName value
		wait.until(ExpectedConditions.elementToBeClickable(register.userNameField));
		register.userNameField().sendKeys(userName,Keys.TAB);
		String name = register.userNameField().getAttribute("value");

		// Assertion to userName
		if (userName.equals(name)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("UserName is Valid");
		} else {
			// If condition is false
			throw new AssertionError("UserName is Invalid");
		}

		Thread.sleep(2000);

		// To pass the user passWord 
		wait.until(ExpectedConditions.elementToBeClickable(register.userPwdField));
		register.userPwdField().sendKeys(passWord);
		String pwd = register.userPwdField().getAttribute("value");

		// Assertion to validate password
		if (passWord.equals(pwd)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("Password is Valid");
		} else {
			// If condition is false
			throw new AssertionError("Password is Invalid");
		}

		// To click login button
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(register.userloginField));
		register.userloginField().click();

		// To validate the Home Page userName
		wait.until(ExpectedConditions.elementToBeClickable(register.userHomeField));
		WebElement clientName = register.userHomeField();
		String client = clientName.getText();
		System.out.println("Client Name: "+ client);

		// Name validation
		if (userName.equalsIgnoreCase(client)) {
			// If condition is true                                      
			Assert.assertTrue(true);
			System.out.println("Home page userName is Valid");
		} else {
			// If condition is false
			throw new AssertionError("Home page userName is Invalid");
		}


		// To click the underTitle
		wait.until(ExpectedConditions.elementToBeClickable(register.userUnderTitleField));
		register.userUnderTitleField().click();


		// To click the HomeCare Link
		wait.until(ExpectedConditions.elementToBeClickable(register.userHomeCareField));
		register.userHomeCareField().click();

		// To choose the 		
		wait.until(ExpectedConditions.elementToBeClickable(register.userCustomerTypeField));
		WebElement CustomerTypeField = register.userCustomerTypeField();
		select = new Select(CustomerTypeField);	
		select.selectByVisibleText(userField);


		wait.until(ExpectedConditions.elementToBeClickable(register.userCustomerField));
		register.userCustomerField().sendKeys(customer,Keys.TAB);
		


		// user pass the civil field
		wait.until(ExpectedConditions.elementToBeClickable(register.userCivilidField));
		register.userCivilidField().sendKeys(userCivilId,Keys.TAB);

		// To pick fromDate
		wait.until(ExpectedConditions.elementToBeClickable(register.policyStartDate));
		WebElement startDate = register.policyStartDate();
		String fromDate = startDate.getAttribute("value");
		System.out.println("Present From date: "+ fromDate);

		// user select the branch
		wait.until(ExpectedConditions.elementToBeClickable(register.userBusinessSourceField));
		WebElement businessSourceField = register.userBusinessSourceField();
		select = new Select(businessSourceField);	
		select.selectByVisibleText(userWork);

		// To Pick the QNB Text
		wait.until(ExpectedConditions.elementToBeClickable(register.userQNBField));
		WebElement userQNBField = register.userQNBField();
		String QNBTextOne = userQNBField.getAttribute("value");
		System.out.println("QNB Field: "+ QNBTextOne);

		// user pass the phone number
		wait.until(ExpectedConditions.elementToBeClickable(register.userPhoneField));
		register.userPhoneField().sendKeys(userPhone,Keys.TAB);

		// Pick To date
		wait.until(ExpectedConditions.elementToBeClickable(register.policyToDate));
		WebElement policyToDate = register.policyToDate();
		String toDate = policyToDate.getAttribute("value");
		System.out.println("Present To Date: "+ toDate);

		// user pass the data appx1 field
		wait.until(ExpectedConditions.elementToBeClickable(register.userAppx1Value));
		register.userAppx1Value().sendKeys(userMoney,Keys.TAB);

		// user pass the data appx2 field
		wait.until(ExpectedConditions.elementToBeClickable(register.userAppx2Value));
		register.userAppx2Value().sendKeys(userCash,Keys.TAB);

		// user select Children
		wait.until(ExpectedConditions.elementToBeClickable(register.userChildField));
		WebElement ChildField = register.userChildField();
		select = new Select(ChildField);
		select.selectByVisibleText(userChildren);


		// userSelect Servants
		wait.until(ExpectedConditions.elementToBeClickable(register.userServentsField));
		WebElement serventsField = register.userServentsField();
		select = new Select(serventsField);
		select.selectByVisibleText(userWorkers);


		// user proceed click
		wait.until(ExpectedConditions.elementToBeClickable(register.userProceedField));
		register.userProceedField().click();

		wait.until(ExpectedConditions.elementToBeClickable(register.userQuoteNoField));
		WebElement quoteNoField = register.userQuoteNoField();
		String quoteNo = quoteNoField.getText();
		System.out.println("QuoteNo: "+ quoteNo);

		wait.until(ExpectedConditions.elementToBeClickable(register.fromDateValidation));
		WebElement dateValidation = register.fromDateValidation();
		String date2 = dateValidation.getText();
		System.out.println("validate fromdate: "+date2);


		if (date2.equals(fromDate)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("From Date is Valid");
		} else {
			// If condition is false
			throw new AssertionError("From Date is Invalid");
		}


		wait.until(ExpectedConditions.elementToBeClickable(register.toDateValidation));
		WebElement dateValidation2 = register.toDateValidation();
		String date3 = dateValidation2.getText();
		System.out.println("validate todate: "+date3);


		if (date3.equals(toDate)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("To Date is Valid");
		} else {
			// If condition is false
			throw new AssertionError("To Date is Invalid");
		}


		wait.until(ExpectedConditions.elementToBeClickable(register.civilIdValidation));
		WebElement idValidation = register.civilIdValidation();
		String civilid = idValidation.getText();

		if (civilid.equals(userCivilId)) {
			// If condition is true
			Assert.assertTrue(true);
			System.out.println("Civil ID is Valid");
		} else {
			// If condition is false
			throw new AssertionError("Civil ID is InValid");
		}

		// To Pick the amount value
		WebElement amountOne = register.textAmountOne();
		String textOne = amountOne.getText();
		double firstValue = Double.parseDouble(textOne);
		System.out.println("Amount One: " + firstValue);

		// click the proceed button
		wait.until(ExpectedConditions.elementToBeClickable(register.userSubmitFieldOne));
		register.userSubmitFieldOne().click();
		
		// Navigate to back 
		driver.navigate().back();
		
		// To pick the amount value
		WebElement amountTwo = register.textAmountTwo();
		String textTwo = amountTwo.getText();
		double secondValue = Double.parseDouble(textTwo);
		System.out.println("Amount Two: " + secondValue);
		
		
		wait.until(ExpectedConditions.elementToBeClickable(register.userSubmitFieldTwo));
		register.userSubmitFieldTwo().click();
		

























		/*	List<WebElement> checkField = register.userProcessField();

		for (int i = 0; i < checkField.size(); i++) {

			WebElement value = checkField.get(i);

			WebElement threeSixtyAmount = register.user360Amount();
			String amo = threeSixtyAmount.getText();
			int amountOne = Integer.parseInt(amo);

			WebElement fourFiftyAmount = register.user450Amount();
			String amo2 = fourFiftyAmount.getText();
			int amountTwo = Integer.parseInt(amo2);

			WebElement fivefoutyAmount = register.user540Amount();
			String amo3 = fivefoutyAmount.getText();
			int amountThree = Integer.parseInt(amo3);

			int premiumOne = 360;
			int premiumTwo = 450;
			int premiumThree = 540;

			List<WebElement> clickProceedField = register.userClickProceedField();
			JavascriptExecutor jse = (JavascriptExecutor)driver;
			jse.executeScript("window.scrollBy(0,800);");

			for(WebElement button : clickProceedField) {

				if(premiumOne == amountOne) {
					button.click();
				}
				else if(premiumTwo == amountTwo) {
					button.click();
				}
				else if(premiumOne == amountThree) {
					button.click();
				}
			}    


	}    */









	}





































	// Data provider method to provide test data from an Excel sheet
	@DataProvider(name="exceldata")
	public String[][] getData() throws IOException {

		// Getting path of the Excel file
		String path = System.getProperty("user.dir")+"/ExcelData/dataDriven.xlsx";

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
