package rediff;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class rediffHomePage {
	
	WebDriver driver;
	
	public rediffHomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void pageTitle() {
		System.out.println("Home page title - " + driver.getTitle());
	}
	
	public void clickBtn() {
		driver.findElement(By.xpath("//p[@id=\"signin_info\"]/a[2]")).click();
	}
	
}
