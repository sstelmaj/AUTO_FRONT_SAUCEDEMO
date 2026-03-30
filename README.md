# SauceDemo E2E Purchase Automation

Automated end-to-end test for the complete purchase flow on [SauceDemo](https://www.saucedemo.com) using **Serenity BDD** with the **Screenplay** pattern.

## Tech Stack

| Technology       | Version |
|------------------|---------|
| Java             | 17      |
| Gradle           | 9.0     |
| Serenity BDD     | 5.3.3   |
| Cucumber         | 7.34.2  |
| JUnit 5 Platform | 1.11.4  |
| ChromeDriver     | Managed by Serenity |

## Prerequisites

- **JDK 17** or higher installed and configured in `JAVA_HOME`
- **Google Chrome** browser installed
- **Git** for cloning the repository

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/AUTO_FRONT_SAUCEDEMO.git
cd AUTO_FRONT_SAUCEDEMO
```

### 2. Verify Java version

```bash
java -version
```

Ensure the output shows Java 17+.

### 3. Run the tests

**Windows:**

```bash
.\gradlew.bat clean test aggregate
```

**Linux / macOS:**

```bash
./gradlew clean test aggregate
```

### 4. View the Serenity report

After execution, the Serenity report is generated at:

```
target/site/serenity/index.html
```

Open it in a browser to view the detailed test execution report with screenshots.

## Project Structure

```
src/test/
├── java/org/sstelmaj/
│   ├── hooks/                → Browser setup tasks (OpenBrowser)
│   ├── questions/            → Screenplay Questions (ConfirmationMessage)
│   ├── runners/              → Cucumber JUnit 5 Runners (PurchaseRunner)
│   ├── stepdefinitions/      → Cucumber glue (PurchaseStepDefinitions)
│   │   └── hooks/            → Cucumber lifecycle hooks (Hook)
│   ├── tasks/                → Screenplay Tasks (Login, AddProductsToCart, etc.)
│   ├── ui/                   → Page element locators (LoginPage, InventoryPage, etc.)
│   └── util/                 → Test data constants (TestData)
└── resources/
    ├── features/             → Gherkin feature files (purchase.feature)
    ├── logback-test.xml      → Logging configuration
    └── serenity.conf         → Serenity/WebDriver configuration
```

## Test Scenario

The automated test covers the following E2E purchase flow:

1. Navigate to the SauceDemo login page
2. Log in with `standard_user` / `secret_sauce`
3. Add two products to the cart (Sauce Labs Backpack and Sauce Labs Bike Light)
4. Navigate to the shopping cart
5. Proceed to checkout
6. Fill out the checkout form (first name, last name, postal code)
7. Complete the purchase
8. Verify the confirmation message: **THANK YOU FOR YOUR ORDER**

## Configuration

Browser and Serenity settings are in `src/test/resources/serenity.conf`.

To run in headless mode, change:

```hocon
headless.mode = true
```

## Conventional Commits History

The development followed atomic commits:

| Commit Message | Files |
|---|---|
| `feat: add gherkin feature for purchase flow` | `purchase.feature` |
| `feat: add UI target definitions for all pages` | `LoginPage`, `InventoryPage`, `CartPage`, `CheckoutStepOnePage`, `CheckoutStepTwoPage`, `CheckoutCompletePage` |
| `feat: add screenplay tasks for purchase actions` | `Login`, `AddProductsToCart`, `NavigateToCart`, `ProceedToCheckout`, `FillCheckoutInformation`, `CompletePurchase` |
| `feat: add confirmation message question` | `ConfirmationMessage` |
| `feat: add step definitions and cucumber runner` | `PurchaseStepDefinitions`, `PurchaseRunner` |
| `chore: configure test data and serenity settings` | `TestData`, `serenity.conf` |
| `docs: add README and conclusions documentation` | `README.md`, `conclusions.md` |
