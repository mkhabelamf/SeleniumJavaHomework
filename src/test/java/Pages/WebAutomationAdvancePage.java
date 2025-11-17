package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.titleContains;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class WebAutomationAdvancePage {

    WebDriver driver;

    @FindBy(id = "inventory-title")
    WebElement inventoryHeader_id;

    @FindBy(id = "deviceType")
    WebElement deviceTypeDropDown_id;

    @FindBy(id = "brand")
    WebElement tabletBrand_id;

    @FindBy(id = "storage-64GB")
    WebElement storage_id;

    @FindBy(name = "color")
    WebElement color;

    @FindBy(id = "quantity")
    WebElement quantity_id;

    @FindBy(id = "address")
    WebElement address_id;

    @FindBy(id = "inventory-next-btn")
    WebElement inventory_next_btn_id;

    public WebAutomationAdvancePage(WebDriver driver){
        this.driver=driver;
    }

    public void verifyInventoryHeaderIsDisplayed(){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(inventoryHeader_id));
        inventoryHeader_id.isDisplayed();
    }
    public void selectDeviceType(String deviceType){
        deviceTypeDropDown_id.sendKeys(deviceType);
    }

    public void selectTabletBrand(String deviceBrand){
        tabletBrand_id.sendKeys(deviceBrand);
    }


    public void selectStorage(String storage){
        storage_id.sendKeys("storage-64GB");
    }

    public void selectColor(String option) {
        Select dropdown = new Select(color);
        dropdown.selectByVisibleText(option);
    }

    public void increaseQuantity(Keys key) {
        WebElement qtyInput = driver.findElement(By.id("quantity"));
        qtyInput.sendKeys(key);
    }
    public void enterAddress(String address) {
        WebElement addressInput = driver.findElement(By.id("address"));
        addressInput.clear();
        addressInput.sendKeys(address);
    }
    public void clickInventoryNextBtn() {
        inventory_next_btn_id.click();
    }
}
