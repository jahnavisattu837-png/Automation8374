package day25;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class dataProviders {
	
	WebDriver driver;
	@BeforeClass
	void setup() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("this is setup method");
	}
	
	@Test
	void testLogin() {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='form-control' and @id= 'input-email']")).sendKeys("pavanol123@gmail.com");
		driver.findElement(By.xpath("//input[@class='form-control' and @id= 'input-password']")).sendKeys("test@123");
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
	}
	
	@Test
	void tearDown() {
		driver.close();
	}
	
	

}
