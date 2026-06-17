package pages;

import org.openqa.selenium.WebDriver;

public class StorePage {

    WebDriver driver;

    //initialize webdriver 
    public StorePage(WebDriver driver) {
    	
        this.driver = driver;
    }

    //method to open store
    public void openStore() {
    	
        driver.get("https://store-1-dpsqam7f.myshopify.com/");
    }

    //method to verify open store
    public String getUrl() {
    	
        return driver.getCurrentUrl();
    }
}
