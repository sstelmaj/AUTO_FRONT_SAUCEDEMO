package org.sstelmaj.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.sstelmaj.ui.CheckoutStepOnePage;

public class FillCheckoutInformation implements Task {

    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public FillCheckoutInformation(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    @Override
    @Step("{0} fills the checkout information")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstName).into(CheckoutStepOnePage.FIRST_NAME_FIELD),
                Enter.theValue(lastName).into(CheckoutStepOnePage.LAST_NAME_FIELD),
                Enter.theValue(postalCode).into(CheckoutStepOnePage.POSTAL_CODE_FIELD),
                Click.on(CheckoutStepOnePage.CONTINUE_BUTTON)
        );
    }

    public static FillCheckoutInformation with(String firstName, String lastName, String postalCode) {
        return Tasks.instrumented(FillCheckoutInformation.class, firstName, lastName, postalCode);
    }
}
