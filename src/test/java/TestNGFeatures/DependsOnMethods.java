package TestNGFeatures;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {
	
	@Test()
	public void loginTest() {
		System.out.println("login test");
	}
	
	@Test(dependsOnMethods="loginTest")
	public void HomePageTest() {
		System.out.println("home page test");
	}
	
	@Test(dependsOnMethods="HomePageTest")
	public void accountPageTest() {
		System.out.println("Accounts Page Test");
		Assert.assertTrue(true);
	}
	
	@Test(dependsOnMethods = "accountPageTest")
	public void accountDetailsTest() {
		System.out.println("Account details page");
	}
	
	
}
