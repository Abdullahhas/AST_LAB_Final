package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {
    private Cart cart;
    private Exception caughtException;

    @Given("the customer has an empty cart")
    public void the_customer_has_an_empty_cart() {
        cart = new Cart();
        caughtException = null;
    }

    @When("the customer adds {int} of {string} to the cart")
    public void the_customer_adds_of_to_the_cart(int quantity, String item) {
        cart.addItem(item, quantity);
    }

    @When("the customer tries to add {int} of {string} to the cart")
    public void the_customer_tries_to_add_of_to_the_cart(int quantity, String item) {
        try {
            cart.addItem(item, quantity);
        } catch (Exception e) {
            caughtException = e;
        }
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String item) {
        cart.removeItem(item);
    }

    @Then("the cart should contain {int} of {string}")
    public void the_cart_should_contain_of(int expectedQty, String item) {
        assertEquals(expectedQty, cart.getQuantity(item));
    }

    @Then("the cart subtotal should be {double}")
    public void the_cart_subtotal_should_be(double expectedSubtotal) {
        assertEquals(expectedSubtotal, cart.getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {double}")
    public void the_shipping_cost_should_be(double expectedShipping) {
        assertEquals(expectedShipping, cart.getShipping(), 0.001);
    }

    @Then("the final total should be {double}")
    public void the_final_total_should_be(double expectedTotal) {
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @Then("the cart should reject the action with error {string}")
    public void the_cart_should_reject_the_action_with_error(String expectedMessage) {
        assertNotNull(caughtException, "Expected an exception to be thrown, but none occurred");
        assertEquals(expectedMessage, caughtException.getMessage());
    }

    @Then("the cart should remain empty")
    public void the_cart_should_remain_empty() {
        assertTrue(cart.isEmpty());
    }

    @Then("{string} must not appear in the cart")
    public void must_not_appear_in_the_cart(String item) {
        assertFalse(cart.containsItem(item));
    }
}