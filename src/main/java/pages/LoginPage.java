package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.WaitUtils;

public class LoginPage {


   private WebDriver driver;
    WaitUtils wait;
//Constructor
    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WaitUtils(driver);
        PageFactory.initElements(driver,this);//initializes all FindBy elements
    }
//locators using PageFactory
    @FindBy(id="user-name")
    WebElement username;

    @FindBy(id="password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginButton;


    @FindBy(xpath = "//h3[@data-test='error']")
    WebElement errorMessage;
//actions


//method to enter user name
    public void enterUserName(String user)
    {
        wait.waitForVisibility(username,10);
        username.sendKeys(user);
    }

//    method to enter password
    public void enterPassword(String pass)
    {

        wait.waitForVisibility(password,10);

        password.sendKeys(pass);
    }


//    method to click login button


    public void clickLogin(){

        wait.waitForClickable(loginButton);
        loginButton.click();

    }

    public void login(String name, String password)
    {
        enterUserName(name);
        enterPassword(password);
        clickLogin();
    }
    public boolean checkFailedLogin()
    {
        try{
            wait.waitForVisibility(errorMessage,1);
            return  errorMessage.isDisplayed();
        }catch (Exception e)
        {
            return false;
        }

    }
    public void waitForLoginSuccess(){
        wait.waitForUrl("inventory");
    }

}
