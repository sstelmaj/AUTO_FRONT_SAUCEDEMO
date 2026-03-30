package org.sstelmaj.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.sstelmaj.ui.InventoryPage;

public class NavigateToCart implements Task {

    @Override
    @Step("{0} navigates to the shopping cart")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(InventoryPage.SHOPPING_CART_LINK));
    }

    public static NavigateToCart fromInventory() {
        return Tasks.instrumented(NavigateToCart.class);
    }
}
