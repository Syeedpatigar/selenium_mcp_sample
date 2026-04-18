package utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class Base {
    public static WebDriver driver;
    public static Properties properties = new Properties();

    public static void loadPath() {
        try {
            FileInputStream fin = new FileInputStream(System.getProperty("user.dir") + "/config/browser.properties");
            properties.load(fin);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void openBrowser() {
        try {
            loadPath();
            String web_url = properties.getProperty("web_url");
            
            driver = new ChromeDriver();

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
           
            driver.get(web_url);


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

}
