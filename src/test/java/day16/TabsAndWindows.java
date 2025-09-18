package day16;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		
		driver.switchTo().newWindow(WindowType.TAB);//this will help to open anothr link in a new window
		//this will help to land on new web or new window aircanada window
		
        driver.get("https://www.aircanada.com/home/in/en/aco/flights")		;
        
        driver.manage().window().maximize();
        
        
        driver.switchTo().newWindow(WindowType.WINDOW);//this will help to open anothr link in a new window
		//this will help to land on new web or new window aircanada window
		
        driver.get("https://www.aircanada.com/home/in/en/aco/flights")		;
        
        driver.manage().window().maximize();
        
        
        
        
		

	}

}
