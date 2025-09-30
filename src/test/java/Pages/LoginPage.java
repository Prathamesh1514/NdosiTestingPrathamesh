package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "login-heading")
    WebElement loginPageTitle_id;
    @FindBy(id = "login-email")
    WebElement emailField_id;
    @FindBy(id = "login-password")
    WebElement passwordField_id;

    @FindBy(xpath = "/html/body/div/div/main/section/div/button")
    WebElement loginButton_id;

    @FindBy(xpath = "/html/body/div[1]/div/main/section/div[1]/h2")
    WebElement loginmessage_xpath;

    @FindBy(xpath = "//*[@id=\"logout-button\"]")
    WebElement logoutButton_id;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyLoginPageIsDisplayed() {
        loginPageTitle_id.isDisplayed();
    }

    public void enterusername(String username) {
        emailField_id.sendKeys(username);
    }

    public void enterEmailAddress(String email) {
        emailField_id.clear();
        emailField_id.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField_id.sendKeys(password);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(passwordField_id));

    }

    public void clickLogin() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(passwordField_id));
        loginButton_id.click();
        System.out.println("this is click");
        // new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(loginButton_id));

    }

    public void verifyMessageOnLoginPage() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(logoutButton_id));
        logoutButton_id.isDisplayed();
        System.out.println("this is welcome2");
        loginmessage_xpath.isDisplayed();
        new WebDriverWait(driver, Duration.ofSeconds(50)).until(visibilityOf(loginmessage_xpath));
    }

    public void clickLogout() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(logoutButton_id));
        logoutButton_id.click();
        System.out.println("this is logout");
        }

    public void handleUserNameAlert() {

        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);

        if (alertText.contains("Invalid credentials")) {
            Assert.assertTrue(alertText.contains("Invalid credentials. Use: prathamesh1@gmail.com / password123"));
        } else {
            Assert.fail("Unexpected alert text: " + alertText);
        }
        alert.accept();
    }

}

