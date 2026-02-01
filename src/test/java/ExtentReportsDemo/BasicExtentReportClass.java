package ExtentReportsDemo;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BasicExtentReportClass {
	
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	
	@BeforeTest
	public void startReport() {
		htmlReporter = new ExtentSparkReporter("ExtentReportDemo.html");
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);
		
		//Add environment details:
		reports.setSystemInfo("Machine", "TestPC1");
		reports.setSystemInfo("OS", "Windows 11");
		reports.setSystemInfo("Creater", "Hussain");
		reports.setSystemInfo("Browser", "Chrome");
		
		//configuration to change look and feel of report
		htmlReporter.config().setDocumentTitle("Extent Report Demo");
		htmlReporter.config().setReportName("This is my Test Report");
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setTimeStampFormat("EEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
		
	}
	
	@Test
	public void launchBrowser() {
		//Create test
		test = reports.createTest("Launch browser and open url");
		Assert.assertTrue(true); //test passed
	}
	
	@Test
	public void verifyTitle() {
		//Create test
		test = reports.createTest("Verify Title");
		Assert.assertTrue(false); //test failed
	}
	
	@Test
	public void verifyLogo() {
		//Create test
		test = reports.createTest("Verify Logo");
		Assert.assertTrue(true); //test passed
	}
	
	@Test
	public void verifyEmail() {
		//Create test
		test = reports.createTest("Verify Email");
		throw new SkipException("Skipping this test case with exception...");
	}
	
	@Test
	public void verifyUsername() {
		//Create test
		test = reports.createTest("Verify username");
		Assert.assertTrue(true); //test passed
	}
	
	@AfterMethod
	public void getTestResult(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL,  MarkupHelper.createLabel(result.getName()+" FAILED", ExtentColor.RED));
			test.fail(result.getThrowable());
		}else if(result.getStatus()==ITestResult.SUCCESS){
			test.log(Status.PASS,  MarkupHelper.createLabel(result.getName()+" PASSED", ExtentColor.GREEN));
		}else if(result.getStatus()==ITestResult.SKIP){
			test.log(Status.SKIP,  MarkupHelper.createLabel(result.getName()+" SKIPPED", ExtentColor.AMBER));
		}
	}
	
	@AfterTest
	public void onFinish() {
		//onFinish method is called after all Tests are executed
		//it is mandatory to call flush method to ensure information is written to the started reporter.
		System.out.println("On Finished method invoked....");
		reports.flush();
	}
	
	
}
