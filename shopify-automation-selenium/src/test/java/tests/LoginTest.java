package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginTest {

    WebDriver driver;
    
    //login page 
    LoginPage loginPage;

    //method to setup
    @BeforeEach
    public void setup() {
    	
        driver = DriverFactory.initDriver();
        loginPage = new LoginPage(driver);
    }

    //method to test login flow
    @Test
    public void loginFlowTest() {

        try {
        	
            loginPage.openLoginPage();

            loginPage.enterEmail("guptasania303@gmail.com");

            loginPage.clickEmailSubmitAndHandleOtp();

        } 
        catch (Exception e) {

            Assertions.fail("Test failed: " + e.getMessage());
        }
    }

    //method to quit webdriver
    @AfterEach
    public void tearDown() {
    	
        if (driver != null) {
        	
            driver.quit();
        }
    }
}