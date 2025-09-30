package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class WelcomePage {

WebDriver driver;

    @FindBy(xpath = "//*[@id=\"tab-btn-web\"]/span[2]")
    WebElement webAutomationButton_xpath;

    @FindBy(xpath="//*[@id=\"logout-button\"]")
    WebElement logoutButton_id;

    @FindBy(xpath = "//*[@id=\"practice-heading\"]")
    WebElement welcomePageTitle_xpath;

    @FindBy(xpath = "//*[@id=\"inventory-title\"]")
    WebElement assessmentInventoryForm_xpath;


    public void verifyWelcomePageIsDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(welcomePageTitle_xpath));
        welcomePageTitle_xpath.isDisplayed();
    }
    public void clickOnWebAutomation() {

        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(logoutButton_id));
        webAutomationButton_xpath.click();
        System.out.println("this is click");
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(webAutomationButton_xpath));

    }

    public void verifyAssessmentInventoryForm()
    {
        assessmentInventoryForm_xpath.isDisplayed();

    }
}
