package day23;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	
	
	//@Test
	void test_hardassertions() {
		System.out.println("testing");
		System.out.println("testing");
		Assert.assertEquals(1,3); // if this is pass then only below lines will execute if assert is not equal then blow lines will not exctue
		System.out.println("testing@#$%^");
		System.out.println("testing@#$%^&");
		//after hard assertion failed then next lines will not execute this is limitation
		
	}
	
	@Test
	void test_softassertions() {
		System.out.println("testing");
		System.out.println("testing");
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(1,3); // if this is pass/fail all lines will execute
		System.out.println("testing@#$%^");
		System.out.println("testing@#$%^&");
		sa.assertAll(); //mandatory this will do right validation if we wont put this then this method will return pass
		
	}

}
