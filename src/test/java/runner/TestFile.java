package runner;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.HomePageActions;
import pages.PracticePageActions;
import utils.Base;
import utils.Reporter;

public class TestFile extends Base {
	private ExtentReports reports;
	private ExtentTest test;
	private HomePageActions homePageActions;
	private PracticePageActions practicePageActions;

	@BeforeClass
	public void setupReport() {
		reports = Reporter.generateExtentReport("Practice Test Login Report");
	}

	@BeforeMethod
	public void setup(Method method) {
		openBrowser();
		test = reports.createTest(method.getName());
		homePageActions = new HomePageActions(driver, test);
		practicePageActions = new PracticePageActions(driver, test);
	}

	@Test(description = "Test Case 1: Positive Login with correct credentials (student/Password123)")
	public void testPositiveLogin() {
		test.info("Executing Positive Login Test");
		practicePageActions.enterUsername("student");
		practicePageActions.enterPassword("Password123");
		practicePageActions.clickSubmit();
		test.info("Waiting for success message");
		Assert.assertTrue(practicePageActions.isSuccessMessageDisplayed(), "Success message should be displayed");
		test.pass("Positive Login Test Passed - User logged in successfully");
	}

	@Test(description = "Test Case 2: Negative Login with incorrect username (incorrectUser/Password123)")
	public void testNegativeUsername() {
		test.info("Executing Negative Username Test");
		practicePageActions.enterUsername("incorrectUser");
		practicePageActions.enterPassword("Password123");
		practicePageActions.clickSubmit();
		test.info("Waiting for error message");
		Assert.assertTrue(practicePageActions.isErrorMessageDisplayed(), "Error message should be displayed");
		test.pass("Negative Username Test Passed - Error message displayed for incorrect username");
	}

	@Test(description = "Test Case 3: Negative Login with incorrect password (student/incorrectPassword)")
	public void testNegativePassword() {
		test.info("Executing Negative Password Test");
		practicePageActions.enterUsername("student");
		practicePageActions.enterPassword("incorrectPassword");
		practicePageActions.clickSubmit();
		test.info("Waiting for error message");
		Assert.assertTrue(practicePageActions.isErrorMessageDisplayed(), "Error message should be displayed");
		test.pass("Negative Password Test Passed - Error message displayed for incorrect password");
	}

	@Test(description = "Test Case 4: UI Verification - verify page title and form fields")
	public void testUIVerification() {
		test.info("Executing UI Verification Test");
		test.info("Verifying page title");
		String pageTitle = practicePageActions.getPageTitle();
		Assert.assertNotNull(pageTitle, "Page title should not be null");
		test.info("Page Title: " + pageTitle);
		
		test.info("Verifying username field is visible");
		Assert.assertTrue(practicePageActions.isUsernameLabelVisible(), "Username label should be visible");
		
		test.info("Verifying password field is visible");
		Assert.assertTrue(practicePageActions.isPasswordLabelVisible(), "Password label should be visible");
		
		test.info("Verifying submit button is visible");
		Assert.assertTrue(practicePageActions.isSubmitButtonVisible(), "Submit button should be visible");
		
		test.pass("UI Verification Test Passed - All form elements are visible");
	}

	@AfterMethod
	public void tear() {
		closeBrowser();
	}

	@AfterClass
	public void teardown() {
		reports.flush();
	}
}
