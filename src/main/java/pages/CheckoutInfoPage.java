package pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;
import utilities.WaitUtils;

public class CheckoutInfoPage {

   private WebDriver driver;
    WaitUtils wait;
    public CheckoutInfoPage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WaitUtils(driver);
        PageFactory.initElements(driver,this);
    }


//    First name
        @FindBy(id = "first-name")
        WebElement firstName;
        @FindBy(id = "last-name")
        WebElement lastName;

        @FindBy(id = "postal-code")
        WebElement postalCode;

        @FindBy(id ="continue")
        WebElement continueButton;

        @FindBy(id = "error-message-container")
        WebElement errorMsg;
        public void enterFirstName(String fname)
        {
            wait.waitForVisibility(firstName,10);
            firstName.sendKeys(fname);
            System.out.println("[INFO] First Name entered");

        }

        public void enterLastName(String lname)
        {
            wait.waitForVisibility(lastName,10);
            lastName.sendKeys(lname);
            System.out.println("[INFO] Last Name entered");
        }

        public void enterPostalCode(String code)
        {
            wait.waitForVisibility(postalCode,10);
            postalCode.sendKeys(code);
            System.out.println("[INFO] Postal Code entered");
        }

        public void clickContinue(){
            wait.waitForClickable(continueButton);
            continueButton.click();
        }









}
