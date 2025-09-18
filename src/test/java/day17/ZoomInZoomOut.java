package day17;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		//driver.manage().window().maximize();
		driver.manage().window().minimize();//helps to minimize the page
		driver.manage().window().maximize(); //helps to maximize the page
		Thread.sleep(5000);
		
		//to zoom in or zoom out the page use the help of javascript
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(5000);
		js.executeScript("document.body.style.zoom='100%'");
		Thread.sleep(5000);
		js.executeScript("document.body.style.zoom='75%'");
		Thread.sleep(5000);
		
	}

}
