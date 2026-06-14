package ExtentReports;

import com.aventstack.extentreports.ExtentTest;

public class ExtentLogger {

	
	static ThreadLocal<ExtentTest> test = new ThreadLocal<>(); 

	public static void setTest(ExtentTest extentTest) 
	{
		
		test.set(extentTest);
	}

	public static void testInfo(String message) 
	{
		test.get().info(message);
		
	}

	public static void testPass(String message) 
	{
		test.get().pass(message);
	}
	
	public static void testFail(String message) 
	{
		test.get().fail(message);
		
	}
	
}
