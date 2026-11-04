package RetryLogic;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestLevelRetry {
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void Test1() {
		System.out.println("In Test 1 Method");
		Assert.assertEquals(false, true);
	}
	
	@Test
	public void Test2() {
		System.out.println("In Test 2 Method");
		Assert.assertEquals(false, true);
	}
	
	
}
