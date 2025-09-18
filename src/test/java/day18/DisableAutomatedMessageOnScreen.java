package day18;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatedMessageOnScreen {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		//options instance we can do setings
		options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});//setting for headless testing
		
		WebDriver driver = new ChromeDriver(options);// this will helps to call the options method and its settings
		//WebDriver driver = new EdgeDriver();// this will also help to launch edge browser 
		//ChromeDriver driver = new ChromeDriver();// this will help to launch chrome browser lly for firefoxbrowser also
		//open the url
		driver.get("https://www.aircanada.com");//we should write in string type
		//validate title should be "expected"
		String act_title = driver.getTitle();//gettitle is to fetch the title
		System.out.println("Actual title: " + act_title);
		 if(act_title.trim().equalsIgnoreCase("Book Flights Online | Air Canada")) {
	            System.out.println("test passed");
	        } else {
	            System.out.println("test failed");
	        }


	}

}
