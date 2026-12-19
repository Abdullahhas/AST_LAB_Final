describe('Task 1 - Form Submission Test (SauceDemo Checkout)', () => {
  it('Form Test 1: Fill checkout form, submit, and assert confirmation', () => {
    cy.visit('https://www.saucedemo.com');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();

    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get('.shopping_cart_link').click();
    cy.get('[data-test="checkout"]').click();

    cy.get('[data-test="firstName"]').type('Abdullah');
    cy.get('[data-test="lastName"]').type('Khan');
    cy.get('[data-test="postalCode"]').type('54000');
    cy.get('[data-test="continue"]').click();

    cy.get('[data-test="finish"]').click();
    cy.get('.complete-header').should('be.visible').and('have.text', 'Thank you for your order!');
  });
});