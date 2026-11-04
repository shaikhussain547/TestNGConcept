package TestNGFeatures;

import org.testng.annotations.Test;

public class PriorityConcept {

	@Test(priority = 1)
	public void openBrowser() 
	{
		System.out.println("open Browser");
	}
	
	@Test(priority = 2)
	public void launchApplication() 
	{
		System.out.println("launch Application");
	}
	
	@Test(priority = 3)
	public void enterUsername() 
	{
		System.out.println("enter username");
	}
	
	@Test(priority = 4, enabled = false)
	public void enterPassword() 
	{
		System.out.println("enter password");
	}
	
	@Test(priority = 5)
	public void clickLoginBtn() 
	{
		System.out.println("click login button");
	}
	
	@Test(priority = 6)
	public void verifyLogin() 
	{
		System.out.println("verify login");
	}
}
