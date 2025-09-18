package day22;

import org.testng.annotations.Test;

/* 1) Open app
 * 2) Login
 * 3) Logout
 */

public class FirstTestCaseTEST {
	
	@Test(priority = 1) //priority is the attaribute which is optional if you want the order we can specify prory
	void openapp(){
		System.out.println("open app ....");
	}
	@Test(priority = 2)
	void login(){
		System.out.println("login");
	}
	@Test(priority = 3)
	void logout(){
		System.out.println("logout");
	}
}
