package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class InvoicesVerification {

    @FindBy(xpath = "/html/body/div/div/main/section/div[3]/div/div[2]/div/div[2]/div/div[3]/button[1]")
    WebElement clickOnViewInvoice_xpath;

    @FindBy(xpath = "/html/body/div/div/main/section/div[3]/div/div[2]/div/div[2]/div/div[3]/button[2]")
    WebElement clickOnDownloadInvoice_xpath;

    @FindBy(xpath = "//*[@id=\"close-invoice-history-btn\"]")
    WebElement closeInvoicePopUp_xpath;

    @FindBy(xpath = "//*[@id=\"invoices-toggle-btn\"]")
    WebElement reverifyInvoicePopUp_xpath;


    WebDriver driver;

    public InvoicesVerification(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOnViewInvoice() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(clickOnViewInvoice_xpath));
        System.out.println("Clicking on View Invoice button");
        clickOnViewInvoice_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(clickOnViewInvoice_xpath));
    }

    public void clickOnDownloadInvoice() {

        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(clickOnViewInvoice_xpath));
        clickOnDownloadInvoice_xpath.click();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(clickOnDownloadInvoice_xpath));
    }

    public void closeInvoicePopUp() {

        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(closeInvoicePopUp_xpath));
        closeInvoicePopUp_xpath.click();
    }



}
