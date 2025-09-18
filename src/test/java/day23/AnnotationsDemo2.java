package day23;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class AnnotationsDemo2 {

	@BeforeClass //this will execute only once
	void login() {
		System.out.println("This is login ...");
	}
	@AfterClass //this will execute only once
	void logout() {
		System.out.println("this is log out ");
	}
	@Test(priority = 1)
	void search() {
		System.out.println("this is search");
	}
	@Test(priority = 2)
	void advancedsearch() {
		System.out.println("this is advanced search");
	}
}
