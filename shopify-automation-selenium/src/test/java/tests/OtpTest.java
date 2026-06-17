package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.OtpPage;
import utils.DriverFactory;
import utils.ScreenshotUtil;

public class OtpTest {

    WebDriver driver;
    
    //login page 
    LoginPage loginPage;
    
    //otp page
    OtpPage otpPage;

    //method to setup
    @BeforeEach
    public void setup() {
    	
        driver = DriverFactory.initDriver();
        loginPage = new LoginPage(driver);
        otpPage = new OtpPage(driver);
    }

    //method to test otp flow
    @Test
    public void otpFlowTest() {

        try {
            
        	//login credentials
            loginPage.openLoginPage();
            loginPage.enterEmail("guptasania303@gmail.com");
            loginPage.clickEmailSubmitAndHandleOtp();

            //otp validation
            String otp = "873324";  
            otpPage.enterOtp(otp);
            otpPage.submitOtp();

            ScreenshotUtil.capture(driver, "enter otp success");

        } 
        catch (Exception e) {
        	
            Assertions.fail("Test fail: " + e.getMessage());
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