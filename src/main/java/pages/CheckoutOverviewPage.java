package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;
import utilities.WaitUtils;

public class CheckoutOverviewPage {

   private WebDriver driver;
    WaitUtils wait;
    public CheckoutOverviewPage(WebDriver driver)
    {
       this.driver = driver;
       wait  = new WaitUtils(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy(id = "finish")
    WebElement finishButton;

    public void clickFinish(){
        wait.waitForClickable(finishButton);
        finishButton.click();
        System.out.println("[INFO] Clicked finish button");


    }

}
