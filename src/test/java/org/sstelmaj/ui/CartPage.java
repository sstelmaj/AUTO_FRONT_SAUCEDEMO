package org.sstelmaj.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class CartPage {

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button")
            .locatedBy("[data-test='checkout']");

    private CartPage() {
    }
}
