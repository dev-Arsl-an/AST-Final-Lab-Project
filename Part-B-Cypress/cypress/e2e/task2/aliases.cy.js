
describe("Task 2 - Alias Practice", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("Alias Test - Save and reuse username element", () => {

    cy.get('[data-test="username"]')
      .as("usernameInput");

    cy.get("@usernameInput")
      .should("be.visible");

    cy.get("@usernameInput")
      .type("standard_user");

    cy.get("@usernameInput")
      .should("have.value", "standard_user");

    cy.get("@usernameInput")
      .clear();

    cy.get("@usernameInput")
      .should("have.value", "");

  });

});
