package day07;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalMethods {

	public static void main(String[] args) throws MalformedURLException {
		
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://www.aircanada.com/home/in/en/aco/flights");	
		//both above and below lines are same
		//or
		//URL mynewurl = new URL("https://www.aircanada.com/home/in/en/aco/flights");
		
		driver.navigate().to("https://www.aircanada.com/home/in/en/aco/flights");
		driver.navigate().to("https://www.aircanada.com/aeroplan/member/enrolment?lang=en-CA");
		
		driver.navigate().back();
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());//getCurrentURl will returns the crrent url
		try {
		driver.navigate().refresh();
		System.out.println("page refreshed");
		}
		catch(Exception e){
			System.out.println("page didnt refresh");
			
		}
		

	}

}
