package day08;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class HandleCheckBoxMEthods {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//single check box selection
		driver.findElement(By.xpath("//input[@id='sunday']")).click();
		//multiple check box selection
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		//normal for loop
		//for(int i = 1; i<checkboxes.size(); i++) {
		//	checkboxes.get(i).click();
		//}
		
		//for each loop
//		for (WebElement chckbox : checkboxes) {
//			
//			chckbox.click();
//			
//		}
//		
//		System.out.println("selected all checkboxes");
		
		//approach 3:
		//formula: total number of checkboxes = how many checkboxes we want to select - starting index(we will get)
		//here 4 is the starting index value as per above formula
		for (int i=4; i<checkboxes.size(); i++) {
		
			checkboxes.get(i).click();
			
		}
		for (int i=0; i<checkboxes.size(); i++) {
			
			  if(checkboxes.get(i).isSelected()) {//is selcted usage
				  
				  checkboxes.get(i).click();
			
		}
			
			
	}
	}

}
