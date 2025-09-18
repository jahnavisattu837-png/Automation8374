package day18;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotsDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		//full page screenshot
		/**TakesScreenshot ts = (TakesScreenshot)driver;
		ts.getScreenshotAs(OutputType.FILE);
		//store the above file in varible like below and File is inbuilt class
		File sourcefile =  ts.getScreenshotAs(OutputType.FILE);//getting the screenshot
		//one way but this is not dynamic
		//File targetFile = new File("E:\\selenium_class\\workspaceselenium\\seleniumWebdriver\\ScreenShots\\fullpage.png");
		//in future if we change the location of project then this below line helps 
		///************full page***************
		File targetFile = new File(System.getProperty("user.dir") + "\\ScreenShots\\fullpage.png");//location 
		sourcefile.renameTo(targetFile);//this will helps to store the sourcefile in targetfile**/
		
		// particular section screenshot
//		WebElement section = driver.findElement(By.xpath("//div[@class='region-inner footer-inner']"));
//		File sourcefile = section.getScreenshotAs(OutputType.FILE);//here webelement is an interface
//		File targetfile = new File(System.getProperty("user.dir") + "\\ScreenShots\\particularsection.png" );
//		sourcefile.renameTo(targetfile);
		
		// particular webelement screenshot : just provide the speccific webelement xpath
		WebElement section = driver.findElement(By.xpath("//div[@class='region-inner footer-inner']"));
		File sourcefile = section.getScreenshotAs(OutputType.FILE);// here webelement is an interface
		File targetfile = new File(System.getProperty("user.dir") + "\\ScreenShots\\particularWebelement.png");
		sourcefile.renameTo(targetfile);
		
		
	}

}
