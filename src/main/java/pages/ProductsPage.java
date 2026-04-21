package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.WaitUtils;

public class ProductsPage {

    WebDriver driver;
    WaitUtils wait;
    public ProductsPage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WaitUtils(driver);
        PageFactory.initElements(driver,this);
    }


//  sorting dropdown using xpath
    @FindBy(xpath = "//select[@class='product_sort_container']")
    WebElement sortDropdown;

//add backpack
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement addBackPack;

//    add Bike Light
    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    WebElement addBikeLight;



//cart icon
    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    WebElement cartIcon;

    @FindBy(id ="react-burger-menu-btn")
    WebElement hamBurger;

    @FindBy(id = "logout_sidebar_link")
    WebElement logoutbtn;
//    actions
//    function to sort the product low to high

    public  void sortProductLowToHigh(){
        wait.waitForVisibility(sortDropdown,10);
        Select select = new Select(sortDropdown);
        select.selectByVisibleText("Price (low to high)");
        System.out.println("Product sorted low to high price");

    }
//function to add the addBackpack
    public void addBackPack(){
        wait.waitForClickable(addBackPack);
        addBackPack.click();
        System.out.println("Backpack added");

    }
//Function to add the bike light
    public void addBikeLight(){
        wait.waitForClickable(addBikeLight);
        addBikeLight.click();
        System.out.println("Bike Light added");
    }
//function to open cart
    public void openCart(){
        wait.waitForClickable(cartIcon);
        cartIcon.click();
        System.out.println("Cart opened");
    }

    public void logout(){
        wait.waitForClickable(hamBurger);
        hamBurger.click();
        wait.waitForVisibility(logoutbtn,10);
        logoutbtn.click();

        System.out.println("[INFO]Logout Successfull");


    }
}
