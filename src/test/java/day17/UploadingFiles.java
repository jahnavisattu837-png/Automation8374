package day17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadingFiles {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		
		/**single file upload
		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\akbar\\Downloads\\Text1.txt");
		//to validate Text.1 is properly uploaded or not?
		if(driver.findElement(By.xpath("provide xpath of that file")).getText().equals("Text1.txt")) {
			System.out.println("file is updloaded");
		}
		else {
			System.out.println("file not uploaded");
		}  */
		
		//Multiple files upload
		//if you do below method then text1 will replace texxt2 so below is wromg
		//driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\akbar\\Downloads\\Text1.txt");
		//driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\akbar\\Downloads\\Text2.txt");
		
		String file1 = "C:\\Users\\akbar\\Downloads\\Text1.txt";
		String file2 =  "C:\\Users\\akbar\\Downloads\\ReadMeNow.txt";
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1 + "\n" + file2);
		driver.findElement(By.xpath("//form[@id='multipleFilesForm']//button")).click();
		String  element2 = driver.findElement(By.xpath("//p[@id='multipleFilesStatus']")).getText();
		System.out.println(element2);
		String expectedText = "Multiple files selected:\n"
                + "Text1.txt, Size: 198 bytes, Type: text/plain\n"
                + "ReadMeNow.txt, Size: 516 bytes, Type: text/plain";
		
		
		if(element2.equals(expectedText)) {
			System.out.println("**********multiple files uploaded************");
		}
		else {
			System.out.println("not uploaded");
		}
		
		
		///validatiojn of number of files upaloded?
		//int files = driver.findElement(By.xpath("//p[@id='multipleFilesStatus']")).size();
		
		
				
		

	}

}
