# SauceDemo BDD Automation (Java + Selenium + Cucumber)

A beginner-friendly test automation project using **Java 21**, **Selenium 4**, **Cucumber 7**, **JUnit 5**, and **Maven** against [saucedemo.com](https://www.saucedemo.com).

## How to Run

```bash
# Run all tests (opens Chrome by default)
mvn test

# Run headless (no browser window — best for CI / servers)
mvn test -Dheadless=true

# Run only @smoke tests
mvn test -Dheadless=true -Dcucumber.filter.tags="@smoke"

# Run with Firefox instead of Chrome
mvn test -Dbrowser=firefox -Dheadless=true
```

## Reports

After running `mvn test`, open:
- HTML report: `target/cucumber-reports/report.html`
- JSON report: `target/cucumber-reports/report.json`

## Project Structure

- `pom.xml` — Maven dependencies (Selenium, Cucumber, JUnit 5)
- `src/test/resources/config.properties` — URL, browser, headless flag, wait timeout
- `src/test/resources/junit-platform.properties` — Cucumber report plugins
- `src/test/resources/features/` — Plain-English Gherkin test scenarios
- `src/test/java/com/saucedemo/pages/` — Page Object Model classes (locators + page actions)
- `src/test/java/com/saucedemo/stepdefs/` — Glue code linking Gherkin steps to Page Objects
- `src/test/java/com/saucedemo/hooks/Hooks.java` — Opens browser before & closes after each scenario (captures screenshot on failure)
- `src/test/java/com/saucedemo/utils/` — `ConfigReader` and `DriverManager`
- `src/test/java/com/saucedemo/runner/TestRunner.java` — Entry point run by Maven
