
package shop;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.*;

public class DiscountSteps {

    private final World world;

    public DiscountSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public double money(String value) {
        return Double.parseDouble(value.substring(1));
    }

    @When("the customer chooses discount {string}")
    public void chooseDiscount(String code) {

        world.caughtException = null;

        if ("NONE".equals(code)) {
            return;
        }

        try {
            world.cart.applyDiscount(code);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @Then("the discount result should be {string}")
    public void verifyDiscountResult(String expected) {

        if ("No error".equals(expected)) {

            assertNull(world.caughtException);

        } else {

            assertNotNull(world.caughtException);

            assertEquals(
                expected,
                world.caughtException.getMessage()
            );
        }
    }

    @Then("the discounted subtotal should be {money}")
    public void verifyDiscountedSubtotal(double expected) {

        assertEquals(
            expected,
            world.cart.getDiscountedSubtotal(),
            0.001
        );
    }

    @Then("the shipping charge should be {money}")
    public void verifyShippingCharge(double expected) {

        assertEquals(
            expected,
            world.cart.getShipping(),
            0.001
        );
    }
}
