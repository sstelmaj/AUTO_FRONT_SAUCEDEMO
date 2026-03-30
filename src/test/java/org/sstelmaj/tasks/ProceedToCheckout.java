package org.sstelmaj.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.sstelmaj.ui.CartPage;

public class ProceedToCheckout implements Task {

    @Override
    @Step("{0} proceeds to checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CartPage.CHECKOUT_BUTTON));
    }

    public static ProceedToCheckout fromCart() {
        return Tasks.instrumented(ProceedToCheckout.class);
    }
}
