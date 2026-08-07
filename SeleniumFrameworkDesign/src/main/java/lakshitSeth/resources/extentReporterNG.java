package lakshitSeth.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentReporterNG {

	static ExtentReports extent ; 
	
    public static ExtentReports getReportObject() {
        // Use System.getProperty to explicitly build an absolute path
        String path = System.getProperty("user.dir") + "//reports//index.html";
        
        // Ensure 'path' is NOT null before passing it here
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        
        reporter.config().setReportName("Web Automation Results");
        reporter.config().setDocumentTitle("Test Results");
        
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Lakshit Seth");
        
        return extent;
    }
}
