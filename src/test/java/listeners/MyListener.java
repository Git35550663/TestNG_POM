package listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import ExtentReports.ExtentLogger;
import ExtentReports.ExtentManager;
import LoginTest.Screenshot;

public class MyListener implements ITestListener{
	
	private static ExtentReports extent = new ExtentManager().get();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	@Override
	public void onTestStart(ITestResult result) 
	{
		//this step will create an entry for that particular test case
		ExtentTest extentName = extent.createTest(result.getMethod().getMethodName());
	
		test.set(extentName);
		
		ExtentLogger.setTest(extentName);
	}
	
	
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		
		test.get().pass("Test passed");
		ExtentLogger.testPass("Test completed");
	}
	
	@Override
	public void onTestFailure(ITestResult result) 
	{
		
		test.get().fail(result.getThrowable());
		ExtentLogger.testFail("Test case failed:" + result.getThrowable());
		
		try
		{
			String screenshotPath = Screenshot.captureScreenshot(result.getMethod().getMethodName());
		
			test.get().addScreenCaptureFromPath(screenshotPath);
			
		} catch (IOException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Override
	public void onFinish(ITestContext context) 
	{
		extent.flush();
		
	}
	
}
