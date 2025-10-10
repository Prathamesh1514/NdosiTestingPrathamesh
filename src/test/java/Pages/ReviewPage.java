package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.cert.X509Certificate;
import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class ReviewPage {

    WebDriver driver;

    public ReviewPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//*[@id=\"shipping-express\"]")
    WebElement expressShipping_xpath;

    @FindBy(xpath = "//*[@id=\"warranty-1yr\"]")
    WebElement oneYearWarranty_xpath;

    @FindBy(xpath = "//*[@id=\"warranty-1yr\"]")
    WebElement discoundCode_xpath;

    @FindBy(xpath = "//*[@id=\"inventory-form\"]")
    WebElement nextButton_xpath;

    @FindBy(xpath = "//*[@id=\"apply-discount-btn\"]")
    WebElement applyButton_xpath;

    @FindBy(xpath = "//*[@id=\"add-to-cart-btn\"]")
    WebElement addToCartButton_xpath;

   @FindBy(xpath = "//*[@id=\"review-cart-btn\"]")
    WebElement reviewCartButton_xpath;

   @FindBy(xpath = "//*[@id=\"confirm-cart-btn\"]")
    WebElement confirmCartButton_xpath;

   @FindBy(xpath = "//*[@id=\"purchase-success-toast\"]/div[1]/button")
    WebElement closeButton_xpath;

   @FindBy(xpath = "//*[@id=\"view-history-btn\"]")
   WebElement viewHistoryButton_xpath;

   @FindBy(id="view-invoice-INV-1760081075181")
    WebElement viewButton_xpath;

    //*[@id="download-invoice-INV-1760081075181"]

   @FindBy(xpath ="//*[@id=\"download-invoice-INV-1760081075181\"]")
   WebElement getSaveDocument_xpath;


    public void selectionOFshippingMethod() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(expressShipping_xpath));
        expressShipping_xpath.click();
    }

    public void selectionOfWarranty() {
        oneYearWarranty_xpath.click();
    }

    public void selectionOfDiscountCode(String discountCode) {
        //discoundCode_xpath.clear();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(discoundCode_xpath));
        discoundCode_xpath.sendKeys(discountCode);
    }

    public void verifyReviewPageIsDisplayed()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(nextButton_xpath));
        nextButton_xpath.isDisplayed();
    }

    public void clickOnApplyButton()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(applyButton_xpath));
        applyButton_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(addToCartButton_xpath));
    }

    public void addToCart()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(addToCartButton_xpath));
        addToCartButton_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(reviewCartButton_xpath));
    }

    public void reviewCart()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(reviewCartButton_xpath));
        reviewCartButton_xpath.click();
    }
    public void confirmCart()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(confirmCartButton_xpath));
        confirmCartButton_xpath.click();
    }
    public void setConfirmCartButton_xpath()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(closeButton_xpath));
        closeButton_xpath.isDisplayed();
    }
    public void viewHistory()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(viewHistoryButton_xpath));
        viewHistoryButton_xpath.click();
    }
    public void clickOnView()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(viewButton_xpath));
        viewButton_xpath.click();
    }

    public void clickOnSave()
    {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(getSaveDocument_xpath));
        getSaveDocument_xpath.click();
    }
}
