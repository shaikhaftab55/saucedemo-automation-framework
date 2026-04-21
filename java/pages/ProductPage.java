package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    // Locator for first product "Add to cart" button
    By firstProductAddBtn = By.id("add-to-cart-sauce-labs-backpack");

   

    // Constructor to initialize driver
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Add first product to cart
    public void addProductToCart() {
        driver.findElement(firstProductAddBtn).click();
    }
   
}