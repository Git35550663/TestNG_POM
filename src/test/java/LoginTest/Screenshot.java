package LoginTest;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Screenshot extends BaseTest
{

	public static String captureScreenshot(String fileName) throws IOException
	{
	
		TakesScreenshot ts = (TakesScreenshot)DriverManager.getDriver();
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		String filepath = System.getProperty("user.dir") + fileName + System.currentTimeMillis() + ".png";
		
		File target = new File(filepath);
		
		FileUtils.copyFile(src, target);
		
		return filepath;
		
	}
	
	
}
