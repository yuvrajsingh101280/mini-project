package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.*;
import utilities.*;

import java.util.Map;



/*
* LoginTest -- E2E Flow using TestNg + Excel (POI)
* Why this approach:
* --uses TestNG for execution
* --Uses Excel for data-driven testing
* --Keep loops for multiple test execution
* --write PASS/FAIL back to Excel
*
* */


public class LoginTest extends BaseTest {

    @BeforeClass
    public void start(){

        System.out.println("=========Test Execution Started==========");
    }


     private static final String FILE_PATH = System.getProperty("user.dir")+"/testdata/TestData.xlsx";
     private static final String SHEET_NAME = ConfigReader.get("sheetName");


//     Each row from Excel become one test run
@Test(dataProvider = "testData",dataProviderClass = DataProviderUtils.class)
     public void endTOEndTest(String testCase,String username,String password,String firstname,String lastname,String pincode,String ExpectedResult,String result)
     {

         ExcelUtils excel = new ExcelUtils(FILE_PATH,SHEET_NAME);
        int rowIndex = excel.getRowIndex(testCase);


        try{

            System.out.println("Executing: "+testCase);

//            login
            LoginPage login  = new LoginPage(BaseTest.driver);
            login.login(username,password);
            if(login.checkFailedLogin())
            {
                ScreenshotUtils.captureScreenshot(driver,testCase+"_Fail");
                excel.setCellData(rowIndex, 7, "FAIL");
                Assert.fail("Login failed due to invalid credentials");
            }
            //  this wait until inventory appears in the url
            login.waitForLoginSuccess();

            //        validation for successfull login
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),"Login failed!");
            System.out.println("Login Successful - User navigated to Products Page");
            ScreenshotUtils.captureScreenshot(driver,testCase+"_LoginSuccess");
//            products
            ProductsPage products = new ProductsPage(driver);

            products.sortProductLowToHigh();
            products.addBackPack();
            products.addBikeLight();
            products.openCart();
//cart Page

            CartPage cart=  new CartPage(BaseTest.driver);
            cart.removeBackPack();
            cart.clickCheckout();

//            checkoutInfo
            CheckoutInfoPage checkoutInfo = new CheckoutInfoPage(BaseTest.driver);



            checkoutInfo.enterFirstName(firstname);
            checkoutInfo.enterLastName(lastname);
            checkoutInfo.enterPostalCode(pincode);
            checkoutInfo.clickContinue();


//overview
            CheckoutOverviewPage checkoutOverview = new CheckoutOverviewPage(driver);
            checkoutOverview.clickFinish();

//            complete
            CheckoutCompletePage checkoutComplete=  new CheckoutCompletePage(driver);
            checkoutComplete.verifyOrder();
            String message = checkoutComplete.getConfirmationText();

            Assert.assertTrue(message.contains("Thank you for your order!"),"Order not completed!");
//            screeshot after success
            ScreenshotUtils.captureScreenshot(driver,testCase+"_OrderSuccess");
            checkoutComplete.clickBackToHomeButton();
            excel.setCellData(rowIndex,7,"PASS");

            //logout
            products.logout();
        }catch (Exception e)
        {
            System.out.println("[FAIL] Test case failed; "+e.getMessage());
//            screenshot
            ScreenshotUtils.captureScreenshot(driver,testCase+"_FAILED");
            excel.setCellData(rowIndex,7,"FAIL");
            Assert.fail("Test failed: "+e.getMessage());
        }finally {
            excel.close();
//            closeBrowser();

        }




     }

        @AfterClass
     public void end(){
         System.out.println("=========Text Execution Ended============");
     }
}
