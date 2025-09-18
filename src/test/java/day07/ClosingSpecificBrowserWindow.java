package day07;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClosingSpecificBrowserWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.geeksforgeeks.org/python-programming-language-tutorial/");
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(
				driver, Duration.ofSeconds(10)
				);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='cookie-text']//a[contains(@href,'cookie')]"))).click();
		driver.manage().window().maximize();
		
		Set<String> windowID=driver.getWindowHandles();
		System.out.println(windowID);
		
		//convert the set to list because set cannot gve the index value, whwre as list will give it
		
	//Approach1
		//List<String> windowList = new ArrayList(windowID);
		
		//String parentID = windowList.get(0);
		//String childID = windowList.get(1);
		
		//driver.switchTo().window(parentID);
		//System.out.println(driver.getTitle());
		
		//driver.switchTo().window(childID);
		//System.out.println(driver.getTitle()); 
		
		//Approach 2 : if there are multiple windows then how can we use? so use for each loop
		
		for ( String x : windowID ) {
			
			String title = driver.switchTo().window(x).getTitle();
			
			if(title.equals("Privacy Policy | GeeksforGeeks") || title.equals("Python Tutorial | Learn Python Programming Language | GeeksforGeeks")) {
				//here i used or operator because if we want both windows ro close we can use like this
				driver.close();
				System.out.println("windows closed");
			}
			
			
		}
		
		
		

	}


}
