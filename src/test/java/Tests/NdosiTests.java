package Tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.io.IOException;

import static Utils.FakeDataGenerator.generateRandomEmail;

public class NdosiTests extends Base {

    @Test
    public void verifyHomePageIsDisplayedTests()  {
        homePage.verifyHomePageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Home Page");
    }

    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTests() {
        homePage.clickLearningMaterial();
        takesScreenshots.takesSnapShot(driver, "Clicks on Learning Material");
    }

    @Test(dependsOnMethods = "clickLearningMaterialTests")
    public void clickOnSignUp() {
        signUpPage.clickSignUpButton();
        takesScreenshots.takesSnapShot(driver, "Clicks on Sign Up");
    }

    @Test(dependsOnMethods = "clickOnSignUp")
    public void verifySignUpPageIsDisplayedTests() {
        signUpPage.verifySignUpPageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Sign Up Page");
    }

    @Test(dependsOnMethods = "verifySignUpPageIsDisplayedTests")
    public void enterFirstNameTests() {
        signUpPage.enterFirstName("prathamesh");
        takesScreenshots.takesSnapShot(driver, "Enters First Name");
    }

    @Test(dependsOnMethods = "enterFirstNameTests")
    public void enterLastNameTests() {
        signUpPage.enterLastName("Khulpe");
        takesScreenshots.takesSnapShot(driver, "Enters Last Name");
    }

    @Test(dependsOnMethods = "enterLastNameTests")

    public void testUniqueEmailSignup() {
        String email = generateRandomEmail();
        signUpPage.enterEmail(email);
        takesScreenshots.takesSnapShot(driver, "Enters Email Address: " + email);
    }

    @Test(dependsOnMethods = "testUniqueEmailSignup")
    public void enterPasswordTestsSignUp() {
        signUpPage.enterPassword("password123");
        takesScreenshots.takesSnapShot(driver, "Enters Password");
    }

    @Test(dependsOnMethods = "enterPasswordTestsSignUp")
    public void confirmPassword() {
        signUpPage.setConfirmPasswordField_xpath("password123");
        takesScreenshots.takesSnapShot(driver, "Confrim Pwd");
    }

    @Test(dependsOnMethods = "confirmPassword")
    public void clickSignUpTests() {
        signUpPage.clickRegisterButton();
        // Handle the alert immediately after clicking register
        signUpPage.handleRegistrationAlert();
//        // Only take a screenshot after the alert is handled
        takesScreenshots.takesSnapShot(driver, "Clicks on confirm button");
    }

    @Test(dependsOnMethods = "clickSignUpTests")

    public void verifyLoginPageIsDisplayedTests() {
        loginPage.verifyLoginPageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Login Page");
    }

    @Test(dependsOnMethods = "verifyLoginPageIsDisplayedTests")
    public void enterUsernameLoginTests() {

        loginPage.enterEmailAddress("prathamesh1@gmail.com");
        //  loginPage.handleUserNameAlert();
        takesScreenshots.takesSnapShot(driver, "Handles UserName Alert");

    }

    @Test(dependsOnMethods = "enterUsernameLoginTests")
    public void enterPasswordLoginTests() {
        loginPage.enterPassword("password123");
    }

    @Test(dependsOnMethods = "enterPasswordLoginTests")
    public void clickLoginTests() {
        loginPage.clickLogin();
        takesScreenshots.takesSnapShot(driver, "Clicks on Login");
    }

    @Test(dependsOnMethods = "clickLoginTests")
    public void logOutTests() {
        loginPage.clickLogout();
        takesScreenshots.takesSnapShot(driver, "User Logged Out");
    }

    @Test(dependsOnMethods = "logOutTests")

    public void againLoginTests() {
        loginPage.enterEmailAddress("prathamesh1@gmail.com");
        loginPage.enterPassword("password123");
        loginPage.clickLogin();
        takesScreenshots.takesSnapShot(driver, "User again Logged In");
    }

