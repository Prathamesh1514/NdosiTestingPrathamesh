package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class  LogintoNdoshiBasics {

        WebDriver driver;


        @org.testng.annotations.Test
        public void startBrowser() throws InterruptedException {
            driver = new ChromeDriver();
            driver.get("https://www.ndosiautomation.co.za/");
            driver.manage().window().maximize();
            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "startBrowser")
        public void clickOnLearning() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div[1]/div/nav/div/ul/li[7]/button")).click();
            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "clickOnLearning")

        public void verifyLoginPage() {
            driver.findElement(By.xpath("//*[@id=\"login-heading\"]")).isDisplayed();

        }

        @org.testng.annotations.Test(dependsOnMethods = "verifyLoginPage")

        public void enterUsername() throws InterruptedException {

            driver.findElement(By.xpath("//*[@id=\"login-email\"]")).sendKeys("prathamesh1514@gmail.com");
            System.out.println("this is username");
            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "enterUsername")

        public void enterpwd() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"login-password\"]")).sendKeys("Prath@1234");

            System.out.println("this is pwd");
            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "enterpwd")
        public void clickLogin() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div[1]/div/main/section/div/button")).click();
            System.out.println("this is click");
            Thread.sleep(5000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "clickLogin")

        public void waitForLogoutAndPractise() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div/div/main/section/div[1]/button")).isDisplayed();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "waitForLogoutAndPractise")

        public void selectWebAutomation() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"tab-btn-web\"]/span[2]")).click();
            Thread.sleep(5000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectWebAutomation")
        public void verifyAssessmentInvetoryForm() throws InterruptedException {

            driver.findElement(By.xpath("//*[@id=\"inventory-title\"]")).isDisplayed();
            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "verifyAssessmentInvetoryForm")
        public void selectDeviceDropdown() throws InterruptedException {
            driver.findElement(By.xpath("/html/body/div/div/main/section/div[3]/div/form/div/div[1]/div/select")).click();
            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectDeviceDropdown")
        public void selectDeviceType() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"deviceType\"]")).sendKeys("Phone");

            Thread.sleep(3000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectDeviceType")
        public void selectDropdownBrand() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"brand\"]")).click();
            Thread.sleep(2000);

        }

        @org.testng.annotations.Test(dependsOnMethods = "selectDropdownBrand")

        public void selectBrand() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"brand\"]")).sendKeys("Samsung");
            Thread.sleep(2000);

        }

        @org.testng.annotations.Test(dependsOnMethods = "selectBrand")
        public void selectStorage() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"inventory-form-grid\"]/div[4]/div/label[3]/span")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectStorage")
        public void selectDropdownClr() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"color\"]")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectDropdownClr")
        public void clrSelection() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"color\"]")).sendKeys("Black");
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "clrSelection")
        public void quantitySelection() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"quantity\"]")).clear();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "quantitySelection")

        public void enterQuantity() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"quantity\"]")).sendKeys("2");
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "enterQuantity")
        public void enterAddress() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"address\"]")).sendKeys("Hyde park , Sandton");
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "enterAddress")
        public void verifyQuantityAndPrice() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"step1-pricing-summary\"]/div/div[2]")).isDisplayed();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "verifyQuantityAndPrice")
        public void clickOnNext() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"inventory-next-btn\"]")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "clickOnNext")

        public void selectShippingMethod() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"inventory-review-step\"]/div[1]/div[2]/div[2]/div[1]/div/label[2]")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectShippingMethod")

        public void selectWarrenty() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"inventory-review-step\"]/div[1]/div[2]/div[2]/div[2]/div/label[2]/input")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "selectWarrenty")

        public void enterDiscount() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"discount-code\"]")).sendKeys("SAVE20");
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "enterDiscount")
        public void clickApply() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"apply-discount-btn\"]")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "clickApply")

        public void verifyPurchaseDetails() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"pricing-summary\"]/div[2]/span[10]")).isDisplayed();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "verifyPurchaseDetails")

        public void clickOnConfirmPurchase() throws InterruptedException {
            driver.findElement(By.xpath("//*[@id=\"purchase-device-btn\"]")).click();
            Thread.sleep(2000);
        }

        @org.testng.annotations.Test(dependsOnMethods = "clickOnConfirmPurchase")
        public void closeBrowser() {
            driver.quit();
        }

    }

