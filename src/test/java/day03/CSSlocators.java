package day03;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CSSlocators {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.aircanada.com/home/in/en/aco/flights");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//method or command to put implicit wait
		Thread.sleep(5000);
		System.out.println("tag id css printed");
		driver.findElement(By.cssSelector("span#libraUserMenu-joinNowContent"));// tag and id combination
		// driver.findElement(By.cssSelector("header.default ngx-ac-header"));
		//tag attribute
		try {
		    driver.findElement(By.cssSelector("[class='ac-page-title']"));
		    // If no exception, element exists
		    System.out.println("Element found!");
		} catch (Exception e) {
		    // If exception, element does not exist
		    System.out.println("Element not found!");
		}
		

	}
	
	

}
