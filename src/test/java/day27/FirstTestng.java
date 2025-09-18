package day27;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Date;


/*
 * open app
 * login to applicaion
 * logout from application
 */

public class FirstTestng {
	@Test(priority = 1)
   void app() {
	   System.out.println("opening application");
	   Assert.assertTrue(false);
   }
	@Test(priority = 2, dependsOnMethods= {"app"})
   void login() {
	   System.out.println("logging into application");
   }
	@Test(priority = 3, dependsOnMethods= {"login"})
   void logout() {
	   System.out.println("loggoing out from application");
   }
}
