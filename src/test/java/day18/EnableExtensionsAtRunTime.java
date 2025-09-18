package day18;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRunTime {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--incognito");
		File file = new File("E:\\downloadsfiles\\SelectorsHub.crx");
		options.addExtensions(file);
		WebDriver driver = new ChromeDriver(options);// this will helps to call the options method and its settings
		driver.get("https://text-compare.com/");
		
	}

}
