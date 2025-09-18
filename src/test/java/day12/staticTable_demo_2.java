package day12;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class staticTable_demo_2 {

	public static void main(String[] args) throws Throwable{
		try {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement web = driver.findElement(By.xpath("//div[@class='widget-content']//table[@name='BookTable']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", web);
		js.executeScript("arguments[0].style.background='yellow';", web);
		System.out.println("table element found");
		driver.quit();
		}
		catch(Exception exception) {
			System.out.println("unable to find the element " + exception.getClass().getSimpleName());
		}
		
	}

}
