package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	
	private static ExtentReports extent;
	
	
	public static ExtentReports getInstance() {
		
		if(extent == null) {
			
			
			String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
			ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport_"+timestamp+".html");
			spark.config().setReportName("Rest API automation report");
			spark.config().setDocumentTitle("Test Results");
			
			extent = new ExtentReports();
			extent.attachReporter(spark);
			
		}
		
		return extent;
	}
	
	
	
	

}
