package utils;
 
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

public class WebDriverHelper {

    private WebDriver driver;
    private ExtentTest test;
    private String currentWindow = "";

    public WebDriverHelper(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
    }
    
    public String getAttribute(By locator , String value) {
    	String s = driver.findElement(locator).getAttribute(value);
    	return s;
    }
    
    public void waitExpilicitlyforClickable(By locator) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            LoggerHandler.error("Wait for clickable failed: " + e.getMessage());
        }
    }
    public void waitExpilicitlyforVisible(By locator) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        } catch (Exception e) {
            LoggerHandler.error("Wait for visible failed: " + e.getMessage());
        }
    }
    public void hover(By locator) {
        try {
            new Actions(driver).moveToElement(driver.findElement(locator)).perform();
        } catch (Exception e) {
            LoggerHandler.error("Hover failed: " + e.getMessage());
        }
    }
    public void click(By locator) {
        try {
            driver.findElement(locator).click();
        } catch (Exception e) {
            LoggerHandler.error("Click failed: " + e.getMessage());
        }
    }
    public void scroll(By locator) {
        try {
            new Actions(driver).scrollToElement(driver.findElement(locator)).perform();
        } catch (Exception e) {
            LoggerHandler.error("Scroll failed: " + e.getMessage());
        }
    }
    public void jsScroll(By locator) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true)",
                    driver.findElement(locator));
        } catch (Exception e) {
            LoggerHandler.error("JS Scroll failed: " + e.getMessage());
        }
    }

    public void jsClick(By locator) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(locator));
        } catch (Exception e) {
            LoggerHandler.error("JS Click failed: " + e.getMessage());
        }
    }

    public void refresh() {
        try {
            driver.navigate().refresh();
        } catch (Exception e) {
            LoggerHandler.error("Refresh failed: " + e.getMessage());
        }
    }
    public void navigateBack() {
        try {
            driver.navigate().back();
        } catch (Exception e) {
            LoggerHandler.error("Navigate back failed: " + e.getMessage());
        }
    }
 
    public void inputText(By locator, String value) {
        try {
            driver.findElement(locator).sendKeys(value);
        } catch (Exception e) {
            LoggerHandler.error("Input text failed: " + e.getMessage());
        }
    }
    public void enterAction(By locator) {
        try {
            driver.findElement(locator).sendKeys(Keys.ENTER);
        } catch (Exception e) {
            LoggerHandler.error("Enter action failed: " + e.getMessage());
        }
    }
    public String getText(By locator) {
        try {
            return driver.findElement(locator).getText();
        } catch (Exception e) {
            LoggerHandler.error("Get text failed: " + e.getMessage());
            return "";
        }
    }
    public void switchWindowByClicking(By locator) {
        try {
            currentWindow = driver.getWindowHandle();
            driver.findElement(locator).click();
            Set<String> windows = driver.getWindowHandles();
            for (String eachWindow : windows) {
                if (!eachWindow.equals(currentWindow)) {
                    driver.switchTo().window(eachWindow);
                }
            }
        } catch (Exception e) {
            LoggerHandler.error("Switch window failed: " + e.getMessage());
        }
    }
    public void switchBackToMainWindow() {
        try {
            driver.switchTo().window(currentWindow);
        } catch (Exception e) {
            LoggerHandler.error("Switch back to main window failed: " + e.getMessage());
        }
    }
    public void closeWindow() {
        try {
            driver.close();
        } catch (Exception e) {
            LoggerHandler.error("Close window failed: " + e.getMessage());
        }
    }
    public void selectOptionByValue(By locator, String value) {
        try {
            new Select(driver.findElement(locator)).selectByValue(value);
        } catch (Exception e) {
            LoggerHandler.error("Select by value failed: " + e.getMessage());
        }
    }
    public void selectOptionByVisibleText(By locator, String text) {
        try {
            new Select(driver.findElement(locator)).selectByVisibleText(text);
        } catch (Exception e) {
            LoggerHandler.error("Select by visible text failed: " + e.getMessage());
        }
    }
    public void selectOptionByIndex(By locator, int index) {
        try {
            new Select(driver.findElement(locator)).selectByIndex(index);
        } catch (Exception e) {
            LoggerHandler.error("Select by index failed: " + e.getMessage());
        }
    }
    public boolean verifyTextWithContains(boolean actual, boolean expected) {
        try {
            Assert.assertEquals(actual, expected);
            return true;
        } catch (AssertionError e) {
            LoggerHandler.error("Text verification failed: " + e.getMessage());
            return false;
        }
    }
    public boolean verifyLogo(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            LoggerHandler.error("Logo verification failed: " + e.getMessage());
            return false;
        }
    }
    public List<WebElement> getElementsByXPath(By locator) {
        try {
            return driver.findElements(locator);
        } catch (Exception e) {
            LoggerHandler.error("Get elements by XPath failed: " + e.getMessage());
            return List.of();
        }
    }
    public void jsParameterEdit() {
        try {
            ((JavascriptExecutor) driver)
                    .executeScript("window.history.replaceState({}, document.title, window.location.pathname);");
        } catch (Exception e) {
            LoggerHandler.error("JS parameter edit failed: " + e.getMessage());
        }
    }
    public boolean verifyText(String actual, String expected) {
        try {
            Assert.assertEquals(actual, expected);
            LoggerHandler.info("Verified Text: " + expected);
            test.pass("Verified: " + expected);
            return true;
        } catch (AssertionError e) {
            LoggerHandler.error("Expected Text" + expected + " but found " + actual);
            test.fail("Expected the Text" + expected + " instead found " + actual);
            Reporter.attachScreenshotToReport("Verification error", test,
                    "Expected string" + expected + " but then found " + actual);
            return false;
        }
    }
    public String getURL() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            LoggerHandler.error("Get URL failed: " + e.getMessage());
            return "";
        }
    }
    public String getTitle() {
        try {
            return driver.getTitle();
        } catch (Exception e) {
            LoggerHandler.error("Get title failed: " + e.getMessage());
            return "";
        }
    }

    public void scrollToFooter() {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,document.body.scrollHeight);");
        } catch (Exception e) {
            LoggerHandler.error("Scroll to footer failed: " + e.getMessage());
        }
    }

    public void compare(By locator, String expected) {
        try {
            WebElement element = driver.findElement(locator);
            String actual = element.getText();
            Assert.assertEquals(actual, expected);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].style.border='3px solid red'; arguments[0].style.backgroundColor='yellow';", element);
        } catch (Exception e) {
            LoggerHandler.error("Compare failed: " + e.getMessage());
        }
    }

    public boolean verifyTitle(String expected) {
        try {
            return driver.getTitle().equals(expected);
        } catch (Exception e) {
            LoggerHandler.error("Title verification failed: " + e.getMessage());
            return false;
        }
    }
 
    public void switchToChildWindow() {
        try {
            currentWindow = driver.getWindowHandle();
            Set<String> windows = driver.getWindowHandles();
            for (String eachWindow : windows) {
                if (!eachWindow.equals(currentWindow)) {
                    driver.switchTo().window(eachWindow);
                }
            }
        } catch (Exception e) {
            LoggerHandler.error("Switch to child window failed: " + e.getMessage());
        }
    }

    public boolean verify(WebElement element, String exp) {
        try {
            return element.getText().equals(exp);
        } catch (Exception e) {
            LoggerHandler.error("Element verification failed: " + e.getMessage());
            return false;
        }
    }

    public boolean verify(By locator, String exp) {
        try {
            return getText(locator).equals(exp);
        } catch (Exception e) {
            LoggerHandler.error("Locator verification failed: " + e.getMessage());
            return false;
        }
    }

    public boolean verifyPageURL(String expected) {
        try {
            return getURL().contains(expected);
        } catch (Exception e) {
            LoggerHandler.error("Page URL verification failed: " + e.getMessage());
            return false;
        }
    }

    public List<WebElement> getElementsByLocator(By locator) {
        try {
            return driver.findElements(locator);
        } catch (Exception e) {
            LoggerHandler.error("Get elements by locator failed: " + e.getMessage());
            return List.of();
        }
    }

    public void waitForPageLoad() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(50))
                    .until(webDriver -> ((JavascriptExecutor) webDriver)
                            .executeScript("return document.readyState").equals("complete"));
        } catch (Exception e) {
            LoggerHandler.error("Wait for page load failed: " + e.getMessage());
        }
    }

    public void closeCurrentWindow() {
        try {
            driver.close();
        } catch (Exception e) {
            LoggerHandler.error("Close current window failed: " + e.getMessage());
        }
    }

    public void hoverOverElement(By locator) {
        try {
            new Actions(driver).moveToElement(driver.findElement(locator)).build().perform();
        } catch (Exception e) {
            LoggerHandler.error("Hover over element failed: " + e.getMessage());
        }
    }

    public void actionsCLick(By locator) {
        try {
            new Actions(driver).moveToElement(driver.findElement(locator)).click().perform();
        } catch (Exception e) {
            LoggerHandler.error("Actions click failed: " + e.getMessage());
        }
    }

    public void javascriptScroll(By locator) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                    driver.findElement(locator));
        } catch (Exception e) {
            LoggerHandler.error("JavaScript scroll failed: " + e.getMessage());
        }
    }

    public void switchWindow() {
        try {
            String mainwindow = driver.getWindowHandle();
            Set<String> allwindows = driver.getWindowHandles();
            for (String newwindow : allwindows) {
                if (!newwindow.equals(mainwindow)) {
                    driver.switchTo().window(newwindow);
                }
            }
        } catch (Exception e) {
            LoggerHandler.error("Switch window failed: " + e.getMessage());
        }
    }

    public void verifyLabel(String actual, String expected) {
        try {
            if (actual.contains(expected)) {
                Assert.assertEquals(actual, expected);
            }
        } catch (Exception e) {
            LoggerHandler.error("Label verification failed: " + e.getMessage());
        }
    }

    public boolean pageContentVerify(String input) {
        try {
            return driver.getPageSource().contains(input);
        } catch (Exception e) {
            LoggerHandler.error("Page content verification failed: " + e.getMessage());
            return false;
        }
    }

    public boolean verifyCompletePageURL(String expected) {
        try {
            return driver.getCurrentUrl().equals(expected);
        } catch (Exception e) {
            LoggerHandler.error("Complete page URL verification failed: " + e.getMessage());
            return false;
        }
    }
    
    public void wait(int time) {
    	int converted = time * 1000;
    	try {
			Thread.sleep(converted);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
    }
    
    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            LoggerHandler.error("Element not present: " + e.getMessage());
            return false;
        }
    }
}