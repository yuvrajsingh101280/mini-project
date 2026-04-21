package utilities;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class WaitUtils {

   WebDriver driver;
   WebDriverWait wait;
//get timeout form properties
    String timeoutString = ConfigReader.get("timeout");
    long timeoutSeconds = (timeoutString!=null)?Long.parseLong(timeoutString):10;

   public WaitUtils(WebDriver driver)
   {
       this.driver = driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
   }


//   wait for element to visible

    public void waitForVisibility(WebElement element,long seconds){
        WebDriverWait customWait = new WebDriverWait(driver,Duration.ofSeconds(seconds));
        customWait.until(ExpectedConditions.visibilityOf(element));

    }


//    wait for element to be clickable
    public void waitForClickable(WebElement element)
    {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }


//    wait for the title


    public void waitForTitle(String title)
    {
        wait.until(ExpectedConditions.titleContains(title));
    }
//wait for the text

    public void waitForText(WebElement element,String text)
    {
        wait.until(ExpectedConditions.textToBePresentInElement(element,text));
    }
//Navigation validation
    public void waitForUrl(String url)
    {
        wait.until(ExpectedConditions.urlContains(url));
    }


}
