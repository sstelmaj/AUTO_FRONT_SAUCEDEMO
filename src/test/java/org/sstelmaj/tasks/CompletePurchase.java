package org.sstelmaj.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.sstelmaj.ui.CheckoutStepTwoPage;

public class CompletePurchase implements Task {

    @Override
    @Step("{0} completes the purchase")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CheckoutStepTwoPage.FINISH_BUTTON));
    }

    public static CompletePurchase onCheckoutOverview() {
        return Tasks.instrumented(CompletePurchase.class);
    }
}
