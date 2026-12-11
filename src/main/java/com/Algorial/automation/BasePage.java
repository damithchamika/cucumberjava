
package com.Algorial.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasePage {

    public static WebDriver driver;

    public BasePage() {
        if (driver == null) {
            if (System.getProperty("webdriver.chrome.driver") == null) {
                System.setProperty("webdriver.chrome.driver", new ConfigFileReader().getDriverPath());
            }
            driver = new ChromeDriver();
        }
    }
}
