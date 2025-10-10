package Tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import static Utils.FakeDataGenerator.generateRandomEmail;

public class NdosiTests extends Base {

    @Test
    public void verifyHomePageIsDisplayedTests() {
        homePage.verifyHomePageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Home Page");
        homePage.clickLearningMaterial();
        takesScreenshots.takesSnapShot(driver, "Clicks on Learning Material");
    }


    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")

    public void clickOnSignUp() {
        signUpPage.clickSignUpButton();
        takesScreenshots.takesSnapShot(driver, "Clicks on Sign Up");
        signUpPage.verifySignUpPageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Sign Up Page");
        signUpPage.enterFirstName("prathamesh");
        takesScreenshots.takesSnapShot(driver, "Enters First Name");
        signUpPage.enterLastName("Khulpe");
        takesScreenshots.takesSnapShot(driver, "Enters Last Name");
        String email = generateRandomEmail();
        signUpPage.enterEmail(email);
        takesScreenshots.takesSnapShot(driver, "Enters Email Address: " + email);
        signUpPage.enterPassword("password123");
        takesScreenshots.takesSnapShot(driver, "Enters Password");
        signUpPage.setConfirmPasswordField_xpath("password123");
        takesScreenshots.takesSnapShot(driver, "Confrim Pwd");
        signUpPage.clickRegisterButton();
        signUpPage.handleRegistrationAlert();
        takesScreenshots.takesSnapShot(driver, "Clicks on confirm button");

    }

    @Test(dependsOnMethods = "clickOnSignUp")

    public void loginPageTest() {
        loginPage.verifyLoginPageIsDisplayed();
        takesScreenshots.takesSnapShot(driver, "Login Page");
        loginPage.enterEmailAddress("prathamesh11@gmail.com");
        takesScreenshots.takesSnapShot(driver, "Handles UserName Alert");
        loginPage.enterPassword("password123");
        loginPage.clickLogin();
        takesScreenshots.takesSnapShot(driver, "Clicks on Login");
        loginPage.clickLogout();
        takesScreenshots.takesSnapShot(driver, "User Logged Out");
        loginPage.enterEmailAddress("prathamesh1@gmail.com");
        loginPage.enterPassword("password123");
        loginPage.clickLogin();
        takesScreenshots.takesSnapShot(driver, "User again Logged In");
    }

    @Test(dependsOnMethods = "loginPageTest")
    public void clickOnWebAutomation() {
        welcomePage.clickOnWebAutomation();
        takesScreenshots.takesSnapShot(driver, "Clicks on Web Automation");
        welcomePage.verifyAssessmentInventoryForm();
        takesScreenshots.takesSnapShot(driver, "Assessment Inventory Form");
    }

    @Test(dependsOnMethods = "clickOnWebAutomation")
    public void testFormWithValidQuantity() {
        deviceSelectionPage.selectDeviceType("Laptop");
        deviceSelectionPage.selectBrand("Macbook pro");
        deviceSelectionPage.selectColor("Black");
        deviceSelectionPage.selectStorage("128GB");
        deviceSelectionPage.setQuantity("1");
        deviceSelectionPage.setAddress("Mumbai");
        deviceSelectionPage.clickNextButton();
    }

    @Test(dependsOnMethods = "testFormWithValidQuantity")


    public void shippingMethod() {
        reviewPage.selectionOFshippingMethod();
        takesScreenshots.takesSnapShot(driver, "Selects Shipping Method");
        reviewPage.selectionOfWarranty();
        takesScreenshots.takesSnapShot(driver, "Selects Payment Method");
        reviewPage.selectionOfDiscountCode("SAVE20");
        takesScreenshots.takesSnapShot(driver, "Enters Discount Code");
        reviewPage.clickOnApplyButton();
        takesScreenshots.takesSnapShot(driver, "Clicks on Apply Button");

    }

    @Test(dependsOnMethods = "shippingMethod")
    public void addNewItem() {
        reviewPage.addToCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Add to Cart");
        deviceSelectionPage.selectDeviceType("Phone");
        deviceSelectionPage.selectBrand("Apple");
        deviceSelectionPage.selectColor("Black");
        deviceSelectionPage.selectStorage("128GB");
        deviceSelectionPage.setQuantity("1");
        deviceSelectionPage.setAddress("Sandton");
        deviceSelectionPage.clickNextButton();
        reviewPage.addToCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Add to Cart");
        reviewPage.reviewCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Review Cart");
        reviewPage.confirmCart();
        takesScreenshots.takesSnapShot(driver, "Clicks on Confirm Cart");
        reviewPage.viewHistory();
        takesScreenshots.takesSnapShot(driver, "Clicks on View History");

    }

    @Test(dependsOnMethods = "addNewItem")

    public void viewOrderDetails() {
        invoicesVerification.clickOnDownloadInvoice();
        takesScreenshots.takesSnapShot(driver, "Clicks on Download Invoice");
        invoicesVerification.clickOnViewInvoice();
        takesScreenshots.takesSnapShot(driver, "Clicks on View Invoice");
        invoicesVerification.closeInvoicePopUp();
        takesScreenshots.takesSnapShot(driver, "Closes Invoice Pop Up");

    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}