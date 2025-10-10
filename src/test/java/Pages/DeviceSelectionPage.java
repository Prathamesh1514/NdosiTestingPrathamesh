package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class DeviceSelectionPage {
    WebDriver driver;
    DeviceSelectionPage page;

    // Locators based on your screenshot

    @FindBy(xpath = "/html/body/div[1]/div/main/section/div[3]/div/form/div/div[1]/div/select")
    WebElement testformDeviceTypeDropdown;
    @FindBy(xpath = "//*[@id=\"inventory-form\"]")
    WebElement testFromInventoryForm;
    @FindBy(xpath = "//*[@id=\"color\"]")
    WebElement testFromClrDropdown;
    @FindBy(xpath = "//*[@id=\"brand\"]")
    WebElement testFromBrandDropdown;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[4]/div/label[1]")
    WebElement testFromStorage64;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[4]/div/label[2]/span")
    WebElement testFromStorage128;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[4]/div/label[2]/span")
    WebElement testFromStorage256;
    @FindBy(id = "quantity")
    WebElement testFromQuantity;
    @FindBy(xpath = "//*[@id=\"address\"]")
    WebElement testFromAddress;
    @FindBy(id = "inventory-next-btn")
    WebElement testFromNextButton;
    WebElement laptop256GBRadio_id;
    @FindBy(xpath = "//*[@id=\"quantity\"]")
    WebElement quantityInput_id;
    @FindBy(xpath = "//*[@id=\"unitPrice\"]")
    WebElement unitPriceField_id;
    @FindBy(xpath = "//*[@id=\"subtotal\"]")
    WebElement subtotalField_id;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[6]/div/span")
    WebElement testFromTotalValue;

    public DeviceSelectionPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectDeviceType(String deviceType) {

        new WebDriverWait(driver, Duration.ofSeconds(50)).until(visibilityOf(testFromInventoryForm));
        testformDeviceTypeDropdown.sendKeys(deviceType);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(testFromInventoryForm));
        System.out.println("this is device type" + deviceType);
    }


    public void selectBrand(String brand) {
        testFromBrandDropdown.sendKeys(brand);
    }

    public void selectColor(String color) {
        testFromClrDropdown.sendKeys(color);
    }

    public void selectStorage(String size) {
        if (size.equals("64GB")) testFromStorage64.click();
        else if (size.equals("128GB")) testFromStorage128.click();
        else if (size.equals("256GB")) testFromStorage128.click();
    }

    public void setQuantity(String qty) {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(testFromQuantity));
        testFromQuantity.clear();
//        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(testFromQuantity));

        testFromQuantity.sendKeys(qty);
    }

    public void setAddress(String address) {
        testFromAddress.clear();
        testFromAddress.sendKeys(address);
    }

    public void clickNextButton() {

        testFromNextButton.isDisplayed();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(testFromNextButton));
        testFromNextButton.click();
    }

}