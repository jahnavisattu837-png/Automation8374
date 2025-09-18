package day24;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {

	@Test(priority=1)
	void Openapp() {
		Assert.assertTrue(true); 
	}
	
	@Test(priority=2, dependsOnMethods= {"Openapp"})
	void login() {
		Assert.assertTrue(false);//if dependencyMethodopenapp is failed then fail the login as well
	}
	
	@Test(priority=3,dependsOnMethods= {"Openapp","login"})
	void search() {
		Assert.assertTrue(true);
	}
	
	@Test(priority=4)
	void advsearch() {
		Assert.assertTrue(true);
	}
	@Test(priority=5)
	void logout() {
		Assert.assertTrue(true);
	}

}
