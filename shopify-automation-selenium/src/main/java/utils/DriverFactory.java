package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//webdriver implementation
public class DriverFactory {

	//initialize webdriver 
    public static WebDriver driver;

    //webdriver class
    public static WebDriver initDriver() {
    	
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        return driver;
    }
}