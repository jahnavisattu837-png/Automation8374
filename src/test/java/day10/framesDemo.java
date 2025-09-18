package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class framesDemo {

	public static void main(String[] args) {
		//frame 1 validation:
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames");
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(element);
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
		System.out.println("Frame 1 validation done");
		//frame 2 validation: to come out from frame 1 use the below command;
		driver.switchTo().defaultContent();//switched to main page 
		WebElement element1 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(element1);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("1333");
		System.out.println("Frame 2 validation done");
		//frame 3 validation
		driver.switchTo().defaultContent();
		WebElement element2 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(element2);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("@$%^&*");
		System.out.println("Frame 3 validation done");
		//frame3 has inner frame : using index
		driver.switchTo().frame(0);
		//instead of direct click we can use javascriptexecutor or if click doeant works we can use java script executor
		WebElement wb = driver.findElement(By.xpath("//label[@for='i9']"));
		JavascriptExecutor jv = (JavascriptExecutor)driver;
		jv.executeScript("arguments[0].click();", wb );
		System.out.println("iframe radio button clicked");
		driver.switchTo().defaultContent();
		
	}

}
