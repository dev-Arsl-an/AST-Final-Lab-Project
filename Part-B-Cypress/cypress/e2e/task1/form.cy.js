
describe("Task 1 - Form Submission Test", () => {

  it("Form Test 1 - Complete checkout form successfully", () => {
    cy.visit("/");

    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]')
      .click();

    cy.get(".shopping_cart_link").click();

    cy.get('[data-test="checkout"]').click();

    cy.get('[data-test="title"]')
      .should("have.text", "Checkout: Your Information");

    cy.get('[data-test="firstName"]').type("Test");
    cy.get('[data-test="lastName"]').type("Customer");
    cy.get('[data-test="postalCode"]').type("54000");

    cy.get('[data-test="continue"]').click();

    cy.get('[data-test="title"]')
      .should("have.text", "Checkout: Overview");

    cy.get('[data-test="finish"]').click();

    cy.get('[data-test="complete-header"]')
      .should("be.visible")
      .and("have.text", "Thank you for your order!");
  });

});
