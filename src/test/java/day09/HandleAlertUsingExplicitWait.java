package day09;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlertUsingExplicitWait {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		WebDriverWait mydriver = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert myalert = mydriver.until(ExpectedConditions.alertIsPresent())	;	
		System.out.println(myalert.getText());//getText will print the Text
		myalert.accept();
		System.out.println("alert accepted"); 

	}

}
