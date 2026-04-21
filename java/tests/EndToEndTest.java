package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;

public class EndToEndTest extends BaseTest {

    @Test
    public void completeFlowTest() {

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Perform login
        loginPage.login("standard_user", "secret_sauce");

        // Verify login successful
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Login failed!");

        // Create ProductPage object
        ProductPage productPage = new ProductPage(driver);

        // Add product to cart
        productPage.addProductToCart();

        // Create CartPage object
        CartPage cartPage = new CartPage(driver);

        // Go to cart
        cartPage.goToCart();

        // Verify cart page opened
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"),
                "Cart page not opened!");

          // Click checkout
        cartPage.clickCheckout();

        // Verify checkout page opened
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"),
                "Checkout page not opened!");

        // Create CheckoutPage object
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Enter user details
        checkoutPage.enterDetails("Aftab", "Shaikh", "413517");

         // Click Continue
        checkoutPage.clickContinue();

        // Click Finish (with wait inside)
        checkoutPage.clickFinish();

        // Final validation
        Assert.assertTrue(driver.getPageSource().contains("Thank you for your order"),
                "Order not completed!");
   }
}