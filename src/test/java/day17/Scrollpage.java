package day17;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class Scrollpage {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = driver;
		
		//Approach 1 : scroll page by pixel number
		
		/*js.executeScript("window.scrollBy(0,3000)", "");
		System.out.println(js.executeScript("return window.pageYOffset;")); //o/p is 3000*/
		
		//Approach 2: scroll page till element is visible
		/**WebElement element = driver.findElement(By.xpath("//div[@id='PageList1']//h2"));
		js.executeScript("arguments[0].scrollIntoView();", element);
		System.out.println(js.executeScript("return window.pageYOffset;"));//this will return the element pixel value means the elemet located in which pixel range of y axis**/
		
		
		//Approach 3: scroll page till end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)"); //this parameter will help to scroll til end of the page
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//Approach 4 : scroling up to intial postion
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"); //this parameter will help to scroll to intial page 
		System.out.println(js.executeScript("return window.pageYOffset;"));//0 because it went to stating of the page 
		
		//to do horizontal scroll then change Y to X and Height to Width
		
	}

}
