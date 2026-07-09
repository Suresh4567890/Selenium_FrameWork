package org.common;

import com.aventstack.extentreports.ExtentTest;

public class ExtentBase {

	//Singleton design pattern
	//private constructor so that no one else can create object of this class 
	private ExtentBase() {

	}

	 // Singleton instance
	private static  ExtentBase instance = new ExtentBase();

	 // Method to get the singleton instance
	public static ExtentBase getInstance() {

		return instance;
	}

	//Factory design pattern-->define separate factory methods for creating objects and create objects by calling that methods
	ThreadLocal<ExtentTest> extent = new ThreadLocal<ExtentTest>();

	 // Method to get the ExtentTest object associated with the current thread
	public ExtentTest getExtent() {
		return extent.get();
	}

	// Method to set the ExtentTest object associated with the current thread
	public void setExtent(ExtentTest extentTestObject) {
		extent.set(extentTestObject);
	}

	 // Method to remove the ExtentTest object associated with the current thread
	public void removeExtentObject() {

		extent.remove();
	}



}
