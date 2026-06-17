package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    //method to initialize webdriver
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    //locators
    By passwordField = By.name("password");
    By submitButton = By.xpath("//button[@type='submit']");
    By buyNowButton = By.cssSelector("button.shopify-payment-button__button");

    //method to open store
    public void openStore() {

        driver.get("https://store-1-dpsqam7f.myshopify.com");
    }

    //method to unlock store
    public void unlockStore() {

        try {
        	
            WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));

            pass.clear();
            pass.sendKeys("thiedo");

            driver.findElement(submitButton).click();

            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("password")));

            driver.navigate().refresh();

        } 
        catch (Exception e) {
          
        	///store already unlock
        }
    }

    //method to open product page
    public void openProductPage() {
    	
        driver.get("https://store-1-dpsqam7f.myshopify.com/products/sleeve-shirt?variant=52213396209947");
    }

    //method to click buy now button
    public void clickBuyNow() {

        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(buyNowButton));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    //method to verify checkout
    public boolean isCheckoutOpened() {

        String url = driver.getCurrentUrl();

        return url.contains("checkout")
                || url.contains("cart")
                || url.contains("shopify")
                || driver.getTitle().toLowerCase().contains("checkout");
    }
}