package com.Agorial.automation.seleniumpages;

import com.Algorial.automation.BasePage;
import com.Algorial.automation.ConfigFileReader;
import com.Algorial.utils.CommonOp;
import com.Algorial.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class SearchProductPage extends BasePage {
    CommonOp commonOp = new CommonOp(driver);

    By searchTextBox = By.xpath("//input[@id='twotabsearchtextbox']");
    By searchButton = By.xpath("//*[@id='nav-search-submit-button']");
    By firstProduct = By.xpath("//div[@id='search']/div/div/div/span[3]/div[2]/div[2]/div/span/div/div/div/div/div[2]/div[2]/div/div/div/h2/a/span");
    By productPrice = By.xpath("//*[@id='corePrice_desktop']/div/table/tbody/tr/td[2]/span[1]");

    public void enterProduct(String productName) {
        commonOp.Sleep(Constants.WAITING_TIME_HIGH);

        WebElement search = driver.findElement(searchTextBox);
        search.sendKeys(productName);
    }

    public void clickSearch() {
        WebElement search = driver.findElement(searchButton);
        search.click();
    }

    public String clickSecondSearchResult() {
        By results = By.cssSelector("[data-component-type='s-search-result'][data-asin]:not([data-asin=''])");
        By productLink = By.xpath(".//a[h2]");
        List<WebElement> products = new WebDriverWait(driver, Duration.ofSeconds(10)).until(currentDriver -> {
            List<WebElement> visibleProducts = currentDriver.findElements(results).stream()
                    .filter(WebElement::isDisplayed)
                    .filter(result -> !result.findElements(productLink).isEmpty())
                    .collect(Collectors.toList());
            return visibleProducts.size() >= 2 ? visibleProducts : null;
        });
        WebElement secondProduct = products.get(1);
        String asin = secondProduct.getAttribute("data-asin");
        secondProduct.findElement(productLink).click();
        return asin;
    }

    public void verifyProductPageAccessible() {
        By productTitle = By.id("productTitle");
        By humanVerification = By.xpath("//*[contains(text(), 'Check the box to continue.')]"
                + " | //form[contains(@action, '/errors/validateCaptcha')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(currentDriver -> currentDriver.findElements(humanVerification).stream()
                    .anyMatch(WebElement::isDisplayed)
                    || currentDriver.findElements(productTitle).stream().anyMatch(WebElement::isDisplayed));
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    "Neither the product page nor a recognized Amazon verification page appeared within 15 seconds.", e);
        }
        if (driver.findElements(humanVerification).stream().anyMatch(WebElement::isDisplayed)) {
            throw new IllegalStateException("Amazon requires human verification; the automated test cannot continue.");
        }
    }

    public void clickFirstProduct() {
        commonOp.Sleep(Constants.WAITING_TIME_HIGH);
        WebElement product = driver.findElement(firstProduct);
        product.click();
    }

    public boolean assertPrice() {
        boolean priceCheck = false;
        commonOp.Sleep(Constants.WAITING_TIME_HIGH);
        WebElement price = driver.findElement(productPrice);
        System.out.println(price.getText().replace("$", ""));
        if (Double.parseDouble(price.getText().replace("$", "")) > 100) {
            priceCheck = true;
        }
        return priceCheck;
    }

}
