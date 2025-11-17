package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class TakeScreenshots {

    private static final String SCREENSHOT_DIR = System.getProperty("user.dir") + "/Screenshots";

    public void takesSnapShot(WebDriver driver, String screenshotName) {
        // Create directory if it doesn't exist
        File directory = new File(SCREENSHOT_DIR);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File src = takesScreenshot.getScreenshotAs(OutputType.FILE);
        File destination = new File(SCREENSHOT_DIR, screenshotName + ".png");

        try {
            FileUtils.copyFile(src, destination);
            System.out.println("Screenshot saved: " + destination.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + screenshotName);
            e.printStackTrace();
        }
    }
}