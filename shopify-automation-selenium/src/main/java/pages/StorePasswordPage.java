package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StorePasswordPage {

    WebDriver driver;
    
    //initialize webdriver
    public StorePasswordPage(WebDriver driver) {

        this.driver = driver;
    }

    //locators
    By passwordInput = By.name("password");
    By submitButton = By.cssSelector("button[type='submit']");
    
    //method to enter password
    public void enterPassword(String password) {
    	
        driver.findElement(passwordInput).sendKeys(password);
    }
    
    //method to click submit button
    public void clickSubmit() {
    	
        driver.findElement(submitButton).click();
    }
}
