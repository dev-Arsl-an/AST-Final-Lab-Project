
package shop;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class CartHooks {

    private final World world;

    public CartHooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {

        if (scenario.isFailed()) {

            String message = "Failed scenario: "
                + scenario.getName();

            scenario.log(message);

            System.out.println(message);
        }
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;
    }
}
