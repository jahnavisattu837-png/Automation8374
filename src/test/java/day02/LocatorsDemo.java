package day02;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class LocatorsDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.aircanada.com/");
		//Thread.sleep(5000);
		driver.manage().window().maximize();
		Thread.sleep(5000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));  
        //wait.until(ExpectedConditions.presenceOfElementLocated(By.name("acSiteSearchInput")));
		//name locator
		//driver.findElement(By.name("acSiteSearchInput")).sendKeys("flights");//to get the name in the html we can get it 
		//id locator
		//wait.until(ExpectedConditions.presenceOfElementLocated(By.id("libraUserMenu-joinNowContent")));
		//boolean elementdisplay = driver.findElement(By.id("libraUserMenu-joinNowContent")).isDisplayed();
		//System.out.println(elementdisplay);
		//linkText
		//driver.findElement(By.linkText("Travel to and from Israel")).click();
		// & partialLinkText
		//driver.findElement(By.partialLinkText("Israel")).click();
		
		//class attribute xpath 
		//List<WebElement> headerLinks = driver.findElements(By.className("slider-section"));
		//System.out.println("count is " + headerLinks.size());
		
		//tag name xpath
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("a")));
		List<WebElement> links = driver.findElements(By.tagName("a"));//a is anchor tag which helps to find the links of webelements 
		System.out.println("links count is "+ links.size());
		
		//similarly image as wwell just pass "img"
		
		
		
		
	}

}
