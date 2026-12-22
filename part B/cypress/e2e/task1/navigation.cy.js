describe('Task 1 - Navigation Tests (SauceDemo)', () => {
  beforeEach(() => {
    cy.visit('https://www.saucedemo.com');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();
  });

  it('Navigation Test 1: Click cart link and verify Your Cart page opens', () => {
    cy.get('.shopping_cart_link').click();
    cy.url().should('include', '/cart.html');
    cy.get('.title').should('have.text', 'Your Cart');
  });

  it('Navigation Test 2: Visit 2 different pages in sequence and verify headings', () => {
    cy.get('#item_4_title_link').click();
    cy.url().should('include', '/inventory-item.html');
    cy.get('.inventory_details_name').should('be.visible').and('have.text', 'Sauce Labs Backpack');

    cy.get('.shopping_cart_link').click();
    cy.url().should('include', '/cart.html');
    cy.get('.title').should('be.visible').and('have.text', 'Your Cart');
  });

});


