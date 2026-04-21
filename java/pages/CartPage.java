package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    // Locator for cart icon
    By cartIcon = By.className("shopping_cart_link");
    
    // Locator for checkout button
    By checkoutBtn = By.id("checkout");

    // Constructor to initialize driver
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click on cart icon
    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
    
    // Click on checkout button
    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}