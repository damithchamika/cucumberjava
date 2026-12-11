package com.Agorial.automation.seleniumpages;

import com.Algorial.automation.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {
    private final By cartLink = By.id("nav-cart");

    public int getQuantityForProduct(String asin) {
        if (asin == null || !asin.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("The selected search result has an invalid ASIN.");
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        By cartItem = By.cssSelector("[data-itemtype='active'][data-asin='" + asin + "']");
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
        return Integer.parseInt(item.getAttribute("data-quantity"));
    }
}
