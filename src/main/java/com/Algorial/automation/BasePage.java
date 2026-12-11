
package com.Algorial.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasePage {

    public static WebDriver driver;

    public BasePage() {
        if (driver == null) {
            driver = new ChromeDriver();
        }
    }
}
