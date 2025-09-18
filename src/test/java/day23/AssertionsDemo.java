package day23;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
	
	@Test
	void testTitle() {
		String exp = "abbu";
		String act = "abbus";
		//Assert.assertEquals(exp, act);
		
		if(exp.equals(act)) {
			System.out.println("test passed");
			Assert.assertTrue(true);
		}
		else {
			System.out.println("test failed");
			Assert.assertTrue(false);
		}
				
	}

}
