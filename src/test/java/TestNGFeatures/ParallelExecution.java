package TestNGFeatures;

import org.testng.annotations.Test;

public class ParallelExecution {
	
	@Test
	public void method1() throws InterruptedException {
		Thread.sleep(6000);
		System.out.println("Method 1");
	}
	
	@Test
	public void method2() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("Method 2");
	}
	
	
	
}
