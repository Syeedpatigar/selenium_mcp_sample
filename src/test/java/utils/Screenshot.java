package utils;
 
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
 
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
 
import org.openqa.selenium.io.FileHandler;
 
public class Screenshot extends Base{
 
    public static void captureScreenshot(String filename){
        try{
        TakesScreenshot ts = (TakesScreenshot)driver;
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String destination = filename + timeStamp + ".png";
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        File filepath = new File(System.getProperty("user.dir") + "/screenshots");
 
        if(!filepath.exists()){
            filepath.mkdirs();
        }
        File destFile = new File(filepath,destination);
 
        FileHandler.copy(srcFile, destFile);
    }catch(IOException e){
        e.printStackTrace();
    }
 
    }
 
}