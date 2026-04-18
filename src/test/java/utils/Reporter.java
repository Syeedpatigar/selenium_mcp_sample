package utils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Properties;
import java.util.TimeZone;

import com.google.common.io.Files;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Reporter extends Base{

    private Reporter(){}

    static TakesScreenshot ts;
    private static Properties prop;
    private static ExtentReports extentReport;

    private static final String REPORTS_DIR = "/reports/";
    private static final String SCREENSHOT_DIR = "/reports/errorScreenshots/";
    private static final String CONFIG_PATH = "/config/browser.properties";
    private static final String TIMESTAMP_FORMAT = "yyyy.MM.dd.HH.mm.ss";
    private static final String PATH = "user.dir";
    public static ExtentReports generateExtentReport() {
        return generateExtentReport(null);
    }

    public static ExtentReports generateExtentReport(String reportName) {
        if (extentReport == null) {
            extentReport = createExtentReport(reportName);
        }
        return extentReport;
    }

    private static ExtentReports createExtentReport(String reportName) {
        ExtentReports extentReport = new ExtentReports();
        try (FileInputStream file = new FileInputStream(System.getProperty(PATH) + CONFIG_PATH)) {
            prop = new Properties();
            prop.load(file);
        } catch (IOException e) {
            LoggerHandler.error("Failed to load browser properties: " + e.getMessage());
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat(TIMESTAMP_FORMAT);
        dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        String timestamp = dateFormat.format(new Date());

        if (reportName == null || reportName.isEmpty()) {
            reportName = "Test Report";
        }

        String reportFilePath = System.getProperty(PATH) + REPORTS_DIR + reportName + "_" + timestamp + ".html";
        File extentReportFile = new File(reportFilePath);

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportFile);
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setReportName("test Report");
        sparkReporter.config().setDocumentTitle("test Automation Report");
        sparkReporter.config().setTimeStampFormat(TIMESTAMP_FORMAT);

        extentReport.attachReporter(sparkReporter);

        if (prop != null) {
            extentReport.setSystemInfo("Application URL", prop.getProperty("url"));
            extentReport.setSystemInfo("Browser Name", prop.getProperty("browserName"));
            extentReport.setSystemInfo("Email", prop.getProperty("validEmail"));
            extentReport.setSystemInfo("Password", prop.getProperty("validPassword"));
        }
        extentReport.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReport.setSystemInfo("Username", System.getProperty("user.name"));
        extentReport.setSystemInfo("Java Version", System.getProperty("java.version"));

        return extentReport;
    }

    public static String captureScreenshotAsBase64(WebDriver driver, String screenshotName) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(TIMESTAMP_FORMAT);
        dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        String timestamp = dateFormat.format(new Date());

        TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
        byte[] screenshotBytes = screenshotDriver.getScreenshotAs(OutputType.BYTES);

        String base64Screenshot = "";
        base64Screenshot = Base64.getEncoder().encodeToString(screenshotBytes);
        saveScreenshotToFile(screenshotBytes, screenshotName + "_" + timestamp + ".png");
        return base64Screenshot;
    }

    private static String saveScreenshotToFile(byte[] screenshotBytes, String fileName) {
        String screenshotsDirPath = System.getProperty(PATH) + SCREENSHOT_DIR;
        File screenshotsDir = new File(screenshotsDirPath);

        if (!screenshotsDir.exists() && !screenshotsDir.mkdirs()) {
            LoggerHandler.warn("Failed to create screenshot directory.");
        }

        String destinationScreenshotPath = screenshotsDirPath + fileName;
        try (FileOutputStream outputStream = new FileOutputStream(destinationScreenshotPath)) {
            outputStream.write(screenshotBytes);
        } catch (IOException e) {
            LoggerHandler.error("Error saving screenshot to file: " + e.getMessage());
        }

        return destinationScreenshotPath;
    }

    @SuppressWarnings("null")
    public static String captureScreenShot(String filename) {
        String timestamp = new SimpleDateFormat(TIMESTAMP_FORMAT).format(new Date());
        String name = filename + timestamp + ".png";
        String destPath = "./" + name;

        ts = (TakesScreenshot) driver;
        File file = ts.getScreenshotAs(OutputType.FILE);

        File screenshotsDir = new File(System.getProperty(PATH) + REPORTS_DIR);
        if (!screenshotsDir.exists() && !screenshotsDir.mkdirs()) {
            LoggerHandler.warn("Failed to create reports directory.");
        }
        File target = new File(screenshotsDir, name);
        try {
            Files.copy(file, target);
        } catch (IOException e) {
            LoggerHandler.error("Error copying screenshot file: " + e.getMessage());
        }

        return destPath;
    }

    public static void attachScreenshotToReport(String filename, ExtentTest test, String description) {
        try {
            test.log(Status.INFO, description,
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(filename)).build());
        } catch (Exception e) {
            LoggerHandler.error("Error attaching screenshot to report: " + e.getMessage());
        }
    }
    
    public static String getLastReportFilePath() {
        File reportsDir = new File(System.getProperty("user.dir") + "/reports");
        File[] files = reportsDir.listFiles((dir, name) -> name.endsWith(".html"));

        if (files == null || files.length == 0) {
            System.out.println("No report files found.");
            return null;
        }

        File latestFile = files[0];
        for (File file : files) {
            if (file.lastModified() > latestFile.lastModified()) {
                latestFile = file;
            }
        }

        return latestFile.getAbsolutePath();
    }
 

}