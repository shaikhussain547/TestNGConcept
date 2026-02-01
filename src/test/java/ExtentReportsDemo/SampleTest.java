package ExtentReportsDemo;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ExtentReportsDemo.ExtentListenerClass.class)
public class SampleTest {
	
	@Test
	public void launchBrowser() {
		System.out.println("Launch Browser Method");
		Assert.assertTrue(true);
	}
	
	@Test
	public void enterUsername() {
		System.out.println("Enter Username Method");
		Assert.assertTrue(true);
	}
	
	@Test
	public void enterPassword() {
		System.out.println("Enter Password Method");
		Assert.assertTrue(true);
	}
	
	@Test
	public void clickLoginBtn() {
		System.out.println("Click Login Button Method");
		Assert.assertTrue(false);
	}
	
	@Test
	public void verifyLogout() {
		System.out.println("Verify Logout Method");
		throw new SkipException("Skipping this test case with exception...");
	}
	
}
