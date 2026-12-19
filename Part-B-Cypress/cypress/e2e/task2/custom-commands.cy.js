
describe("Task 2 - Custom Command Practice", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("Custom Command Test - Login successfully", () => {

    cy.login("standard_user", "secret_sauce");

    cy.url().should("include", "/inventory.html");

    cy.get('[data-test="title"]')
      .should("be.visible")
      .and("have.text", "Products");

    cy.get('[data-test="error"]')
      .should("not.exist");

  });

});
