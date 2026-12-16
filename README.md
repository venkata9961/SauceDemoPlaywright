# SauceDemo Playwright Java Framework

UI automation framework for https://www.saucedemo.com built with
**Playwright for Java**, **TestNG**, **Maven**, the **Page Object Model** and **Extent Reports**.

## Tech stack
- Java 17, Maven
- Playwright for Java
- TestNG
- Extent Reports

## Project structure
- `base/` browser setup (`DriverFactory`) and test lifecycle (`BaseTest`)
- `pages/` page objects: Login, Products, Cart, Checkout
- `tests/` test classes (10 scenarios plus a sorting test)
- `listeners/` TestNG listener for screenshots and reporting
- `config/` and `resources/config.properties` settings

## Test scenarios
Successful login, invalid username, invalid password, empty username,
empty password, locked-out user, product list, add to cart,
remove from cart, complete checkout.

## Prerequisites
JDK 17+, Maven 3.8+

## Setup
```bash
mvn compile exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
```

## Run
```bash
mvn clean test
mvn clean test -Dheadless=true
mvn test -Dbrowser=firefox
mvn test -Dtest=LoginTests
```

## Reports and artifacts
- HTML report: `target/extent-report/index.html`
- Screenshots (failures): `target/screenshots/`
- Playwright traces (failures): `target/traces/`
  Open with `mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace <file>.zip"`

## Configuration
Edit `src/test/resources/config.properties` (browser, headless, timeouts)
or override on the command line with `-Dkey=value`.