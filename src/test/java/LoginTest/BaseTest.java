package LoginTest;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest extends ConfigureProperties 
 {

	WebDriverWait wait;
	
	static public JavascriptExecutor js;
	
	@BeforeClass
	public void invokeBrowser() 
	{
		DriverManager.initDriver();
		
		//driver = new EdgeDriver();
		DriverManager.getDriver().get(ConfigureProperties.configProperties("baseUrl"));
		
		DriverManager.getDriver().manage().window().maximize();
		
		wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(8));
		
		
		
	}
	
	
	
	@AfterClass
	public void shutDown() 
	{
		
		if(DriverManager.getDriver()!=null) 
		{
			DriverManager.getDriver().quit();
		}
	}
	
	
}
