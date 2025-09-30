package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class InventoryForm {

    WebDriver driver;

    public InventoryForm(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//*[@id=\"breakdown-total-value\"]")
    WebElement totalValue_xpath;

    @FindBy(xpath = "/html/body/div[1]/div/main/section/div[3]/div/form/div/div[1]/div/select")
    WebElement deviceType_xpath;

    @FindBy(xpath = "//*[@id=\"brand\"]")
    WebElement brand_xpath;

    @FindBy(xpath = "/html/body/div[1]/div/main/section/div[3]/div/form/div/div[4]/div/label[3]")
    WebElement storage_xpath;

    @FindBy(xpath = "//*[@id=\"color\"]")
    WebElement color_xpath;

    @FindBy(xpath = "//*[@id=\"quantity\"]")
    WebElement quantity_xpath;

    @FindBy(xpath = "//*[@id=\"address\"]")
    WebElement address_xpath;

    @FindBy(xpath = "//*[@id=\"inventory-next-btn\"]")

    WebElement nextButton_xpath;

    @FindBy(xpath = "//*[@id=\"inventory-back-btn\"]")
    WebElement backButton_xpath;

    public void selectDeviceType(String deviceType) {
        deviceType_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(deviceType_xpath));
        deviceType_xpath.sendKeys(deviceType);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(deviceType_xpath));
    }

    public void selectBrand(String brand) {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(brand_xpath));
        brand_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(brand_xpath));
        brand_xpath.sendKeys(brand);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(brand_xpath));
    }

    public void selectStorage() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(storage_xpath));
        storage_xpath.click();
    }

    public void selectColor(String Color) {
        storage_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(color_xpath));
        color_xpath.sendKeys(Color);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(color_xpath));
    }

    public void selectQuantity(String Quantity) {
        quantity_xpath.clear();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(quantity_xpath));
        quantity_xpath.sendKeys(Quantity);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(quantity_xpath));
    }

    public void delivaryAddress(String Address) {
        address_xpath.sendKeys(Address);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(address_xpath));
    }

    public void clickOnNextButton() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(nextButton_xpath));
        nextButton_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(backButton_xpath));

    }


}
