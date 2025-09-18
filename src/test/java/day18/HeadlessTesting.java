package day18;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

/*Test case
 * 1) Launch browser(chrome)
 * 2) Open URL www.aircanada.com
 * 3)validate title should be Air canada
 * 4)close the browser
 * 
 * 
 * 
 * 
*/

public class HeadlessTesting {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch chrome browser
		//ChromeDriver driver = new ChromeDriver();// this will help to launch chrome browser
		//we can also write as
		//*************browser must be installed in system*********** to launch the browser
		
		ChromeOptions options = new ChromeOptions();
		//options instance we can do setings
		options.addArguments("--headless=new");//setting for headless testing
		
		WebDriver driver = new ChromeDriver(options);// this will helps to call the options method and its settings
		//WebDriver driver = new EdgeDriver();// this will also help to launch edge browser 
		//ChromeDriver driver = new ChromeDriver();// this will help to launch chrome browser lly for firefoxbrowser also
		//open the url
		driver.get("https://www.aircanada.com");//we should write in string type
		//validate title should be "expected"
		Thread.sleep(5000);//if browser is taking time to load the url
		String act_title = driver.getTitle();//gettitle is to fetch the title
		System.out.println("Actual title: " + act_title);
		 if(act_title.trim().equalsIgnoreCase("Book Flights Online | Air Canada")) {
	            System.out.println("test passed");
	        } else {
	            System.out.println("test failed");
	        }
		//close browser
		//driver.close();
		//wb.quit();
		


	}

}
