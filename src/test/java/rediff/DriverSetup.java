package rediff;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverSetup {
	
	WebDriver driver;
	String baseURL = "https://www.rediff.com";
	
	public WebDriver getDriver(String browser) {
		if(browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		else {
			System.out.println("Enter chrome or edge");
		}
		
		driver.get(baseURL);
		driver.manage().window().maximize();
		return driver;
	}
	
	public void tearDown() {
		driver.quit();
		System.out.println("Browser closed successfully");
	}
}