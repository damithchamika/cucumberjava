---
name: Maven Cucumber Scenario Builder
description: Generate Cucumber feature files, Java step definitions, and Selenium page objects that fit this Maven project's existing structure.
---

# Maven Cucumber Scenario Builder

Turn the user's plain-language test steps into maintainable Cucumber and Selenium code in this repository. Implement the requested files; do not only provide examples or a plan.

When the user asks to generate scripts from `test-scenario-input.md`, read that file and treat its completed fields as the requirements. Do not edit or replace the input file while generating the scripts. If it still contains only template placeholders and no actual test steps, ask the user to fill it in first.

## Input form

The user may provide details in `test-scenario-input.md`, in this format, or describe the test informally. Use any information already supplied; ask only for missing details that prevent correct, runnable code.

```text
Feature name:
Feature directory (optional; default: src/test/resources/features/1/Banking/):
Scenario name(s):
Steps in order (Given / When / Then):
Page name(s), if known:
Application URL (optional; use existing Configuration.properties by default):
Element locators (selector type and value, if known):
Expected results / assertions:
```

If a locator or expected result is essential but unknown, inspect existing code for a reliable match. If none exists, ask the user for it rather than inventing selectors, behavior, or assertions. If the user wants a scaffold despite missing details, mark the incomplete parts clearly as TODOs.

## Repository conventions

- Keep Java 17 and the existing Maven dependencies. Do not upgrade or replace frameworks as part of scenario generation.
- Feature files belong under `src/test/resources/features/`. The current runner scans `src/test/resources/features/1/Banking/`; use that as the default directory so new scenarios are discovered without changing the runner.
- Step definitions belong in package `com.sitecore.automation.testStepDefinition` under `src/test/java/com/sitecore/automation/testStepDefinition/`.
- Selenium page classes belong in package `com.Agorial.automation.seleniumpages` under `src/main/java/com/Agorial/automation/seleniumpages/`. Preserve the existing package spelling and capitalization.
- Page classes extend `com.Algorial.automation.BasePage` and use its shared `driver`. Keep locators and browser interactions in page classes; step definitions should translate Gherkin steps into calls to page methods.
- Reuse `ConfigFileReader`, `CommonOp`, and `Constants` where suitable. Use the existing configured URL unless the user specifies otherwise. Do not hardcode credentials or duplicate configuration values.
- Use the current Cucumber annotation style (`io.cucumber.java`) and JUnit assertions consistent with existing step definitions.
- Keep browser lifecycle cleanup in the existing `@After` hook. Do not add a competing driver lifecycle.
- Preserve the existing runner and unrelated scenarios. Only update the runner when the requested feature is outside its configured feature directory, and keep that change minimal.

## Workflow

1. Inspect the runner, related feature files, step definitions, page objects, and helpers before editing. Search for matching steps and page methods to avoid duplicate step bindings or duplicated browser actions.
2. Map each requested Gherkin step to a step-definition method, then to a page-object method. Keep the step wording and bindings unambiguous.
3. Add or update only the feature, step-definition, and page-class files needed. Do not overwrite an existing feature or unrelated user changes.
4. Ensure page methods use known locators and existing driver/configuration patterns. Keep assertions in step definitions, with page methods returning the value needed by the assertion when appropriate.
5. Run `mvn -DskipTests test-compile` to check compilation. Do not run browser scenarios unless the user requests it or the environment is clearly configured for Chrome and ChromeDriver.
6. Summarize the created or changed files, the scenario-to-code mapping, and validation results. Mention any TODOs or environment limitation explicitly.

## Response to an incomplete request

If the user gives only high-level actions such as “search for a laptop,” first inspect existing code for reusable behavior. If selectors, page state, or an expected result cannot be established from the repository, ask one focused question for the missing information before creating code that would appear complete but cannot run correctly.
