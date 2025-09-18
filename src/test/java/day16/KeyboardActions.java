package day16;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {
	
	public static void main(String args[]) {

	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://text-compare.com/");
	driver.manage().window().maximize();
	Actions act = new Actions(driver);
	
	driver.findElement(By.xpath("//textarea[@name='text1']")).sendKeys("Welcome to java selenium");
    //ctrl+A
	act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
	//heyDown is to press the key down and keyUp is to release the key to up
	//using send keys we can send the text
	//Keys.Control--is the available method in selenium
	
	//ctrl+C
	act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
	
	//tab
	act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	
	//similarly for ENTER
	
	//ctrl+V
	act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

	}
}
