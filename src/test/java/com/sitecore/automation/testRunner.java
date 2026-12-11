package com.sitecore.automation;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)

@CucumberOptions(features = "src/test/resources/features/1/Banking/addLaptopToCart.feature",
        glue = {"com.sitecore.automation.testStepDefinition"}
        , plugin = {"pretty", "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"}, monochrome = true)


public class testRunner {
}
