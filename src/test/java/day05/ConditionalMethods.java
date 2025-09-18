package day05;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ConditionalMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.aircanada.com/home/in/en/aco/flights");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//implicit wait method
		//isDisplayed()
		WebDriverWait waitt = new WebDriverWait(driver, Duration.ofSeconds(20)); //explicit wait method
		WebElement element = waitt.until(ExpectedConditions.elementToBeClickable(By.xpath("//h1[@class='ac-page-title']"))); //explicit wait method
		System.out.println("Element is displayed " + element.isDisplayed());
		//or
		//boolean element1 = driver.findElement(By.xpath("//h1[@class='ac-page-title']")).isDisplayed();
		//System.out.println("element found " + element1 );
		//is enabled()
		boolean element2 = driver.findElement(By.xpath("//h1[@class='ac-page-title']")).isEnabled();
		System.out.println("element enabled " + element2);
		
		
		//is selected
		 // --- Handle cookie banner ---
        // Try to find and click the cookie accept/close button if present
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement cookieButton = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[@id='onetrust-accept-btn-handler']")
		));
		cookieButton.click();
		System.out.println("Cookie banner closed.");
		    
			WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(15));
	        WebElement element3 = wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='abc-form-element-checkbox-container']")));
			element3.click();
			System.out.println("element selcted after user clicks " + element3.isSelected());
			
	}

}
