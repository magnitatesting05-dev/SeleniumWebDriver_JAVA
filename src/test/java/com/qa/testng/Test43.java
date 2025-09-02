package com.qa.testng;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Test43 implements ITestListener {

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("<br>");
		Reporter.log("Test Execution started");
		System.out.println("Test Execution started");
	}
		


@Override
public void onTestStart(ITestResult result) {
	Reporter.log("<br>");
	Reporter.log("@Test started");
	System.out.println("@Test Started");
}

@Override
public void onTestSuccess(ITestResult result) {
	Reporter.log("<br>");
	Reporter.log("@Test passed");
	System.out.println("@Test Passed");
}	
	
@Override
public void onTestFailure(ITestResult result) {
	Reporter.log("<br>");
	Reporter.log("@Test failed");
	System.out.println("@Test Failed");
}	

@Override
public void onTestSkipped(ITestResult result) {
	Reporter.log("<br>");
	Reporter.log("@Test skipped");
	System.out.println("@Test Skipped");
}	

@Override
public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	Reporter.log("<br>");
	Reporter.log("@Test failed but within the success percentage");
	System.out.println("@Test failed but within the success percentage");
}
	

@Override
public void onTestFailedWithTimeout(ITestResult result) {
	Reporter.log("<br>");
	Reporter.log("@Test failed with time out");	
	System.out.println("@Test Failed with time out");
}	

@Override
public void onFinish(ITestContext context) {
	Reporter.log("<br>");
	Reporter.log("Test Execution completed");
	System.out.println("Test Execution completed");
}
}
	
