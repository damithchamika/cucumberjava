package com.sitecore.automation.testStepDefinition;

import com.Agorial.automation.seleniumpages.LoginPage;
import com.Agorial.automation.seleniumpages.SearchProductPage;
import com.Agorial.automation.seleniumpages.ProductPage;
import com.Agorial.automation.seleniumpages.CartPage;
import com.Algorial.automation.BasePage;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class searchStepDefinition {
    LoginPage loginPage = new LoginPage();
    SearchProductPage searchProductPage = new SearchProductPage();
    ProductPage productPage = new ProductPage();
    CartPage cartPage = new CartPage();
    private String selectedProductAsin;

    @After
    public void closeBrowser() {
        if (BasePage.driver != null) {
            try {
                BasePage.driver.quit();
            } finally {
                BasePage.driver = null;
            }
        }
    }

    @Given("^user navigates to the website amazon$")
    public void user_navigates_to_the_website_amazon() throws Throwable {
        loginPage.launchChromeBrowser();
    }

    @Then("^type \"([^\"]*)\" in the search textbox$")
    public void type_in_the_search_textbox(String arg1) throws Throwable {
        searchProductPage.enterProduct(arg1);
    }

    @Then("^click on search button$")
    public void click_on_search_button() throws Throwable {
        searchProductPage.clickSearch();
    }

    @When("^select the second search result$")
    public void select_the_second_search_result() {
        selectedProductAsin = searchProductPage.clickSecondSearchResult();
    }

    @When("^the selected product page is available without verification$")
    public void the_selected_product_page_is_available_without_verification() {
        searchProductPage.verifyProductPageAccessible();
    }

    @When("^change the product quantity to (\\d+)$")
    public void change_the_product_quantity_to(int quantity) {
        productPage.selectQuantity(quantity);
    }

    @When("^add the product to the cart$")
    public void add_the_product_to_the_cart() {
        productPage.addToCart();
    }

    @Then("^the cart contains (\\d+) units of the selected product$")
    public void the_cart_contains_units_of_the_selected_product(int quantity) {
        Assert.assertEquals("Quantity of the selected product in the cart",
                quantity, cartPage.getQuantityForProduct(selectedProductAsin));
    }

    @Then("^click on first results$")
    public void click_on_first_results() throws Throwable {
        searchProductPage.clickFirstProduct();
    }

    @Then("^assert that the laptop price$")
    public void assert_that_the_laptop_price() throws Throwable {
        Assert.assertTrue("Product Price less than 100", searchProductPage.assertPrice());
    }

}
