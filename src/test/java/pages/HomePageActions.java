package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import uistore.HomePageLocators;
import utils.WebDriverHelper;

public class HomePageActions {

	private final WebDriverHelper helper;
	private final ExtentTest test;

	public HomePageActions(WebDriver driver, ExtentTest test) {
		this.helper = new WebDriverHelper(driver, test);
		this.test = test;
	}

	public void clickOnPractice() {
		helper.waitExpilicitlyforVisible(HomePageLocators.practice);
		helper.waitExpilicitlyforClickable(HomePageLocators.practice);
		helper.click(HomePageLocators.practice);
	}
}
