package day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicTable {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
		options.addArguments("--disable-extensions");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		// driver.findElement(By.xpath("//ul[@class='pagination']"));
		// clciking on each page
		for (int p = 1; p <= 4; p++) {

			if (p > 1) {

				WebElement element = driver.findElement(By.xpath("//ul[@class='pagination']//*[text()=" + p + "]"));
				element.click();
				Thread.sleep(5000);

			}

			int noOfRows = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
			
			// Print header only once
			if (p == 1) {
			    System.out.printf("%-5s %-25s %-10s%n", "ID", "Name", "Price");
			    System.out.println("---------------------------------------------------");
			}
			for (int r = 1; r <= noOfRows; r++) {

				String ID = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]/td[1]")).getText();
				String deviceName = driver
						.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]/td[2]")).getText();
				String amount = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]/td[3]"))
						.getText();
				// Remove $ and convert to double
			    double price = Double.parseDouble(amount.replace("$", ""));
			    
				
				//to slect only if prices is less than 15
				if(price<15) {
					WebElement checkbox = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+ r +"]/td[4]/input[@type='checkbox']"));
					 if(!checkbox.isSelected()) {
						 checkbox.click();
					 }
					 //to print selcted row
					 System.out.printf("%-5s %-25s %-10s %n", ID, deviceName, amount);
				}
				//to select all checkboxes
				//WebElement checkbox = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+ r +"]/td[4]/input[@type='checkbox']"));
				//checkbox.click();
				
				//this is to print al vaues in table inside for loop
				//System.out.printf("%-5s %-25s %-10s %n", ID, deviceName, amount);
			}
		}
	}
}
