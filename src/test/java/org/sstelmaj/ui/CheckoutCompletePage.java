package org.sstelmaj.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class CheckoutCompletePage {

    public static final Target CONFIRMATION_HEADER = Target.the("order confirmation message")
            .locatedBy("[data-test='complete-header']");

    private CheckoutCompletePage() {
    }
}
