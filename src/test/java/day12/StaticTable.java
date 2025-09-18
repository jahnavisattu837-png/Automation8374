package day12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//total num of rows- single table, if t is multple give the tr tagname and contnue
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("Number of rows " + rows);
		//total num of colums
		int columns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("Number of columns " + columns);
       //read 	specific data from table	
		String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[2]")).getText();
		System.out.println(bookname);
		String bookprice = driver.findElement(By.xpath("//table[@name='BookTable']//tr[4]//td[4]")).getText();
		System.out.println(bookprice);
		
		//read data from all rows and clomuns
		System.out.println("BookName"+"\t"+"Author"+ "\t"+ "Subject" + "\t" + "Price");//here we  have sepaarted tag name thats why headers are seperated
		for(int r =2; r<=rows; r++) {  //repeating rows
		
			    for( int c = 1; c<=columns; c++) {//repeating columns
				  
			    	String values = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();// this is the syntax for adding variables to xpath
			    	System.out.print(values + "\t");
			}
			System.out.println();    
		}
		
		System.out.println("###################");
		//print book names whose author is mukesh
		for(int r1=2; r1<=rows;r1++) {
			
			String authorname = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r1+"]//td[2]")).getText();
			if(authorname.equals("Mukesh")) {
				String booksname = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r1+"]//td[1]")).getText();
				System.out.println(booksname + "\t" + authorname);
				
		}
			
		
			
		}
		//to print the sum of values 
		int total=0;
		
		for (int r2=2; r2<=rows;r2++) {
			String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r2+"]//td[4]")).getText();
			total = total+ Integer.parseInt(price);
			
		}
		System.out.println("sum of all book prices is " + total);
		

	}

}
