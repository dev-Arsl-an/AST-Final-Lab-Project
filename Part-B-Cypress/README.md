# Cypress End-to-End Testing

## Project Overview

This project demonstrates end-to-end testing using Cypress as Part B of the Automated Software Testing final lab project.

## Website Under Test

SauceDemo: https://www.saucedemo.com/

SauceDemo is a practice e-commerce website that supports authentication, product navigation, shopping cart management and checkout.

## Technologies

- JavaScript
- Node.js
- npm
- Cypress 16.6.0
- Visual Studio Code
- Git and GitHub

## Task 1 — Functional Testing

| Test | Description |
|---|---|
| Login Test 1 | Valid username and password |
| Login Test 2 | Incorrect password |
| Login Test 3 | Empty credentials |
| Navigation Test 1 | Navigation through the menu |
| Navigation Test 2 | Navigation between two pages |
| Form Test 1 | Complete checkout form |

## Task 2 — Advanced Cypress Testing

| Exercise | Implementation |
|---|---|
| Visibility assertion | be.visible |
| Text assertion | have.text |
| Attribute assertion | have.attr |
| Negative assertion | not.exist |
| Alias | Reusable username element |
| Custom command | cy.login() |
| Hook | beforeEach() |

## Installation

Install Node.js and npm.

Navigate to the Part-B-Cypress directory and execute:

```bash
npm ci
npx cypress verify
```

## Run All Tests

```bash
npx cypress run
```

## Run Task 1

```bash
npx cypress run --spec "cypress/e2e/task1/*.cy.js"
```

## Run Task 2

```bash
npx cypress run --spec "cypress/e2e/task2/*.cy.js"
```

## Open Cypress Interactive Mode

```bash
npx cypress open
```

Select E2E Testing and choose a browser.

## Project Structure

- cypress/e2e/task1/ — Functional test cases
- cypress/e2e/task2/ — Advanced test cases
- cypress/support/commands.js — Custom commands
- cypress/support/e2e.js — Support configuration
- screenshots/ — Test execution evidence
- cypress.config.js — Cypress configuration

## Expected Test Summary

| Task | Tests |
|---|---:|
| Task 1 | 6 |
| Task 2 | 6 |
| Total | 12 |

## Challenges and Solutions

One difficulty I faced was navigating directly to the inventory page using the cy.visit() command. Cypress returned a 404 Not Found error when requesting the internal inventory URL. I solved this issue by navigating through the website's actual user interface after logging in. I verified each page using its URL and visible heading. This helped me understand the importance of testing real user navigation instead of directly requesting internal application URLs.

## Conclusion

This project demonstrates functional testing, assertions, reusable commands, aliases, hooks and end-to-end user workflows using Cypress.