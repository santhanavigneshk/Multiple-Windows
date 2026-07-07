package rediff;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest {
	
	WebDriver driver;
	DriverSetup ds;
	
	@BeforeClass
	@Parameters("browser")
	public void setUp(String browser) {
		ds = new DriverSetup();
		driver = ds.getDriver(browser);
		System.out.println("Running test on " + browser);
	}
	
	@AfterClass
	public void closeBrowser() {
		ds.tearDown();
	}
}