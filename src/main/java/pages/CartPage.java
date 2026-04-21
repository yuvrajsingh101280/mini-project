package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtils;

public class CartPage {
          private  WebDriver driver;
            WaitUtils wait;
//    constructor to initialize the driver

        public CartPage(WebDriver driver)
        {
            this.driver = driver;
            wait = new WaitUtils(driver);
            PageFactory.initElements(driver,this);
        }

//        remove backpack
        @FindBy(id = "remove-sauce-labs-backpack")
        WebElement removeBackPack;
//        finding checkout button
        @FindBy(id = "checkout")
        WebElement checkoutButton;


//        actions

    public void removeBackPack(){
        wait.waitForClickable(removeBackPack);
        removeBackPack.click();
        System.out.println("BackPack Removed successfully");

    }

    public void clickCheckout(){

        wait.waitForClickable(checkoutButton);
        checkoutButton.click();
        System.out.println("Proceeding to checkout page");
    }



}
