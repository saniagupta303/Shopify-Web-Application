package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

import pages.StorePage;
import pages.StorePasswordPage;
import utils.DriverFactory;
import utils.ScreenshotUtil;

public class StorePasswordTest {

    WebDriver driver;
    
    //store page
    StorePage openStore;
    
    //store password page
    StorePasswordPage passwordPage;
    
    //method to setup
    @BeforeEach
    public void setup() {
    	
        driver = DriverFactory.initDriver();
        openStore = new StorePage(driver);
        passwordPage = new StorePasswordPage(driver);
    }

    //method to test unlock store
    @Test
    public void unlockStoreTest() {

        try {
        	
            //open store
            openStore.openStore();

            //enter password
            passwordPage.enterPassword("thiedo");

            //click submit/enter button
            passwordPage.clickSubmit();

            //Thread.sleep(3000);

            Assertions.assertTrue(driver.getCurrentUrl().contains("myshopify.com"),"Store not unlocked properly");

            ScreenshotUtil.capture(driver, "store unlocked success");

        } 
        catch (Exception e) {

        	Assertions.fail("Test fail: " + e.getMessage());
        	
            ScreenshotUtil.capture(driver, "store unlocked failure"); 
        }
    }

    //method to exit driver
    @AfterEach
    public void tearDown() {
    	
        if (driver != null) {
        	
            driver.quit();
        }
    }
}