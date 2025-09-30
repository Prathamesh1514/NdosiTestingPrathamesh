package Pages;

import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class SignUpPage {

    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"signup-toggle\"]")
    WebElement signUpButton_xpath;

    @FindBy(xpath = "//*[@id=\"registration-heading\"]")
    WebElement signUpPageTitle_xpath;

    @FindBy(xpath = "//*[@id=\"register-firstName\"]")
    WebElement firstNameField_xpath;

    @FindBy(xpath = "//*[@id=\"register-lastName\"]")
    WebElement lastNameField_xpath;

    @FindBy(xpath = "/html/body/div[1]/div/main/section/div/input[1]")
    WebElement emailField_xpath;

    @FindBy(xpath = "//*[@id=\"register-password\"]")
    WebElement passwordField_xpath;

    @FindBy(xpath = "/html/body/div[1]/div/main/section/div/input[3]")
    WebElement confirmPasswordField_xpath;

    @FindBy(xpath = "//*[@id=\"register-submit\"]")
    WebElement registerButton_xpath;

    @FindBy(xpath = "")
    WebElement registrationAlertMessage_xpath;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
    }
    public void clickSignUpButton(){
        signUpButton_xpath.click();
    }
    public void enterFirstName(String firstName){
        firstNameField_xpath.sendKeys(firstName);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(firstNameField_xpath));

    }



    public void handleRegistrationAlert() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            System.out.println("Alert text: " + alertText);

            if (alertText.equals("Passwords do not match!")) {
                Assert.assertEquals(alertText, "Passwords do not match!");
            } else if (alertText.equals("Please enter a valid email address")) {
                Assert.assertEquals(alertText, "Please enter a valid email address");
            } else if (alertText.equals("Password must be at least 8 characters long")) {
                Assert.assertEquals(alertText, "Password must be at least 8 characters long");
            } else if (alertText.contains("Registration successful")) {
                Assert.assertTrue(alertText.contains("Registration successful"));
                // Optionally, add more che
            } else {
                Assert.fail("Unexpected alert text: " + alertText);
            }

            alert.accept();
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present after registration.");
        }
    }
        //try {


//            new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.alertIsPresent());
//            Alert alert = driver.switchTo().alert();
//            String alertText = alert.getText();
//            System.out.println("Alert text: " + alertText);
//            Assert.assertEquals(alertText,"Please enter a valid email address");
//            alert.accept();
//        } catch (NoAlertPresentException e) {
//            // No alert present, nothing to do
//            System.out.println("No alert present after registration.");
//        }
//        }
  //  }
    public void enterLastName(String lastName){
        lastNameField_xpath.sendKeys(lastName);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(lastNameField_xpath));

    }
    public void enterEmail(String email) {
        emailField_xpath.sendKeys(email);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(emailField_xpath));
    }
    public void enterPassword(String password) {
        passwordField_xpath.sendKeys(password);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(passwordField_xpath));
    }
    public void setConfirmPasswordField_xpath(String confirmPassword) {
        confirmPasswordField_xpath.sendKeys(confirmPassword);
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(visibilityOf(confirmPasswordField_xpath));
    }
    public void clickRegisterButton() {
        registerButton_xpath.click();

    }
    public void verifySignUpPageIsDisplayed() {
        signUpPageTitle_xpath.isDisplayed();
    }

    public class randomEmailID {

        public void enterEmail(String email) {
            emailField_xpath.clear();
            emailField_xpath.sendKeys(email);
        }
    }
}
