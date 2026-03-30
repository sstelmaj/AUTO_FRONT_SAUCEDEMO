package org.sstelmaj.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.sstelmaj.ui.InventoryPage;

public class AddProductsToCart implements Task {

    @Override
    @Step("{0} adds two products to the cart")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InventoryPage.ADD_BACKPACK_TO_CART),
                Click.on(InventoryPage.ADD_BIKE_LIGHT_TO_CART)
        );
    }

    public static AddProductsToCart fromInventory() {
        return Tasks.instrumented(AddProductsToCart.class);
    }
}
