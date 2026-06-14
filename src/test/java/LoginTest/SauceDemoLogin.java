package LoginTest;

import javax.swing.JScrollBar;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ExtentReports.ExtentLogger;

public class SauceDemoLogin  extends BaseTest
	{

		//WebDriver driver;
		//static JavascriptExecutor js;
		
		public SauceDemoLogin()
		{
			//this.driver = driver;
			PageFactory.initElements(DriverManager.getDriver(), this);
			
		}
	
	
		@FindBy(xpath = "//input[contains(@id,'user-name')]")
		private WebElement usernameField;
		
		@FindBy(xpath = "//input[contains(@placeholder,'Password')]")
		private WebElement passwordField;
		
		@FindBy(xpath = "//input[starts-with(@id,'login-button')]")
		private WebElement loginButton;
		
		
		public void enterUsernamePassword(String username, String password) 
		{
			try {

				usernameField.sendKeys(username);
				passwordField.sendKeys(password);
				loginButton.click();
				
				ExtentLogger.testInfo("login Successfull");
				
//				js = (JavascriptExecutor)driver;
//				js.executeScript("arguments[0].value='standard_user';", getData());
//				
//				js.executeScript("arguments[0].value='secret_sauce';", getData());

			}catch(Exception e) 
			{
				e.printStackTrace();
			}
		
			
			
		}
		
		
//		@DataProvider(name = "enterUsernamePassword")
//		public Object[][] getData()
//		{
//			return new Object[][] 
//			{
//			
//				{"standard_user", "secret_sauce"},
//				{"locked_out_user", "secret_sauce"},
//				{"problem_user", "secret_sauce"}
//				
//			};
//		}
		
		
		
		public void clickLogin() 
		{
			try {
				loginButton.click();
			}catch(Exception e) 
			{
				e.printStackTrace();
			}

			
		}
		
		
}
