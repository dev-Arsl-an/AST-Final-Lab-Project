
describe("Task 2 - Assertion Practice", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("Assertion Test 1 - Verify element visibility", () => {

    cy.get('[data-test="login-button"]')
      .should("be.visible");

  });

  it("Assertion Test 2 - Verify element text", () => {

    cy.login();

    cy.get('[data-test="title"]')
      .should("have.text", "Products");

  });

  it("Assertion Test 3 - Verify element attribute", () => {

    cy.get('[data-test="password"]')
      .should("have.attr", "type", "password");

  });

  it("Negative Assertion - Error message should not exist", () => {

    cy.get('[data-test="error"]')
      .should("not.exist");

  });

});
