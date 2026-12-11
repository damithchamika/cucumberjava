package com.Agorial.automation.seleniumpages;

import com.Algorial.automation.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage extends BasePage {
    private final By quantity = By.id("quantity");
    private final By quantityDropdown = By.cssSelector("#quantity + .a-button-dropdown");
    private final By addToCartButton = By.id("add-to-cart-button");

    public void selectQuantity(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By option = By.xpath("//a[starts-with(@id, 'quantity_') and @role='option' and normalize-space(.)='"
                + count + "']");
        wait.until(ExpectedConditions.elementToBeClickable(quantityDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
        wait.until(ExpectedConditions.attributeToBe(quantity, "value", Integer.toString(count)));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(option));
    }

    public void addToCart() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(addToCartButton))
                .click();
    }
}
