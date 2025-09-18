package day09;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class HandleAuthenticatedPopUp {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		//webdriver exception will comes if u provide https:// in the url  http://admin:admin@https://the-internet.herokuapp.com/basic_auth
		

	}

}
