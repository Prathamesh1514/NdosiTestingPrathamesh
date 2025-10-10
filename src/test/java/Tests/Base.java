package Tests;

import Pages.*;
import Utils.BrowserFactory;
import Utils.TakesScreenshots;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    BrowserFactory browserFactory = new BrowserFactory();
    final WebDriver driver = browserFactory.startBrowser("chrome", "https://www.ndosiautomation.co.za/");
    HomePage homePage = PageFactory.initElements(driver, HomePage.class);
    LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
    SignUpPage signUpPage = PageFactory.initElements(driver, SignUpPage.class);
    WelcomePage welcomePage = PageFactory.initElements(driver, WelcomePage.class);
    InventoryForm inventoryForm = PageFactory.initElements(driver, InventoryForm.class);
    TakesScreenshots takesScreenshots = new TakesScreenshots();
    ReviewPage reviewPage = PageFactory.initElements(driver, ReviewPage.class);
    DeviceSelectionPage deviceSelectionPage = PageFactory.initElements(driver, DeviceSelectionPage.class);
    InvoicesVerification invoicesVerification = PageFactory.initElements(driver, InvoicesVerification.class);
}
