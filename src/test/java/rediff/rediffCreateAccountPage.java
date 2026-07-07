package rediff;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class rediffCreateAccountPage {
	
	private WebDriver driver;
	String parent, child;
	private Set<String> handles;
	
	public rediffCreateAccountPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void validatePageTitle() {
		String expected = "Create a Rediffmail account";
		String actual = driver.findElement(By.tagName("h2")).getText();
		String expectedURL = "https://register.rediff.com/register/register.php?FormName=user_details";
		String actualURL = driver.getCurrentUrl();
		if(expected.equals(actual)) {
			System.out.println("Create account page is opened");
		}
		else {
			System.out.println("Create account page is not opened");
		}
		
		try {
			assertEquals(actual, expected, "Title of the page is not matched");
		}
		catch(AssertionError e) {
			System.out.println(e.getMessage());
			throw e;
		}
		
		try {
			assertEquals(actualURL, expectedURL, "URL of the page is not matched");
		}
		catch(AssertionError e) {
			System.out.println(e.getMessage());
			throw e;
		}
		
	}
	
	public void countLinks() {
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links in the page - " + links.size());
		System.out.println("The links of the page:");
		int i = 1;
		for(WebElement wb : links) {
			
			if(!wb.getAttribute("title").isEmpty()) {
				System.out.println(i++ + "." + wb.getAttribute("title") + " - " + wb.getAttribute("href"));
				continue;
			}
			System.out.println(i++ + "." + wb.getText() + " - " + wb.getAttribute("href"));
		}
		try {
			assertEquals(links.size(), 5, "Number of links varies");
		} 
		catch (AssertionError e) {
			System.out.println(e.getMessage());
			throw e;
		}
	}
	
	public void openTerms() {
		parent = driver.getWindowHandle();
		WebElement tc = driver.findElement(By.partialLinkText("terms"));
		Actions action = new Actions(driver);
		action.moveToElement(tc).click().perform();
	}
	
	public void validateTCOpened() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(d -> d.getWindowHandles().size() > 1);
		handles = driver.getWindowHandles();
		if(handles.size() > 1) {
			System.out.println("Child window is opened");
		}
		else {
			System.out.println("Child window is not opened");
		}
	}
	
	public void switchToChild() {
		for(String str : handles) {
			if(!str.equals(parent)) {
				child = str;
				driver.switchTo().window(child);
			}
		}
		driver.manage().window().maximize();
	}
	
}
