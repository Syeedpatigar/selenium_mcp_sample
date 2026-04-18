package uistore;

import org.openqa.selenium.By;

public class PraticePageLocators {
    public static By testLoginPage = By.xpath("//a[text()='Test Login Page']");
    public static By submitButton = By.id("submit");
    public static By usernameInput = By.id("username");
    public static By passwordInput = By.id("password");
    public static By credentialsText = By.xpath("//*[contains(text(), 'Use next credentials')]");
    public static By successMessage = By.xpath("//p[contains(normalize-space(.), 'Congratulations student. You successfully logged in!')]");
    public static By errorMessage = By.id("error");
    public static By pageTitle = By.xpath("//section[@id='login']//h2");
    public static By usernameLabel = By.xpath("//label[@for='username']");
    public static By passwordLabel = By.xpath("//label[@for='password']");
    public static By submitButtonLabel = By.xpath("//button[@id='submit']");
}
