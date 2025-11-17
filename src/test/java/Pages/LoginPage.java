package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "login-email")
    WebElement loginEmail_id;
    @FindBy(id = "login-password")
    WebElement loginPassword_id;
    @FindBy(id = "login-submit")
    WebElement loginSubmit_id;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterLoginEmail(String email) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(loginEmail_id));
        loginEmail_id.sendKeys(email);
    }

    public void enterPasswordId(String password) {
        loginPassword_id.sendKeys(password);
    }

    public void clickLogin() {
        loginSubmit_id.click();
    }

    public void handleAlertIfPresent() {
        String expectedErrorMessage = "Invalid email or password";
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();
            System.out.println("Alert message: " + alertText);

            // Assert that the alert text matches the expected message
            Assert.assertEquals(alertText, expectedErrorMessage,
                    "Alert text does not match expected error message!");

            alert.accept(); // close the alert
        } catch (Exception e) {
            System.out.println("No alert present within timeout.");
            Assert.fail("Expected alert was not present.");
        }
    }



    public boolean isOnLoginPage() {
        try {
            // Wait for login submit button to be visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(visibilityOf(loginSubmit_id));
            return loginSubmit_id.isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            System.out.println("Login page elements not found: " + e.getMessage());
            return false;
        }
    }

    // Additional helper method - checks if alert is present without accepting
    public boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    // Dismiss alert (click Cancel)
    public void dismissAlert() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.dismiss();
            System.out.println("Alert dismissed successfully");
        } catch (NoAlertPresentException | TimeoutException e) {
            System.out.println("No alert to dismiss: " + e.getMessage());
        }
    }

    // Check if login button is displayed
    public boolean isLoginButtonDisplayed() {
        try {
            return loginSubmit_id.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // Get alert text and accept in one method
    public String getAlertTextAndAccept() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        } catch (NoAlertPresentException | TimeoutException e) {
            System.out.println("No alert present: " + e.getMessage());
            return null;
        }
    }
}


