package day19;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("total number of links " + links.size());
		
		int noOfBrokenLinks = 0;
		
		for(WebElement link : links) {
			
			String hrefattvalue = link.getAttribute("href");
			
			if(hrefattvalue==null || hrefattvalue.isEmpty()) {
				System.out.println("not possible to check");
				continue;
			}
		
			//hit url to server 
			
			URL linkurl = new URL(hrefattvalue);
			HttpURLConnection con = (HttpURLConnection) linkurl.openConnection(); //open connection to the server
			con.connect(); //connect to the server and send request to the server
			
			if(con.getResponseCode()>=400) {
				System.out.println(hrefattvalue + "=====>broken link");
				noOfBrokenLinks++;
			}
			else {
				System.out.println(hrefattvalue + "=====>not a broken link");
			}
			
		}
		
		System.out.println("no of broken links are " + noOfBrokenLinks);

	}

}
