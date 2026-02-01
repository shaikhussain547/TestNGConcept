package ExtentReportsDemo;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListenerClass implements ITestListener{
	
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	
	public void configureReport() {
		htmlReporter = new ExtentSparkReporter("ExtentReportDemo2.html");
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);
		
		//Add environment details:
		reports.setSystemInfo("Machine", "TestPC1");
		reports.setSystemInfo("OS", "Windows 11");
		reports.setSystemInfo("Creater", "Hussain");
		reports.setSystemInfo("Browser", "Chrome");
				
		//configuration to change look and feel of report
		htmlReporter.config().setDocumentTitle("Extent Reports Demo");
		htmlReporter.config().setReportName("This is my Login Test Report");
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setTimeStampFormat("MMMM dd, yyyy, hh:mm a '('zzz')'");
	}
	
	
	public synchronized void onStart(ITestContext context) {
		configureReport();
		System.out.println("Test Suite started!");
	}
	
	public synchronized void onFinish(ITestContext context) {
		System.out.println(("Test Suite is ending!"));
		reports.flush();
	}
	
	public synchronized void onTestFailure(ITestResult result) {
		System.out.println((result.getMethod().getMethodName() + " failed!"));
		test = reports.createTest(result.getName());
		test.log(Status.FAIL,  MarkupHelper.createLabel(result.getName()+" FAILED", ExtentColor.RED));
	}
	
	public synchronized void onTestSkipped(ITestResult result) {
		System.out.println((result.getMethod().getMethodName() + " skipped!"));
		test = reports.createTest(result.getName());
		test.log(Status.SKIP,  MarkupHelper.createLabel(result.getName()+" SKIPPED", ExtentColor.AMBER));
	}
	
	public synchronized void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + " started!");
	}
	
	public synchronized void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + " passed!");
		test = reports.createTest(result.getName());
		test.log(Status.PASS,  MarkupHelper.createLabel(result.getName()+" PASSED", ExtentColor.GREEN));
	}
	
	public synchronized void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println(("onTestFailedButWithinSuccessPercentage for " + result.getMethod().getMethodName()));
	}
	
	
}
