package org.sstelmaj.ui;

import net.serenitybdd.screenplay.targets.Target;

public final class LoginPage {

    public static final Target USERNAME_FIELD = Target.the("username field")
            .locatedBy("[data-test='username']");

    public static final Target PASSWORD_FIELD = Target.the("password field")
            .locatedBy("[data-test='password']");

    public static final Target LOGIN_BUTTON = Target.the("login button")
            .locatedBy("[data-test='login-button']");

    private LoginPage() {
    }
}
