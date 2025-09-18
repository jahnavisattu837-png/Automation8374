package day05;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class getMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver(); //webdriver object
		driver.get("https://www.aircanada.com/home/in/en/aco/flights");//get url
		String act_title = driver.getTitle();//storing the title in a string variable 
		System.out.println(act_title);//get title 
		System.out.println(driver.getCurrentUrl()); //get current url
		//System.out.println(driver.getPageSource()); //get page surce
		//String window_id = driver.getWindowHandle(); //getwindowhandle
		//System.out.println("window ID is " + window_id); //o/pID8D06C0214CD805E3BEF8C5F50E33FD14
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[@class='ot-cookie-policy-link']")).click();//.click is method to click the webelement
		//Set<String> window_ids = driver.getWindowHandles();//if we dont want to print the id in set then use for each loop
		//System.out.println(window_ids);
		Set<String> window_ids = driver.getWindowHandles();
		List <String>myList = new ArrayList<>(window_ids);
		System.out.println(myList);
		//to print the output in array format using for each loop
		for (String x : window_ids ) {
			System.out.println(x);
		}
		
		
	}

}
