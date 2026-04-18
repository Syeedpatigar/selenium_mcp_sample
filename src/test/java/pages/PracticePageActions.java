package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import uistore.PraticePageLocators;
import utils.Screenshot;
import utils.WebDriverHelper;

public class PracticePageActions {

	private final WebDriverHelper helper;
	private final ExtentTest test;

	public PracticePageActions(WebDriver driver, ExtentTest test) {
		this.helper = new WebDriverHelper(driver, test);
		this.test = test;
	}

	public void clickOnTestLoginPage() {
		helper.waitExpilicitlyforVisible(PraticePageLocators.testLoginPage);
		helper.waitExpilicitlyforClickable(PraticePageLocators.testLoginPage);
		helper.click(PraticePageLocators.testLoginPage);
	}

	public void clickSubmit() {
		helper.waitExpilicitlyforVisible(PraticePageLocators.submitButton);
		helper.waitExpilicitlyforClickable(PraticePageLocators.submitButton);
		helper.click(PraticePageLocators.submitButton);
	}

	public String[] getCredentials() {
		helper.waitExpilicitlyforVisible(PraticePageLocators.credentialsText);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		Screenshot.captureScreenshot("credentials-screen-");
		String text = helper.getText(PraticePageLocators.credentialsText);
		// Text like: "Use next credentials to execute Login:Username: studentPassword: Password123"
		String username = "";
		String password = "";
		if (text.contains("Username:") && text.contains("Password:")) {
			username = text.split("Username:")[1].split("Password:")[0].trim();
			password = text.split("Password:")[1].trim();
		}
		return new String[]{username, password};
	}

	public void enterUsername(String username) {
		helper.waitExpilicitlyforVisible(PraticePageLocators.usernameInput);
		helper.inputText(PraticePageLocators.usernameInput, username);
	}

	public void enterPassword(String password) {
		helper.waitExpilicitlyforVisible(PraticePageLocators.passwordInput);
		helper.inputText(PraticePageLocators.passwordInput, password);
	}

	public boolean isSuccessMessageDisplayed() {
		if (helper.getURL().contains("logged-in-successfully")) {
			helper.waitExpilicitlyforVisible(PraticePageLocators.successMessage);
			return helper.isElementPresent(PraticePageLocators.successMessage);
		}
		return false;
	}

	public boolean isErrorMessageDisplayed() {
		helper.waitExpilicitlyforVisible(PraticePageLocators.errorMessage);
		return helper.isElementPresent(PraticePageLocators.errorMessage);
	}

	public String getPageTitle() {
		helper.waitExpilicitlyforVisible(PraticePageLocators.pageTitle);
		return helper.getText(PraticePageLocators.pageTitle);
	}

	public boolean isUsernameLabelVisible() {
		return helper.isElementPresent(PraticePageLocators.usernameLabel);
	}

	public boolean isPasswordLabelVisible() {
		return helper.isElementPresent(PraticePageLocators.passwordLabel);
	}

	public boolean isSubmitButtonVisible() {
		return helper.isElementPresent(PraticePageLocators.submitButton);
	}

	public String getErrorMessageText() {
		helper.waitExpilicitlyforVisible(PraticePageLocators.errorMessage);
		return helper.getText(PraticePageLocators.errorMessage);
	}
}
