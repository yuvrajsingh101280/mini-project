package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {


    private static ExtentReports extent;

    public static  ExtentReports getInstance(){


        if(extent==null){
            String timestamp = new SimpleDateFormat("yyyy.MM.dd_HH-mm-ss").format(new Date());
            String basePath = ConfigReader.get("reportPath");

            String path=System.getProperty("user.dir")+basePath+"_"+timestamp+".html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Automation Test Results");
            reporter.config().setDocumentTitle("Extent Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Tester",ConfigReader.get("tester"));
            extent.setSystemInfo("Environment",ConfigReader.get("environment"));
            extent.setSystemInfo("Browser",ConfigReader.get("browser"));

        }
        return extent;

    }
}
