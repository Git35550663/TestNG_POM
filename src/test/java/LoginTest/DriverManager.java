package LoginTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {

	
	static public ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public static void initDriver() 
	{
		driver.set(new EdgeDriver());
		getDriver().manage().window().maximize();
		
	}
	
	public static WebDriver getDriver() 
	{
		return driver.get();
	}
	
	
	public static void quitDriver() 
	{
		getDriver().quit();
		driver.remove();
	}
	
}
