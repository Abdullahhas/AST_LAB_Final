# Part B – End-to-End (E2E) Testing with Cypress


# https://github.com/Abdullahhas/AST_LAB_Final

This project contains automated End-to-End (E2E) UI tests built with **Cypress** for the **SauceDemo** web application (`https://www.saucedemo.com`).

## Project Structure

```text
part B/
├── cypress/
│   ├── e2e/
│   │   ├── task1/
│   │   │   ├── login.cy.js        # Valid login, invalid password, empty fields
│   │   │   ├── navigation.cy.js   # Cart navigation & multi-page sequence
│   │   │   └── form.cy.js         # Checkout form submission
│   │   └── task2/
│   │       └── task2.cy.js        # Assertions, aliases, custom commands & beforeEach
│   ├── fixtures/
│   └── support/
│       ├── commands.js            # Custom Cypress commands (cy.login)
│       └── e2e.js
├── cypress.config.js
├── package.json
└── README.md
```

## Prerequisites

- **Node.js** (v16 or higher)
- **npm**

## Setup Instructions

1. Navigate to the `part B` directory:
   ```bash
   cd "part B"
   ```
2. Install project dependencies (including Cypress):
   ```bash
   npm install
   ```

## How to Run the Tests

### 1. Open Cypress Test Runner (Interactive Mode)
```bash
npx cypress open
```
Select **E2E Testing**, choose a browser, and click any spec file to run it visually.

### 2. Run All Tests (Headless Mode)
```bash
npx cypress run
```

### 3. Run Task 1 Tests Only
```bash
npx cypress run --spec "cypress/e2e/task1/*.cy.js"
```

### 4. Run Task 2 Tests Only
```bash
npx cypress run --spec "cypress/e2e/task2/*.cy.js"
```

## Task 1 – UI Test Suite (Functional Testing)
- **Login Test 1:** Valid credentials redirect to the inventory page.
- **Login Test 2:** Incorrect password displays an error message.
- **Login Test 3:** Empty fields display a validation error.
- **Navigation Test 1:** Clicking the cart link opens the cart page.
- **Navigation Test 2:** Navigating through two pages in sequence and verifying headings.
- **Form Test 1:** Completing the checkout form and asserting order confirmation.

## Task 2 – Assertions, Aliases & Custom Commands
- **Assertion Practice:** Uses three different assertion types (`be.visible`, `have.text`, and `have.attr`) on three distinct elements (`#login-button`, `.login_logo`, and `#user-name`).
- **Negative Assertion:** Verifies that the error banner (`[data-test="error"]`) does not exist before any login attempt using `should('not.exist')`.
- **Alias Practice:** Saves the username input as `@usernameField` with `.as()` and reuses it later in the same test.
- **Custom Command:** Defines a reusable `cy.login(username, password)` command in `cypress/support/commands.js` to avoid repeating login steps.
- **`beforeEach` Hook:** Navigates to the application once in `beforeEach()` before every test in `task2.cy.js`.

## Reflection: Challenge Faced and Solution
One challenge I faced during this lab was organizing the initial Cypress folder structure, since the `cypress/e2e/` directory did not appear automatically until a spec was created through the Cypress runner. In addition, repeating the login and page navigation steps across multiple tests made the code harder to read and maintain. I solved the structure issue by manually creating separate `cypress/e2e/task1/` and `cypress/e2e/task2/` folders to keep both tasks cleanly isolated. To eliminate repetition, I moved the page visit into a `beforeEach()` hook and implemented a reusable custom `cy.login()` command in `cypress/support/commands.js`. As a result, all tests became much cleaner, easier to debug, and passed reliably in headless mode.