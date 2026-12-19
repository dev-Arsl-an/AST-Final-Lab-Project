# Shopping Cart — Cucumber BDD Testing

## Project Overview

This project demonstrates Behaviour-Driven Development (BDD) using Cucumber and Java for a shopping cart system.

It was developed as Part A of the Automated Software Testing final lab project.

## Technologies

- Java 17+
- Maven
- Cucumber 7
- JUnit 5
- Gherkin
- PicoContainer

## System Under Test

The shopping cart supports adding and removing products, quantity validation, subtotal calculation, discount codes and shipping charges.

| Product | Price |
|---|---:|
| Pen | $2 |
| Notebook | $5 |
| Backpack | $40 |
| Headphones | $60 |

## Task 1 — Cucumber Basics

- Gherkin feature files
- Java step definitions
- Cucumber Expressions
- Shopping cart implementation
- Positive and negative test scenarios
- JUnit assertions

## Task 2 — Intermediate Cucumber

- Background
- Scenario Outline with eight examples
- DataTable using asMaps()
- Custom money parameter type
- Before, After and AfterStep hooks
- Smoke, regression and negative tags
- HTML and JSON reporting
- Shared World class using PicoContainer
- Exception handling and validation

## Setup

Install Java 17 or above and Apache Maven.

Verify the installations:

```powershell
java -version
mvn -version
```

Navigate to the Part-A-Cucumber directory.

## Run All Tests

```powershell
mvn clean test
```

## Run Smoke Tests

```powershell
mvn test "-Dcucumber.filter.tags=@smoke"
```

## Run Regression Tests

```powershell
mvn test "-Dcucumber.filter.tags=@regression"
```

## Run Negative Tests

```powershell
mvn test "-Dcucumber.filter.tags=@negative"
```

## Exclude Negative Tests

```powershell
mvn test "-Dcucumber.filter.tags=not @negative"
```

## Reports

The reports are generated automatically after test execution.

- reports/cucumber-report.html
- reports/cucumber-report.json

Open the HTML report in any web browser to view the results.

## Expected Test Summary

| Test Group | Scenarios |
|---|---:|
| All tests | 20 |
| Smoke | 3 |
| Regression | 20 |
| Negative | 4 |
| Excluding negative tests | 16 |

## Screenshots

The screenshots directory contains evidence of undefined steps, successful test execution, tag-based execution and the generated HTML report.