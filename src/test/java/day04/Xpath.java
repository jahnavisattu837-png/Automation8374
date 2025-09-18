package day04;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.aircanada.com");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		try {
			//single attribute xpath
		//driver.findElement(By.xpath("//*[@class='ac-page-title']"));
			
		System.out.println("Element Located");
		}
		catch (NoSuchElementException  exception) {
			System.out.println("Element does not exists" +exception.getMessage());
		}
	}

}
