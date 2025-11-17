package Tests;

import Pages.LoginPage;
import Utils.TakeScreenshots;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.security.Key;
import java.time.Duration;
import java.time.Instant;


@Test(priority = 1)
public class FrancinahTests extends Base{


    public void verifyHomePageIsDisplayedTests(){
        homePage.verifyHomePageIsDisplayed();
    }
    @Test(priority = 2, dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTests() {
        homePage.clickLearningMaterial();
        takeScreenshots.takesSnapShot(driver, "LearningMaterialPage");
    }

    @Test(priority = 3, dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void enterLoginEmail(){
        loginPage.enterLoginEmail("FMN@gmail.com");
    }

    @Test(priority = 4,dependsOnMethods = "enterLoginEmail")
    public void enterPasswordTests() {
        loginPage.enterPasswordId("Password@123");
    }

    @Test(priority = 5,dependsOnMethods = "enterPasswordTests")
    public void clickLoginTests() {
        loginPage.clickLogin();
    }

    @Test(priority = 6,dependsOnMethods = "clickLoginTests")
    public void verifyWelcomeHeading() {
        learningMaterialPage.verifyHeading();
    }

    @Test(priority = 7,dependsOnMethods = "verifyWelcomeHeading")
    public void clickWebAutomationAdvanceTab() throws InterruptedException {
        learningMaterialPage.clickWebAutomationAdvanceTab();
        Thread.sleep(2000);
    }

    @Test(priority = 8,dependsOnMethods = "clickWebAutomationAdvanceTab")
    public void verifyWebAutomationAdvancePageIsDisplayedTest(){
        webAutomationAdvancePage.verifyInventoryHeaderIsDisplayed();
    }

    @Test(priority = 9,dependsOnMethods = "verifyWebAutomationAdvancePageIsDisplayedTest")
    public void selectDeviceTypeTest() throws InterruptedException {
        webAutomationAdvancePage.selectDeviceType("Tablet");
        Thread.sleep(6000);
    }

    @Test(priority = 10,dependsOnMethods = "selectDeviceTypeTest")
    public void selectDeviceBrandTest() throws InterruptedException {
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        Thread.sleep(2000);
    }

    @Test(priority = 11,dependsOnMethods = "selectDeviceBrandTest")
    public void selectStorageTest() throws InterruptedException {
        webAutomationAdvancePage.selectStorage("storage-64GB");
        Thread.sleep(2000);
    }

    @Test(priority = 12, dependsOnMethods = "selectStorageTest")
    public void colorSelectTest() {
        webAutomationAdvancePage.selectColor("White");
       // Thread.sleep(6000);
    }

    @Test(priority = 13, dependsOnMethods = "colorSelectTest")
    public void increaseQuantityTest() {
        webAutomationAdvancePage.increaseQuantity(Keys.ARROW_UP);
    }

    @Test(priority = 14,dependsOnMethods = "increaseQuantityTest")
    public void enterAddressTest() {
        webAutomationAdvancePage.enterAddress("45 Modiba Street");
    }
    @Test(priority = 15, dependsOnMethods = "enterAddressTest")
    public void inventoryNextBtnTest() {
        webAutomationAdvancePage.clickInventoryNextBtn();
    }
    @Test(priority = 15)
    public void verifysuccessfullogin(){
        homePage.clickLearningMaterial();
        loginPage.enterLoginEmail("FMN@gmail.com");
        loginPage.enterPasswordId("Password@123");
        loginPage.clickLogin();
        learningMaterialPage.verifyHeading();
    }
    @Test (priority =16)
    public void verifyInvalidLoginWithIncorrectCredentials() {
        // Arrange
        homePage.clickLearningMaterial();
        loginPage.enterLoginEmail("FMN@gmail.com");
        loginPage.enterPasswordId("WrongPassword123");
        loginPage.clickLogin();
        loginPage.handleAlertIfPresent();
        loginPage.isOnLoginPage();

    }

   // @Test(priority = 16)
   // public void verifyLoginWithEmptyFields() {
        //Arrange
       // homePage.clickLearningMaterial();

        // Act - don't enter any credentials
       // loginPage.clickLogin();

        // Assert
       // String actualAlert = loginPage.getAlertText();
      //  Assert.assertEquals(actualAlert, "Please enter both email and password");
       // loginPage.acceptAlert();
  //  }


    @AfterTest
    void closeBrowser(){
        driver.quit();
    }
}