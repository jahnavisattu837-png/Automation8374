package day14;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 {
	
	static void selectDateFromDatePicker(WebDriver driver, String expectedyear, String expectedmonth, String expecteddate ) {
		//select month and year 
				while(true) {
					String currentmonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
					String currentyear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
					
					if(currentmonth.equals(expectedmonth) && currentyear.equals(expectedyear)) {
						break;
					}
					
					driver.findElement(By.xpath("//a[@class='ui-datepicker-next ui-corner-all']")).click(); //next button xpath if we want prevous year just take xpath for previous year
						
					}
				
				//select the date
				List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				for (WebElement dt: allDates ) {
					
					if(dt.getText().equals(expecteddate)) {
						dt.click();
						break;
					}
					
				}
				
	}
	
	
		
	

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//switch to frame
		driver.switchTo().frame(0);
		//Method 1: using send keys if we have to enter date in input box
		
		//driver.findElement(By.xpath("//input[@class='hasDatepicker']")).sendKeys("08/13/2000"); //Month/dATE/YEAR FORAMT
		//System.out.println("janu bithday date entered");
		
		//Method 2: using date picker element
		//expected data
		String expectedyear = "2025";
		String expectedmonth = "August";
		String expecteddate = "2";
		driver.findElement(By.xpath("//input[@class='hasDatepicker']")).click(); //opens date picker element
		
		
		//selectMonthAndYear(driver,expectedyear,expectedmonth);
		//selectdate(driver,expecteddate);
		selectDateFromDatePicker(driver,expectedyear,expectedmonth,expecteddate);
		
		
//		//select month and year 
//		while(true) {
//			String currentmonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
//			String currentyear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
//			
//			if(currentmonth.equals(expectedmonth) && currentyear.equals(expectedyear)) {
//				break;
//			}
//			
//			driver.findElement(By.xpath("//a[@class='ui-datepicker-next ui-corner-all']")).click(); //next button xpath if we want prevous year just take xpath for previous year
//				
//			}
//		
//		//select the date
//		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
//		for (WebElement dt: allDates ) {
//			
//			if(dt.getText().equals(expecteddate)) {
//				
//				dt.click();
//				break;
//			}
//			
//		}
		

	}		

}

