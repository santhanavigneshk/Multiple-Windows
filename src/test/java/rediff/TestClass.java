package rediff;

import org.testng.annotations.Test;

public class TestClass extends BaseTest{
	
	@Test(priority=0)
	public void homePage() {
		rediffHomePage rph = new rediffHomePage(driver);
		rph.pageTitle();
		rph.clickBtn();
	}
	
	@Test(priority=1, dependsOnMethods = {"homePage"})
	public void createAccountPage() {
		rediffCreateAccountPage rcap = new rediffCreateAccountPage(driver);
		rcap.validatePageTitle();
		rcap.countLinks();
		rcap.openTerms();
		rcap.validateTCOpened();
		rcap.switchToChild();
	}
	
	
	@Test(priority=2, dependsOnMethods = {"createAccountPage"})
	public void termsConditions() {
		rediffTermsConditions rtc = new rediffTermsConditions(driver);
		rtc.validateChildTitle();
		rtc.closeChild();
	}
	
	
}
