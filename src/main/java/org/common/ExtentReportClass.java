package org.common;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportClass implements ITestListener {

	//public WebDriver driver;
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public  ExtentTest test;

	String repName;

	public void onTestStart(ITestResult result) {

		//Before each test case
		test = extent.createTest("Test");
		ExtentBase.getInstance().setExtent(test);

	}

	public void onTestSuccess(ITestResult result) {

		ExtentBase.getInstance().getExtent().log(Status.PASS, "Test Case:"+result.getMethod().getMethodName()+"is Passed");
		ExtentBase.getInstance().removeExtentObject();
	}


	public void onTestFailure(ITestResult result) {
		
		ExtentBase.getInstance().getExtent().log(Status.FAIL, "Test Case:"+result.getMethod().getMethodName()+"is Failed");
		ExtentBase.getInstance().getExtent().log(Status.FAIL,result.getThrowable());
		
		  WebDriver driver = ((BaseFactory) result.getInstance()).driver;

    	//add screenshot for failed test
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
		Date date = new Date();
		String actualDate = format.format(date);

		String screenshotPath = System.getProperty("user.dir")+"/Reports/Screenshots/"+actualDate+".png";
		File dest = new File(screenshotPath);

		try {
			FileUtils.copyFile(src, dest);
		} catch (java.io.IOException e) {
			
			e.printStackTrace();
		}

		test.addScreenCaptureFromPath(screenshotPath,"Test case failure screenshot");  

	}



	public void onTestSkipped(ITestResult result) {

		ExtentBase.getInstance().getExtent().log(Status.SKIP,"Test Case:"+result.getThrowable().getMessage()+"is Skipped.");
		ExtentBase.getInstance().removeExtentObject();

	}

	public void onStart(ITestContext context) {

		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());   //time stamp
		repName = "Test-Report-"+timeStamp+".html";

		sparkReporter = new ExtentSparkReporter(".\\ExtentReports\\"+repName);                     //specify location of the report

		sparkReporter.config().setDocumentTitle("Automation Scripts");                        //Title of report
		sparkReporter.config().setReportName("Automation Extent Report");                     // Name of the report
		sparkReporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);		
		extent.setSystemInfo("Application", "Blogspot");
		extent.setSystemInfo("Operating System",System.getProperty("os.name"));
		extent.setSystemInfo("User name",System.getProperty("user.name"));
		extent.setSystemInfo("Environment","QA");
		extent.setSystemInfo("user","suresh");

		test = extent.createTest("Automation Demosite").assignAuthor("suresh").assignDevice("chrome");

	}


	
	public void onFinish(ITestContext context) {


		extent.flush();

	}





}
