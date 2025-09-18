package day22;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRMTest {
	 WebDriver driver = new ChromeDriver();
	 
  @Test(priority = 1)
    void openApp() {
	  driver = new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }
  @Test(priority = 2)
  void testlogo() {
	  //driver. //this we cannot directly access because Webdriver method is created in above non class method so add webdriver step in class level
	  boolean status = driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
	  System.out.println("logo is displayed ----" + status);
  }
  @Test(priority = 3)
  void testLogin() {
	  driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	  driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//div[@class='oxd-form-actions orangehrm-login-action']")).click();
  }
  @Test(priority = 4)
  void testLogout() {
	  driver.close();
  }
}
