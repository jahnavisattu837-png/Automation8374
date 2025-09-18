package day11;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownsDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.xpath("//select[@id='country']"));
		Select dropdown = new Select(element);
		dropdown.selectByVisibleText("France");
		System.out.println("France selected from dropdown");
		dropdown.selectByValue("usa");
		System.out.println("usa selected from dropdown");
		dropdown.selectByIndex(1);
		System.out.println("canada is selected from dropdown");
		//to capture all options from dropdown
		List<WebElement> x = dropdown.getOptions();
		System.out.println(x.size());
		
		//normal for loop to print the options in console
		
		for (int i = 0; i<x.size(); i++){
			System.out.println(x.get(i).getText());
			
		}
		
		//for each loop
		
		/*for( WebElement op:x) {
			System.out.println(op.getText());
		}*/
		
		
		
		
	}

}
