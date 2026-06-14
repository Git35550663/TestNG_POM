package ExtentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	//creating object of ExtentReport-> for generating a report
	
	//createReport -> start writing test cases
	//flush() -> complete the report published
	static ExtentReports extentReport = new ExtentReports();
	
	//using method creating sparkReporter
	public static ExtentReports get() 
		{
			if(extentReport==null) 
			{
				String reportFile = System.getProperty("user.dir") + "/reports/extentReport.html"; 

				//to attach report
				ExtentSparkReporter reporter = new ExtentSparkReporter(reportFile);
				
				extentReport.attachReporter(reporter);
			}
	
			return extentReport;
		}
	
	
}
