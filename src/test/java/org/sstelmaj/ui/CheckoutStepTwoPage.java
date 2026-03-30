package org.sstelmaj.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class CheckoutStepTwoPage {

    public static final Target FINISH_BUTTON = Target.the("finish button")
            .locatedBy("[data-test='finish']");

    private CheckoutStepTwoPage() {
    }
}
