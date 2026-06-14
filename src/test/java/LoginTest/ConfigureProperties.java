package LoginTest;

import org.testng.annotations.DataProvider;

public class ConfigureProperties
	{

		public static String configProperties(String key) 
		{
			
			String browser = "Chrome";
			String baseUrl = "https://www.saucedemo.com/";
			String username = "standard_user";
			String password = "secret_sauce";
			
			return ConfigureProperties.configProperties(key);
			
		}
	
	
	
}
