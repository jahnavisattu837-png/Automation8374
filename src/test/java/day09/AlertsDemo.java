package day09;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;


public class AlertsDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		//driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		/*//Normal alert with OK button
		Thread.sleep(5000);
		//driver.switchTo().alert().accept();
		
		Alert myalert = driver.switchTo().alert();
		System.out.println(myalert.getText());//getText will print the Text
		myalert.accept();
		System.out.println("alert acepted"); */
		
		/*//COnfirmation alert handing:
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		//driver.switchTo().alert().accept();//this method will click on ok button in the alert
		driver.switchTo().alert().dismiss();//this method will click on dismiss button in the alert
		System.out.println("alert dismissed"); */
		
		//Prompt alert
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Alert myalert = driver.switchTo().alert();
		Thread.sleep(5000);
		myalert.sendKeys("Welcome");
		myalert.accept();
		System.out.println("prompt done");
		
		
		
		
	}

}
