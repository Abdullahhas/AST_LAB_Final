package shop;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {
    private final CartWorld world;

    public CartSteps(CartWorld world) {
        this.world = world;
    }

    @Given("the customer has an empty cart")
    public void the_customer_has_an_empty_cart() {
        world.reset();
    }

    @When("the customer adds {int} of {string} to the cart")
    public void the_customer_adds_of_to_the_cart(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("the customer tries to add {int} of {string} to the cart")
    public void the_customer_tries_to_add_of_to_the_cart(int quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
        } catch (Exception e) {
            world.caughtException = e;
        }
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String item) {
        world.cart.removeItem(item);
    }

    @Then("the cart should contain {int} of {string}")
    public void the_cart_should_contain_of(int expectedQty, String item) {
        assertEquals(expectedQty, world.cart.getQuantity(item));
    }

    @Then("the cart subtotal should be {double}")
    public void the_cart_subtotal_should_be(double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {double}")
    public void the_shipping_cost_should_be(double expectedShipping) {
        assertEquals(expectedShipping, world.cart.getShipping(), 0.001);
    }

    @Then("the final total should be {double}")
    public void the_final_total_should_be(double expectedTotal) {
        assertEquals(expectedTotal, world.cart.getTotal(), 0.001);
    }

    @Then("the cart should reject the action with error {string}")
    public void the_cart_should_reject_the_action_with_error(String expectedMessage) {
        assertNotNull(world.caughtException, "Expected an exception to be thrown, but none occurred");
        assertEquals(expectedMessage, world.caughtException.getMessage());
    }

    @Then("the cart should remain empty")
    public void the_cart_should_remain_empty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("{string} must not appear in the cart")
    public void must_not_appear_in_the_cart(String item) {
        assertFalse(world.cart.containsItem(item));
    }

    @When("the customer adds {int} of {string} and {int} of {string} and {int} of {string}")
    public void the_customer_adds_three_items(int q1, String item1, int q2, String item2, int q3, String item3) {
        if (q1 > 0) world.cart.addItem(item1, q1);
        if (q2 > 0) world.cart.addItem(item2, q2);
        if (q3 > 0) world.cart.addItem(item3, q3);
    }

    @When("the customer applies discount code {string}")
    public void the_customer_applies_discount_code(String code) {
        if ("NONE".equals(code)) {
            return;
        }
        try {
            world.cart.applyDiscountCode(code);
        } catch (Exception e) {
            world.caughtException = e;
        }
    }

    @Then("the outcome should be {string} with total {double}")
    public void the_outcome_should_be_with_total(String expectedStatus, double expectedTotal) {
        if ("OK".equals(expectedStatus)) {
            assertNull(world.caughtException, "Expected no error, but got: " + (world.caughtException != null ? world.caughtException.getMessage() : ""));
        } else {
            assertNotNull(world.caughtException, "Expected error: " + expectedStatus);
            assertEquals(expectedStatus, world.caughtException.getMessage());
        }
        assertEquals(expectedTotal, world.cart.getTotal(), 0.001);
    }

    @When("the customer adds the following items to the cart:")
    public void the_customer_adds_the_following_items_to_the_cart(DataTable table) {
        var rows = table.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.cart.addItem(item, quantity);
        }
    }

    @Then("the formatted subtotal should be {money}")
    public void the_formatted_subtotal_should_be(Double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.001);
    }

    @Then("the formatted total should be {money}")
    public void the_formatted_total_should_be(Double expectedTotal) {
        assertEquals(expectedTotal, world.cart.getTotal(), 0.001);
    }
}