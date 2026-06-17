package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import utils.ScreenshotUtil;

public class OtpPage {

    WebDriver driver;
    WebDriverWait wait;

    //method to initialize webdriver
    public OtpPage(WebDriver driver) {
    	
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    //locator
    By otpInput = By.xpath("//input[@type='text' or @inputmode='numeric' or contains(@name,'code') or contains(@placeholder,'code')]");
    By submitButton = By.xpath("//button[contains(text(),'Submit') or contains(text(),'Verify') or contains(text(),'Continue') or @type='submit']");

    //method to load OTP page
    public void waitForOtpPage() {

        wait.until(driver ->
                driver.getCurrentUrl().contains("authentication") ||
                driver.getCurrentUrl().contains("code")
        );
    }

    //method to enter OTP
    public void enterOtp(String otp) {

        waitForOtpPage();

        WebElement otpField = wait.until(ExpectedConditions.visibilityOfElementLocated(otpInput));

        otpField.click();
        otpField.clear();
        otpField.sendKeys(otp);
    }

    //method to submit OTP
    public void submitOtp() {

        WebElement submit = wait.until(driver -> {
        	
            try {
            	
                WebElement el = driver.findElement(submitButton);
                
                return (el.isDisplayed() && el.isEnabled()) ? el : null;
                
            } 
            catch (Exception e) {
            	
                return null;
            }
        });

        submit.click();

        wait.until(driver ->
                driver.getCurrentUrl().contains("myshopify.com"));

        //screenshot using your util class
        ScreenshotUtil.capture(driver, "enter otp success");
    }
}