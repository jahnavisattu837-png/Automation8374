package day23;

import org.testng.annotations.*;

public class AllAnnotations {

	@BeforeSuite
	void bs() {
		System.out.println("this is before suit");
	}

	@AfterSuite
	void as() {
		System.out.println("this is after suit");
	}

	@Test
	void abc() {
		System.out.println("this is abc");
	}
	
	@Test
	public void xyz() {
		System.out.println("this is xyz");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("this is before test");
	}
	
	@AfterTest
	void at() {
		System.out.println("this is after test");
	}
}
