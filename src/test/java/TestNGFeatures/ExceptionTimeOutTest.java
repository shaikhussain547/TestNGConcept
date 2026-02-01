package TestNGFeatures;

import org.testng.annotations.Test;
import org.testng.internal.thread.ThreadTimeoutException;

public class ExceptionTimeOutTest {
	
	String name;

	@Test(invocationTimeOut = 3000)
	public void timeoutTest() throws InterruptedException {
		System.out.println("Waiting 4 seconds");
		Thread.sleep(4000);
		System.out.println("Completed within timout");
	}
	
	@Test(invocationTimeOut = 3000, expectedExceptions=ThreadTimeoutException.class)
	public void test1() throws InterruptedException{
		System.out.println("Waiting 4 seconds");
		Thread.sleep(4000);
		System.out.println("Completed within timout"); //Wont print in console
	}
	
	@Test(expectedExceptions = {ArithmeticException.class, NullPointerException.class})
	public void test2() {
		System.out.println("Login step");
		ExceptionTimeOutTest obj = null;
		System.out.println(obj.name);
		System.out.println("Bye");
		
	}
	
	
	
}
