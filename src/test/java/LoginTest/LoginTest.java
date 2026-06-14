package LoginTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import ExtentReports.ExtentLogger;

public class LoginTest extends BaseTest
{

	SauceDemoLogin saucedemo;
	@Test(priority = 1)
	public void loginTest() 
	{
		
		saucedemo = new SauceDemoLogin();
		
		ExtentLogger.testInfo("Login page validation");
		
		saucedemo.enterUsernamePassword(ConfigureProperties.configProperties("username"), ConfigureProperties.configProperties("password"));
		
		ExtentLogger.testPass("Login Successful");
	
	}
	
	
	@Test(priority = 2)
	public void loginButton() 
	{
		
		saucedemo = new SauceDemoLogin();
		ExtentLogger.testInfo("validating login functionality");
		
		saucedemo.clickLogin();
		
		ExtentLogger.testPass("successfully logged in");
	}
	
}
