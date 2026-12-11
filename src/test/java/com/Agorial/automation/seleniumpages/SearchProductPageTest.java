package com.Agorial.automation.seleniumpages;

import com.Algorial.automation.BasePage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.lang.reflect.Proxy;
import java.util.Collections;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class SearchProductPageTest {
    private SearchProductPage page;
    private boolean verificationVisible;

    @Before
    public void setUp() {
        WebElement visibleElement = WebElement.class.cast(Proxy.newProxyInstance(
                WebElement.class.getClassLoader(), new Class<?>[]{WebElement.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("isDisplayed")) {
                        return true;
                    }
                    throw new UnsupportedOperationException(method.getName());
                }));
        By verificationPage = By.xpath("//*[contains(text(), 'Check the box to continue.')]"
                + " | //form[contains(@action, '/errors/validateCaptcha')]");
        BasePage.driver = WebDriver.class.cast(Proxy.newProxyInstance(
                WebDriver.class.getClassLoader(), new Class<?>[]{WebDriver.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("findElements")) {
                        if (args[0].equals(verificationPage)) {
                            return verificationVisible ? Collections.singletonList(visibleElement) : Collections.emptyList();
                        }
                        if (args[0].equals(By.id("productTitle"))) {
                            return verificationVisible ? Collections.emptyList() : Collections.singletonList(visibleElement);
                        }
                    }
                    throw new UnsupportedOperationException(method.getName());
                }));
        page = new SearchProductPage();
    }

    @After
    public void tearDown() {
        BasePage.driver = null;
    }

    @Test
    public void continuesWhenTheProductPageIsVisible() {
        page.verifyProductPageAccessible();
    }

    @Test
    public void failsClearlyWhenVerificationIsVisible() {
        verificationVisible = true;
        IllegalStateException error = assertThrows(IllegalStateException.class, page::verifyProductPageAccessible);
        assertTrue(error.getMessage().contains("requires human verification"));
    }
}
