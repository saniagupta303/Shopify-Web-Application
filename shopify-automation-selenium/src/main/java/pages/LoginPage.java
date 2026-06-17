package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import utils.ScreenshotUtil;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    //method to initialize webdriver
    public LoginPage(WebDriver driver) {
    	
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    //locator
    By emailInput = By.xpath("//input[@type='email' or @name='email' or contains(@placeholder,'email') or contains(@placeholder,'Email')]");
    By submitButton = By.xpath("//button[contains(@type,'submit') or contains(.,'Continue') or contains(@class,'submit')]" +" | //input[@type='submit']");

    //method to open login page
    public void openLoginPage() {

        driver.get("https://store-1-dpsqam7f.myshopify.com/account/login");

        wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
    }

    //method to enter email
    public void enterEmail(String email) {

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));

        emailField.click();
        emailField.clear();
        emailField.sendKeys(email);
    }

    //method to click submit button and handle OTP
    public void clickEmailSubmitAndHandleOtp() {

        WebElement submit = wait.until(driver -> {
        	
            try {
            	
                WebElement el = driver.findElement(submitButton);
                
                return (el.isDisplayed() && el.isEnabled()) ? el : null;
            } 
            catch (Exception e) {
            	
                return null;
            }
        });

        //click submit button
        try {
        	
            submit.click();
        } 
        catch (Exception e) {
        	
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
        }

        //handle otp page 
        wait.until(driver ->
                driver.getCurrentUrl().contains("authentication") ||
                driver.getCurrentUrl().contains("challenge") ||
                driver.getCurrentUrl().contains("verify")
        );


        //screenshot using your util class
        ScreenshotUtil.capture(driver, "login page success");
    }
}