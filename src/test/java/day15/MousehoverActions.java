package day15;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MousehoverActions {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement devices = driver.findElement(By.xpath("//button[@class='dropbtn']"));
		WebElement mobiles = driver.findElement(By.xpath("//div[@class='dropdown-content']//a[text()='Mobiles']"));
		
		Actions act = new Actions(driver);
		
		//mousehoveraction
		Thread.sleep(3000);
		//act.moveToElement(devices).moveToElement(mobiles);//with this line we cannot see the action in UI
		//act.moveToElement(devices).moveToElement(mobiles).click().build().perform();//build and perform is mandatory to add in action elements build is too create an action and perform is to perform an action
		act.moveToElement(devices).moveToElement(mobiles).click().perform();//here perform method itself will build and complete the action
		
		

	}

}
