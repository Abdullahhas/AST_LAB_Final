package shop;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Scenario;

public class HooksAndTypes {
    private final CartWorld world;

    public HooksAndTypes(CartWorld world) {
        this.world = world;
    }

    @ParameterType("\\$([0-9]+(?:\\.[0-9]{1,2})?)")
    public Double money(String amount) {
        return Double.parseDouble(amount);
    }

    @Before
    public void setUp() {
        world.reset();
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            String msg = "Step failed in scenario: " + scenario.getName();
            System.out.println(msg);
            scenario.log(msg);
        }
    }
}