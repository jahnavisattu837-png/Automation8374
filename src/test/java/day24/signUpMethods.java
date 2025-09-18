package day24;

import org.testng.annotations.Test;

public class signUpMethods {
	@Test(priority=1,groups= {"regression"})
	
	void signupByEmail() {
		System.out.println("This is signup by email method...");
	}
	
   @Test(priority=2,groups= {"regression"})
	
	void signupByfacebook() {
		System.out.println("This is signup by facebook method...");
	}
	
	@Test(priority=3,groups= {"regression"})
	
	void signupByTwitter() {
		System.out.println("This is signup by twitter method...");
	}

}
