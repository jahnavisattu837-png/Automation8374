package day16;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		Actions act = new Actions(driver);
		
		WebElement min_slider = driver.findElement(By.xpath("//div[contains(@class,'ui-slider')]//span[1]"));
		System.out.println("location of min slider" + min_slider.getLocation());//to get both x and y locations
		
		
		int x = min_slider.getLocation().getX();
		System.out.println("current location of x is" + x);
		act.dragAndDropBy(min_slider, 100, 0).perform();//sometimes exact value wont return + or -5 values will return
		System.out.println("location of the slider after moving" + min_slider.getLocation() );
		
		
		WebElement max_slider = driver.findElement(By.xpath("//div[contains(@class,'ui-slider')]//span[2]"));
		System.out.println("location of max slider" + max_slider.getLocation());//to get both x and y locations
		//.get(X) -- is used to get single location
		
		//act.dragAndDropBy(max_slider, -100, 2019).perform();//sometimes exact value wont return + or -5 values will return
		//System.out.println("location of the slider after moving" + max_slider.getLocation() );
		
		// - minus is used to reduce y axis
		WebElement slider = driver.findElement(By.xpath("//div[contains(@class,'ui-slider')]"));
		Dimension size = slider.getSize();//dimension is a class available in selenium
		int width = size.getWidth();   // X-axis length (horizontal)
		int height = size.getHeight(); // Y-axis length (vertical
		System.out.println("Size: Width = " + width + ", Height = " + height);

	}

}
