package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.ProductPage;
import utils.DriverFactory;
import utils.ScreenshotUtil;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductTest {

	//initialize webdriver
    WebDriver driver;
    
    //product page
    ProductPage productPage;
    
    //method to setup
    @BeforeEach
    public void setup() {
        driver = DriverFactory.initDriver();
        productPage = new ProductPage(driver);
    }

    //method to test verify buy now button
    @Test
    public void verifyBuyNowFlow() {

        try {
            
        	//open store
            productPage.openStore();

            //unlock store
            productPage.unlockStore();

            //open product page
            productPage.openProductPage();

            //click buy now button
            productPage.clickBuyNow();

            //validate redirected to checkout page
            assertTrue(productPage.isCheckoutOpened(),"checkout page not opened correctly");
            
            ScreenshotUtil.capture(driver, "buy now success");
        } 
        catch (Exception e) {
        	
            ScreenshotUtil.capture(driver, "buy now failed");
            throw e;
        }
    }
    
    //method to exit webdriver
    @AfterEach
    public void tearDown() {
    	
        driver.quit();
    }
}