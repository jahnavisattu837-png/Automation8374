package day30;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class POM_test_demo {

	WebDriver driver;
	
	//constructor
	POM_test_demo(WebDriver driver){
		this.driver=driver;
	}
	
	//locators
	
	By txt_username_loc = By.xpath("//input[@id='name']");
	By txt_email_loc = By.xpath("//input[@id='email']");
	By txt_phone_loc = By.xpath("//input[@id='phone']");
	
	//action methods
	public void setUserName(String user) {
	driver.findElement(txt_username_loc).sendKeys(user);;
	}

	public void setEmail(String email) {
	driver.findElement(txt_email_loc).sendKeys(email);
	}
	
	public void setPhone(String phone) {
	driver.findElement(txt_phone_loc).sendKeys(phone);
	}

}
