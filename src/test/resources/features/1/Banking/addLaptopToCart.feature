@addLaptopToCart
Feature: Add a search result to the cart

  Scenario: Add two of the second laptop search result to the cart
    Given user navigates to the website amazon
    When type "laptop" in the search textbox
    And click on search button
    And select the second search result
    And the selected product page is available without verification
    And change the product quantity to 2
    And add the product to the cart
    Then the cart contains 2 units of the selected product
