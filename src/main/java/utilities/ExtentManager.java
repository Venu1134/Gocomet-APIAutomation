package utilities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
	
	public static String reportName = "AutomationTestReport"+ LocalDateTime.now().format(dtf);

	private static ExtentReports extent;
	
	public static ExtentReports getExtent() {
		if(extent == null) {
			ExtentSparkReporter spark = new ExtentSparkReporter("reports\\"+reportName);
			extent = new ExtentReports();
			extent.attachReporter(spark);
		}
		return extent;
	}
}
