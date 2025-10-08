package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.io.FileDescriptor;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class DeviceSelectionPage {
    WebDriver driver;
    DeviceSelectionPage page;

    // Locators based on your screenshot

    @FindBy(xpath="/html/body/div[1]/div/main/section/div[3]/div/form/div/div[1]/div/select")
        WebElement testformDeviceTypeDropdown;
    @FindBy(xpath = "//*[@id=\"inventory-form\"]")
    WebElement testFromInventoryForm;
    @FindBy(xpath="//*[@id=\"color\"]")
            WebElement testFromClrDropdown;
    @FindBy(xpath = "//*[@id=\"brand\"]")
        WebElement testFromBrandDropdown;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[4]/div/label[1]")
        WebElement testFromStorage64;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[4]/div/label[2]/span")
        WebElement testFromStorage128;
    @FindBy(xpath="//*[@id=\"inventory-form-grid\"]/div[4]/div/label[2]/span")
            WebElement testFromStorage256;
    @FindBy(xpath = "//*[@id=\"inventory-form-grid\"]/div[4]/div/label[2]/span")
        WebElement testFromQuantity;
    @FindBy(xpath = "//*[@id=\"address\"]")
        WebElement testFromAddress;
    @FindBy(xpath = "//*[@id=\"address\"]")
        WebElement testFromNextButton;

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
        if(size.equals("64GB")) testFromStorage64.click();
        else if(size.equals("128GB")) testFromStorage128.click();
        else if(size.equals("256GB"))  testFromStorage128.click();
    }

    public void setQuantity(String qty) {
        testFromQuantity.clear();
        testFromQuantity.sendKeys(qty);
    }

    public void setAddress(String address) {
     testFromAddress.clear();
        testFromAddress.sendKeys(address);
    }
    public void clickNext() {
        testFromNextButton.click();
    }

    public void testFormWithInvalidQuantity() {
        page.selectDeviceType("Laptop");
        page.selectBrand("Dell");
        page.selectColor("Black");
        page.selectStorage("128GB");
        page.setQuantity("0"); // Test 0
        page.setAddress("Mumbai");
        page.clickNext();
        page.setQuantity("11"); // Test >10
        page.clickNext();

    }


    public void testFormWithValidData() {
        page.selectDeviceType("Laptop");
        page.selectBrand("Dell");
        page.selectColor("Black");
        page.selectStorage("128GB");
        page.setQuantity("2");
        page.setAddress("Mumbai");
        page.clickNext();
        Assert.assertTrue(driver.getCurrentUrl().contains("step2"));
    }

}