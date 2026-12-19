describe('Task 2 - Assertions, Aliases, Custom Commands & beforeEach', () => {
  // beforeEach Hook: Runs before every test so we don't repeat cy.visit()
  beforeEach(() => {
    cy.visit('https://www.saucedemo.com');
  });

  // 1. Assertion Practice (3 different assertion types on different elements)
  it('Assertion 1: Verify login button is visible (be.visible)', () => {
    cy.get('#login-button').should('be.visible');
  });

  it('Assertion 2: Verify login page logo text (have.text)', () => {
    cy.get('.login_logo').should('have.text', 'Swag Labs');
  });

  it('Assertion 3: Verify username input placeholder attribute (have.attr)', () => {
    cy.get('#user-name').should('have.attr', 'placeholder', 'Username');
  });

  // 2. Negative Assertion
  it('Negative Assertion: Error message should not exist before login attempt', () => {
    cy.get('[data-test="error"]').should('not.exist');
  });

  // 3. Alias Practice + 4. Custom Command
  it('Alias & Custom Command: Save username input as alias and log in', () => {
    cy.get('#user-name').as('usernameField');
    cy.get('@usernameField').should('be.visible').and('have.value', '');

    // Using custom command from cypress/support/commands.js
    cy.login('standard_user', 'secret_sauce');
    cy.url().should('include', '/inventory.html');
    cy.get('.title').should('have.text', 'Products');
  });
});