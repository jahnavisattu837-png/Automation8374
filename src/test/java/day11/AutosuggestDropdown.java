package day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutosuggestDropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> boxsize = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		System.out.println("Number of rows: " + boxsize.size());
		WebElement web = driver.findElement(By.xpath("//table[@name='BookTable']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String originalStyle = web.getAttribute("style") ;
		js.executeScript("arguments[0].scrollIntoView(true);", web);
		js.executeScript("arguments[0].style.border='3px solid red'; arguments[0].style.background='purple';", web);
		 // Unhighlight after 2 seconds
		js.executeScript(
			    "var element = arguments[0];" +
			    "var original = arguments[1];" +
			    "setTimeout(function() {" +
			    "    element.setAttribute('style', original);" +
			    "}, 10000);",
			    web, originalStyle
			);
		js.executeScript("arguments[0].setAttribute('style',arguments[1]);", web,  originalStyle);
		
	}

}
