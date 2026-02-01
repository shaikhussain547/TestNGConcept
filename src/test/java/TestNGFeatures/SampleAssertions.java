package TestNGFeatures;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SampleAssertions {

	@Test
	public void hardAssert() {
		System.out.println("Hard Assertion test started");
		int actual = 10;
		int expected = 10;
		Assert.assertEquals(actual, expected,"Values mismatched");
		expected = 10 - 5;
		Assert.assertEquals(actual, expected,"Values mismatched"); //If this assertion fails, Remaining code will be ignored while automation.
		System.out.println("Hard Assertion test completed");
	}
	
	@Test
	public void softAssert() {
		System.out.println("Soft Assertion test started");
		SoftAssert sftAsrt = new SoftAssert();
		int actual = 10;
		sftAsrt.assertEquals(actual, 10,"Values mismatched");
		sftAsrt.assertEquals(actual, 100,"Values mismatched");
		System.out.println("Soft Assertion test completed");
		sftAsrt.assertAll();
	}
	
	
	
	
	
	
}
