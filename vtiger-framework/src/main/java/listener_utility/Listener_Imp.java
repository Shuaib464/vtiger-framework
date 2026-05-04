package listener_utility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import generic_utility.JavaUtility;

public class Listener_Imp implements ISuiteListener, ITestListener{
	ExtentSparkReporter reporter;
	ExtentTest test;
	ExtentReports report;
	
	@Override
	public void onStart(ISuite suite) {
		// ********** report configuration *************
		String rep = JavaUtility.currentTime();
		
		reporter = new ExtentSparkReporter("./ad_reports/" + rep + ".html");
		reporter.config().setDocumentTitle("vtiger-framework");
		reporter.config().setReportName(suite.getName() + " report");
		reporter.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(reporter);
		
		// add env info
		report.setSystemInfo("User", "Shuaib");
		report.setSystemInfo("OS", "Windows 10");
		report.setSystemInfo("Browser", "Chrome");
	}
	
	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}
	
	
	@Override
	public void onTestStart(ITestResult result) {
		test = report.createTest(result.getName());
//		test = report.createTest(result.getMethod().getMethodName());    // other way to fetch method name
	}
	
	@Override 
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, result.getName() + " passed");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL, result.getName() + " is failed");
		TakesScreenshot tks = (TakesScreenshot) result.getTestContext().getAttribute("driver");
		String ss = tks.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(ss, JavaUtility.currentTime());
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, result.getName() + " is skipped");
	}
	
	
}
