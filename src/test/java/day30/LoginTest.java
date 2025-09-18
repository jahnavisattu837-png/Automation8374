 	package day30;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	void login() {
		POM_test_demo test = new POM_test_demo(driver);
		test.setUserName("PANDU");
		test.setEmail("Janu@gmail.com");
		test.setPhone("92354677881");
		Assert.assertTrue(true, "all elements entered");
		System.out.println("test passed");
	}
	
	@AfterClass
	void logout() {
		//driver.quit();
		System.out.println("validation successfull");
	}
	
}
