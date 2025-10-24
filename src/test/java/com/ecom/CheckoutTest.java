package com.ecom;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckoutTest extends BaseTest {

    @Test
    public void testECommerceCheckoutFlow() throws Exception {

        test.info("Starting E-Commerce Checkout Test");

        test.info("Loading static test data...");
        UserData user = TestData.getTestUser();
        test.info("Test data loaded for: " + user.getEmail());

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        AccountDeletedPage accountDeletedPage = new AccountDeletedPage(driver);

        driver.get("http://automationexercise.com");
        test.pass("Navigated to automationexercise.com");

        Assert.assertTrue(homePage.homeLink.isDisplayed(), "Home page is not visible");
        test.pass("Verified home page is visible");

        homePage.clickSignupLogin();
        test.pass("Clicked 'Signup / Login' button");

        test.info("Starting account registration...");
        loginPage.fillSignupForm(user);
        loginPage.fillAccountInformation(user);
        test.pass("Filled all registration details and created account");

        Assert.assertTrue(accountCreatedPage.accountCreatedText.isDisplayed(), "'ACCOUNT CREATED!' text not visible");
        test.pass("Verified 'ACCOUNT CREATED!' is visible");
        accountCreatedPage.clickContinue();

        try {
            driver.navigate().refresh();
            Thread.sleep(2000);
        } catch (Exception e) {

        }

        String expectedUsername = "Logged in as " + user.getUsername();
        Assert.assertEquals(homePage.loggedInAsText.getText(), expectedUsername, "'Logged in as' text does not match");
        test.pass("Verified 'Logged in as " + user.getUsername() + "'");

        homePage.addFirstProductToCart();
        test.pass("Added first product to cart");
        homePage.clickContinueShopping();

        homePage.clickCart();
        test.pass("Clicked 'Cart' button");

        Assert.assertTrue(cartPage.cartItemsSection.isDisplayed(), "Cart page is not displayed");
        test.pass("Verified cart page is displayed");

        cartPage.clickProceedToCheckout();
        test.pass("Clicked 'Proceed To Checkout'");

        test.info("Waiting for checkout page to load...");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(checkoutPage.deliveryName));
            test.info("Checkout page loaded successfully.");
        } catch (Exception e) {
            test.fail("Checkout page did not load or element not found: " + e.getMessage());
            Assert.fail("Checkout page did not load in time.");
        }

        String expectedFullName = "Mr. " + user.getFirstName() + " " + user.getLastName();
        String expectedCityStateZip = user.getCity() + " " + user.getState() + " " + user.getZipcode();

        Assert.assertTrue(checkoutPage.deliveryName.getText().contains(expectedFullName), "Delivery name mismatch");
        Assert.assertTrue(checkoutPage.deliveryAddress.getText().contains(user.getAddress()), "Delivery address mismatch");
        Assert.assertTrue(checkoutPage.deliveryCityStateZip.getText().contains(expectedCityStateZip), "Delivery city/state/zip mismatch");
        Assert.assertTrue(checkoutPage.deliveryPhone.getText().contains(user.getMobileNumber()), "Delivery phone mismatch");
        test.pass("Verified delivery address is correct");

        Assert.assertTrue(checkoutPage.billingName.getText().contains(expectedFullName), "Billing name mismatch");
        Assert.assertTrue(checkoutPage.billingAddress.getText().contains(user.getAddress()), "Billing address mismatch");
        Assert.assertTrue(checkoutPage.billingCityStateZip.getText().contains(expectedCityStateZip), "Billing city/state/zip mismatch");
        Assert.assertTrue(checkoutPage.billingPhone.getText().contains(user.getMobileNumber()), "Billing phone mismatch");
        test.pass("Verified billing address is correct");

        homePage.clickDeleteAccount();
        test.pass("Clicked 'Delete Account'");

        Assert.assertTrue(accountDeletedPage.accountDeletedText.isDisplayed(), "'ACCOUNT DELETED!' text not visible");
        test.pass("Verified 'ACCOUNT DELETED!' is visible");
        accountDeletedPage.clickContinue();

        test.pass("Test Case Finished Successfully!");
    }
}