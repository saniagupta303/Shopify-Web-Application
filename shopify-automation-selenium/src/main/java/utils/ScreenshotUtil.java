package utils;

import org.openqa.selenium.*;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

//screenshot capturing 
public class ScreenshotUtil {

    //method to capture screenshot
    public static void capture(WebDriver driver, String name) {
    	
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
        	
            FileUtils.copyFile(src, new File("screenshots/" + name + ".png"));
        } 
        catch (IOException e) {
        	
            e.printStackTrace();
        }
    }
}