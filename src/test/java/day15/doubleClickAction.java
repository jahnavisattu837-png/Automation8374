package day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class doubleClickAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		
		WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement copyText = driver.findElement(By.xpath("//button[@ondblclick='myFunction1()']"));
		
		box1.clear();
		box1.sendKeys("Welcome");
		
		Actions act = new Actions(driver);
		
		act.doubleClick(copyText).perform();
		System.out.println("double click and copied");
		
		String textt = box2.getAttribute("value");
		System.out.println(textt);
		
		
		//validation : box2 should cantains "Welcome" -- we need to compare 
		if(textt.equals("Welcome")) {
			System.out.println("text copied");
		}
		else {
			System.out.println("not copied");
		}
		
		

	}

}
