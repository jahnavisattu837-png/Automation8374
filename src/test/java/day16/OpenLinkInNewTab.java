package day16;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkInNewTab {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		Actions act = new Actions(driver);
		WebElement reg_link = driver.findElement(By.xpath("//div[@class='laptops']//a[1]"));
		act.keyDown(Keys.CONTROL).click(reg_link).keyUp(Keys.CONTROL).perform();
		//switching to reg_link window or page
		Set<String> id = driver.getWindowHandles();
		//indexing concept is not available in set hence converting to list
		List<String> ids = new ArrayList(driver.getWindowHandles());
		driver.switchTo().window(ids.get(1));
		//below line helps to switch back to main page
	
		driver.switchTo().window(ids.get(0));
		driver.switchTo().window(ids.get(1)).close();
		
		
		

		
		
		
		

	}

}
