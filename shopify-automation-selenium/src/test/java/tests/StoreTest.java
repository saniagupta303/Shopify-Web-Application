package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

import pages.StorePage;
import utils.DriverFactory;
import utils.ScreenshotUtil;

public class StoreTest {

    WebDriver driver;
    
    //storepage 
    StorePage storePage;

    //method to setup
    @BeforeEach
    public void setup() {
    	
        driver = DriverFactory.initDriver();
        storePage = new StorePage(driver);
    }

    //method to test open store
    @Test
    public void openStoreTest() {

        try {
       
            storePage.openStore();

            String url = storePage.getUrl();

            Assertions.assertTrue(url.contains("myshopify.com"));

            ScreenshotUtil.capture(driver, "open store succes");

        } 
        catch (Exception e) {
        	
        	Assertions.fail("Test fail: " + e.getMessage());

            ScreenshotUtil.capture(driver, "open store fail");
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