package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {



    /*
    * --Centralized screenshot handling
    * --Timestamp naming (avoid overwrite)
    * --used for both success and failure
    *
    * */

    public static String captureScreenshot(WebDriver driver, String testName)
    {

        try{
//            Generate timestamp
            String timestamp = new SimpleDateFormat("yyyy.MM.dd_HH-mm-ss").format(new Date());


//            File Path
            String filePath = System.getProperty("user.dir")+"/test-output/screenshots/"+testName+"_"+timestamp+".png";
            TakesScreenshot ts = (TakesScreenshot)driver;
            File sourceFile =ts.getScreenshotAs(OutputType.FILE);
            File targeFile = new File(filePath);
            FileUtils.copyFile(sourceFile,targeFile);


            System.out.println("[INFO] Screenshot saved: "+filePath);
            return  filePath;

        }catch (Exception e)
        {
            System.out.println("[Error]  Screenshot failed: "+e.getMessage());
            return null;
        }


    }

}
