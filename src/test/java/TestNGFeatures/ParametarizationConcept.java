package TestNGFeatures;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametarizationConcept {
	
	
	@Parameters("browser")
	@Test
	public void openBrowser(String browser) {
		System.out.println("open Browser method");
		
		if(browser.equals("Chrome")) {
			System.out.println("Chrome Browser opened");
		}else if(browser.equals("Firefox")){
			System.out.println("Firefox Browser opened");
		}else {
			System.out.println("Edge Browser opened");
		}
	}
	
	
	
	
	
}
