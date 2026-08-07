package lakshitSeth.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import lakshitSeth.resources.extentReporterNG;

public class testNgListeners extends BaseTest implements ITestListener{
			
			ExtentTest test ; 
			ExtentReports extent = extentReporterNG.getReportObject() ; 
			ThreadLocal<ExtentTest> testing = new ThreadLocal <ExtentTest>() ;  // Thread Safe , it will avoid Concurrency & not override the parellel execution.

					@Override
					public void onTestStart(ITestResult result) {
						// TODO Auto-generated method stub
						  
						test = 	extent.createTest(result.getMethod().getMethodName()) ;
						testing.set(test) ;  //for test object , it will assign unique thread id (failing test) -> test
						ITestListener.super.onTestStart(result);
					}
				
					@Override
					public void onTestSuccess(ITestResult result) {
						// TODO Auto-generated method stub
						testing.get().log(Status.PASS, "Testcase is Passed") ; 
						ITestListener.super.onTestSuccess(result) ;
					}
				
					@Override
					public void onTestFailure(ITestResult result) {
						// TODO Auto-generated method stub
						testing.get().fail(result.getThrowable()) ; 
						
						try {
							driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance()) ;
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
					
						String filePath = null;
						try {
							filePath = getScreenshot(result.getMethod().getMethodName() , driver );
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						testing.get().addScreenCaptureFromPath(filePath , result.getMethod().getMethodName()) ; 
						ITestListener.super.onTestFailure(result) ;
					}
				
					@Override
					public void onTestSkipped(ITestResult result) {
						// TODO Auto-generated method stub
						ITestListener.super.onTestSkipped(result);
					}
				
					@Override
					public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
						// TODO Auto-generated method stub
						ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
					}
				
					@Override
					public void onTestFailedWithTimeout(ITestResult result) {
						// TODO Auto-generated method stub
						ITestListener.super.onTestFailedWithTimeout(result);
					}
				
					@Override
					public void onStart(ITestContext context) {
						// TODO Auto-generated method stub
						ITestListener.super.onStart(context);
					}
				
					@Override
					public void onFinish(ITestContext context) {
						// TODO Auto-generated method stub
						extent.flush() ;
						ITestListener.super.onFinish(context);
					}		

}