    @Test(dependsOnMethods = "againLoginTests")
    public void clickOnWebAutomation() {
        welcomePage.clickOnWebAutomation();
        takesScreenshots.takesSnapShot(driver, "Clicks on Web Automation");
    }

    @Test(dependsOnMethods = "clickOnWebAutomation")
    public void verifyAssessmentInventoryForm() {
        welcomePage.verifyAssessmentInventoryForm();
        takesScreenshots.takesSnapShot(driver, "Assessment Inventory Form");
    }

    @Test(dependsOnMethods = "verifyAssessmentInventoryForm")
    public void fillInventoryForm() {
        inventoryForm.selectDeviceType("Phone");
        takesScreenshots.takesSnapShot(driver, "Selects Device Type");
    }

    @Test(dependsOnMethods = "fillInventoryForm")
    public void selectBrand() {

        inventoryForm.selectBrand("Samsung");
        takesScreenshots.takesSnapShot(driver, "Selects Brand");

    }

    @Test(dependsOnMethods = "selectBrand")
    public void selectM() {
        inventoryForm.selectStorage();
        takesScreenshots.takesSnapShot(driver, "Selects storage");
    }

    @Test(dependsOnMethods = "selectM")

    public void selectColor() {
        inventoryForm.selectColor("White");
        takesScreenshots.takesSnapShot(driver, "Selects Color");
    }

    @Test(dependsOnMethods = "selectColor")
    public void selectQuantity() {
        inventoryForm.selectQuantity("2");
        takesScreenshots.takesSnapShot(driver, "Selects Quantity");
    }

    @Test(dependsOnMethods = "selectQuantity")
    public void delivaryAddress() {
        inventoryForm.delivaryAddress("Sandon");
        takesScreenshots.takesSnapShot(driver, "Enters Address");
    }

    @Test(dependsOnMethods = "delivaryAddress")
    public void clickOnNextButton() {
        inventoryForm.clickOnNextButton();
        takesScreenshots.takesSnapShot(driver, "Clicks on Next Button");
    }

    @Test(dependsOnMethods = "clickOnNextButton")
    public void verifyReviewPageIsDisplayedTests() {
        reviewPage.verifyReviewPageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Review Page");
    }

    @Test(dependsOnMethods = "verifyReviewPageIsDisplayedTests")
    public void clickOnShippingMethod() {
        reviewPage.selectionOFshippingMethod();
        takesScreenshots.takesSnapShot(driver, "Selects Shipping Method");
    }

    @Test(dependsOnMethods = "clickOnShippingMethod")
    public void clickOnPaymentMethod() {
        reviewPage.selectionOfWarranty();
        takesScreenshots.takesSnapShot(driver, "Selects Payment Method");
    }

    @Test(dependsOnMethods = "clickOnPaymentMethod")
    public void enterDiscountCode() {
        reviewPage.selectionOfDiscountCode("SAVE20");
        takesScreenshots.takesSnapShot(driver, "Enters Discount Code");
    }

    @Test(dependsOnMethods = "enterDiscountCode")
    public void clickOnNextButtonReviewPage() {
        reviewPage.clickOnApplyButton();
        takesScreenshots.takesSnapShot(driver, "Clicks on Apply Button");
    }

    @Test(dependsOnMethods = "clickOnNextButtonReviewPage")
    public void addToCart() {
        reviewPage.addToCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Add to Cart");
    }

    @Test(dependsOnMethods = "addToCart")
    public void reviewCart() {
        reviewPage.reviewCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Review Cart");
    }
    @Test(dependsOnMethods = "reviewCart")
    public void confirmCart() {
        reviewPage.confirmCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Confirm Cart");
    }
    @Test(dependsOnMethods = "confirmCart")
    public void setConfirmCartButton_xpath() {
        reviewPage.setConfirmCartButton_xpath();
        takesScreenshots.takesSnapShot(driver, "Clicks on Close Button");
    }
    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}