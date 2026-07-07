package rediff;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

public class rediffTermsConditions {

	WebDriver driver;
	
	public rediffTermsConditions(WebDriver driver) {
		this.driver = driver;
	}
	
	public void validateChildTitle() {
		String childTitle = driver.getTitle();
		if(childTitle.equals("Terms and Conditions")) {
			System.out.println("Child window title validation - true");
		}
		else {
			System.out.println("Child window title validation - false");
		}
		System.out.println("Child window title - " + childTitle);
		assertEquals(childTitle, "Terms and Conditions");
	}
	
	public void closeChild() {
		driver.close();
		System.out.println("Child window closed");
	}
}
