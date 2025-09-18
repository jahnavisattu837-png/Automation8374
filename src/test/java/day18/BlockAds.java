package day18;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BlockAds {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("load-extension=E:\\extensions\\AdBlockSource");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://text-compare.com/");
	}

}
