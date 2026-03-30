package org.sstelmaj.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class InventoryPage {

    public static final Target ADD_BACKPACK_TO_CART = Target.the("add Sauce Labs Backpack to cart")
            .locatedBy("[data-test='add-to-cart-sauce-labs-backpack']");

    public static final Target ADD_BIKE_LIGHT_TO_CART = Target.the("add Sauce Labs Bike Light to cart")
            .locatedBy("[data-test='add-to-cart-sauce-labs-bike-light']");

    public static final Target SHOPPING_CART_LINK = Target.the("shopping cart link")
            .locatedBy("[data-test='shopping-cart-link']");

    private InventoryPage() {
    }
}
