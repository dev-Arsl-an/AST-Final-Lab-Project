
package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("an empty cart")
    public void anEmptyCart() {
        assertNotNull(world.cart);
        assertEquals(0.0, world.cart.getTotal(), 0.001);
    }

    @When("the customer adds {int} of {string}")
    public void theCustomerAdds(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("the customer tries to add {int} of {string}")
    public void theCustomerTriesToAdd(int quantity, String item) {

        world.caughtException = null;

        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String item) {
        world.cart.removeItem(item);
    }

    @Then("the quantity of {string} should be {int}")
    public void theQuantityShouldBe(String item, int expected) {
        assertEquals(expected, world.cart.getQuantity(item));
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String item) {
        assertTrue(world.cart.containsItem(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        assertFalse(world.cart.containsItem(item));
    }

    @Then("the subtotal should be {double}")
    public void theSubtotalShouldBe(double expected) {
        assertEquals(
            expected, world.cart.getSubtotal(), 0.001
        );
    }

    @Then("the shipping should be {double}")
    public void theShippingShouldBe(double expected) {
        assertEquals(
            expected, world.cart.getShipping(), 0.001
        );
    }

    @Then("the total should be {double}")
    public void theTotalShouldBe(double expected) {
        assertEquals(
            expected, world.cart.getTotal(), 0.001
        );
    }

    @Then("the error message should be {string}")
    public void theErrorMessageShouldBe(String expected) {

        assertNotNull(
            world.caughtException,
            "Expected an exception"
        );

        assertEquals(
            expected,
            world.caughtException.getMessage()
        );
    }

    @When("the customer adds these items")
    public void theCustomerAddsTheseItems(DataTable table) {

        List<Map<String, String>> rows =
            table.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {

            String item = row.get("item");

            int quantity =
                Integer.parseInt(row.get("quantity"));

            world.cart.addItem(item, quantity);
        }
    }

    @Given("a cart containing {int} pens, {int} notebooks, {int} backpacks and {int} headphones")
    public void prepareCart(
        int pens,
        int notebooks,
        int backpacks,
        int headphones
    ) {
        addIfPositive("Pen", pens);
        addIfPositive("Notebook", notebooks);
        addIfPositive("Backpack", backpacks);
        addIfPositive("Headphones", headphones);
    }

    private void addIfPositive(String item, int quantity) {
        if (quantity > 0) {
            world.cart.addItem(item, quantity);
        }
    }
}
