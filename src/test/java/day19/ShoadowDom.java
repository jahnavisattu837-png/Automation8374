package day19;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoadowDom {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://books-pwakit.appspot.com/");
		driver.manage().window().maximize();
		
		//This Element is inside 2 nested shadow DOM.
		String cssSelectorForHost1 = "book-app[apptitle='BOOKS']";
		String cssSelectorForHost2 = "book-home[class='_page']";
		Thread.sleep(1000);
		SearchContext shadow0 = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow1 = shadow0.findElement(By.cssSelector("book-home[class='_page']")).getShadowRoot();
		Thread.sleep(1000);
		shadow1.findElement(By.cssSelector(".books-bg"));
		

	}

}
