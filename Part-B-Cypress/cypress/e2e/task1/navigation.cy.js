
describe("Task 1 - Navigation Tests", () => {

  it("Navigation Test 1 - Navigate through the menu", () => {
    cy.visit("/");

    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.get(".shopping_cart_link").click();

    cy.get('[data-test="title"]')
      .should("have.text", "Your Cart");

    cy.get("#react-burger-menu-btn").click();

    cy.get("#inventory_sidebar_link")
      .should("be.visible")
      .click();

    cy.url().should("include", "/inventory.html");

    cy.get('[data-test="title"]')
      .should("have.text", "Products");
  });

  it("Navigation Test 2 - Visit two different pages", () => {
    cy.visit("/");

    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    // Verify the Products page
    cy.url().should("include", "/inventory.html");

    cy.get('[data-test="title"]')
      .should("be.visible")
      .and("have.text", "Products");

    // Navigate to the Cart page
    cy.get(".shopping_cart_link").click();

    cy.url().should("include", "/cart.html");

    cy.get('[data-test="title"]')
      .should("be.visible")
      .and("have.text", "Your Cart");
  });

});
