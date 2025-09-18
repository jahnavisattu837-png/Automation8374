package day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		
		//select single option
		driver.findElement(By.xpath("//input[@value='Java']"));
		System.out.println("java selected");
		//capture all options from dropdown
		List<WebElement> options = driver.findElements(By.xpath("//ul[@class='multiselect-container dropdown-menu']//li"));
		System.out.println(options.size());
		//printing options from dropdown
		for(WebElement x : options) {
			
			System.out.println(x.getText());
			
			if(x.getText().equals("Java") || x.getText().equals("Angular") ||  x.getText().equals("Python")) {
				x.click();
			}
		}
		

	}

}
