package org.sstelmaj.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class CheckoutStepOnePage {

    public static final Target FIRST_NAME_FIELD = Target.the("first name field")
            .locatedBy("[data-test='firstName']");

    public static final Target LAST_NAME_FIELD = Target.the("last name field")
            .locatedBy("[data-test='lastName']");

    public static final Target POSTAL_CODE_FIELD = Target.the("postal code field")
            .locatedBy("[data-test='postalCode']");

    public static final Target CONTINUE_BUTTON = Target.the("continue button")
            .locatedBy("[data-test='continue']");

    private CheckoutStepOnePage() {
    }
}
