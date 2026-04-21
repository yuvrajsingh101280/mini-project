package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtils;

public class CheckoutCompletePage {

   private WebDriver driver;
    WaitUtils wait;

    public CheckoutCompletePage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WaitUtils(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[@id='checkout_complete_container']/h2")
    WebElement message;

    @FindBy(id = "back-to-products")
    WebElement backButton;
 public void verifyOrder(){
     String expectedMessage = "Thank you for your order!";
    wait.waitForText(message,expectedMessage);


     String mess = message.getText();
     if(mess.equals("Thank you for your order!"))
     {
         System.out.println("[INFO] Order placed successfully");
     }else{
         System.out.println("[FAIL] Order not completed");
     }
 }

 public String getConfirmationText(){
     return message.getText();
 }
 public void clickBackToHomeButton(){

    wait.waitForClickable(backButton);
    backButton.click();
     System.out.println("[INFO]Back to home");

 }

}
