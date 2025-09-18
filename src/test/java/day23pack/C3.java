package day23pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C3 {
	
	
  @Test
  public void sln() {
	  System.out.println("this is sln");
  }
  
 @BeforeSuite
   void bt() {
	 System.out.println("this is before suit");
  }
  
  @AfterSuite
  void at() {
	  System.out.println("this is after suit");
  }
}
