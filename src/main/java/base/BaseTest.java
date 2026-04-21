package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utilities.ConfigReader;

import java.util.HashMap;
import java.util.Map;

/*
* BaseTest class handles:
* --Browser initialization
* --Cross-browser support
* --Application launch
*
* Design Decisions:
* --Browser is controlled via TestNG parameters
* --Supports chrome and edge
* --Centralized driver management
* */

public class BaseTest {

    protected static WebDriver driver;

@Parameters({"browser"})
@BeforeMethod
    public  void launchBrowser(@Optional("chrome") String browser){


    /*
    * Here we are blocking  the chrome security warning popup and chrome save password popup
    *
    *
    * */
            ChromeOptions options = new ChromeOptions();
            Map<String, Object>prefs = new HashMap<>();
//            block the security warning popup
            prefs.put("profile.password_manager_leak_detection",false);
//            block the save password popup
            prefs.put("credentials_enable_service",false);
            options.setExperimentalOption("prefs",prefs);


//            getting the url from configReader file
            String url = ConfigReader.get("base.url");

//fixed
            if(browser==null||url==null)
            {
                throw new RuntimeException("Browser or URL not found in config.properties");
            }

//            browser selection
            switch (browser.toLowerCase())
            {
                case "chrome":
                 WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(options);
                System.out.println("[INFO]Chrome browser launched");
                break;
                case "edge":
                 WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                System.out.println("[INFO] Edge browser launched");
                break;

            }

            driver.manage().window().maximize();
            driver.manage().deleteAllCookies();


            driver.get(url);
            System.out.println("[INFO] Browser launched and navigate to URL");



    }
@AfterMethod
    public  void closeBrowser()
    {


        if(driver!=null)
        {
            driver.quit();
            System.out.println("[INFO] Browser closed");
        }



    }



}
