package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

/*
 * open automation appplication
 * enter name in the textbox
 */

public class demowebdrivertest {
	 WebDriver driver = new ChromeDriver();
     
	 
	 @Test(priority=1)
  public void openApp() {
	  driver.get("https://testautomationpractice.blogspot.com/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  System.out.println("Successfully logged into application");
  }
  
  @Test(priority=2)
  public void enterdetails() {
	  driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Janu");
	  System.out.println("successfully entered the details");
  }
  
}
