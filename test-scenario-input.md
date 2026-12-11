# Test scenario input

Fill in this file, then ask Copilot:

> Generate the test scripts from `test-scenario-input.md` using the Maven Cucumber Scenario Builder agent.

Keep the steps in the order they should run. Add a separate scenario section for each scenario.

## Execution

- **Run mode:** Automation only, executed with Maven (`mvn test`)
- **Run command:** `mvn test -Dcucumber.filter.tags="@addLaptopToCart"`
- **Runner:** Reuse the existing Cucumber JUnit/TestNG runner in `src/test/java`
- **Browser mode:** Same as configured in `src/main/resources/Configuration.properties`
- **Automation-only behaviour:** Amazon may show a bot-check page ("I'm a human" checkbox / Continue) only when the site is opened by automation (Maven test run), not in a manual browser session. The test must handle this page when it appears and continue normally when it doesn't.

## Feature

- **Feature name:** Add a laptop to the cart
- **Feature file name:** addLaptopToCart.feature
- **Feature tag:** `@addLaptopToCart`
- **Scenario folder:** `src/test/resources/features/1/Banking/`
- **Application URL:** Use the URL from `src/main/resources/Configuration.properties`

## Scenario 1

- **Scenario name:** Add two of the second laptop search result to the cart
- **Purpose:** Verify that two units of the selected laptop can be added to the cart.
- **Steps:**
  1. Given the user opens the configured Amazon website
  2. When the user searches for "laptop"
  3. And the user selects the second item in the search results
  4. Then the user handles the "I'm a human" check if it appears (tick the checkbox and click Continue; skip if not shown)
  5. And the user changes the quantity to 2
  6. And the user clicks Add to Cart
  7. Then the cart should contain 2 units of the selected laptop
- **Expected result / assertion:** The cart contains 2 units of the selected laptop.
- **Test data:** Search term: `laptop`; result position: `2`; quantity: `2`
- **Known locators:** Reuse existing search locators where applicable; other locators are not yet provided.
- **Page class name:** Reuse existing page classes where appropriate; choose additional page classes as needed.
- **Conditional step handling:**
  - Step 4 is conditional: use a short explicit wait (e.g. 3–5 seconds) to check whether the bot-check page is displayed.
  - If it appears, tick the checkbox and click Continue, then proceed.
  - If it does not appear, continue to step 5 without failing.

## Additional scenarios

Copy the `Scenario 1` section above and update its number for each additional scenario.

## Notes

- Include enough detail to identify the page, controls, and expected outcome.
- Do not put real passwords, tokens, or other secrets in this file.
- Unknown locators may be discovered from existing project code; otherwise, the agent should ask instead of guessing.
- This file is input only. The generated feature, step-definition, and page-class code should go in the existing Maven source folders.
- Scenarios are validated only via Maven runs, so the generated code must not depend on manual interaction.