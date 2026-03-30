package org.sstelmaj.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.sstelmaj.ui.CheckoutCompletePage;

public final class ConfirmationMessage {

    public static Question<String> displayed() {
        return Text.of(CheckoutCompletePage.CONFIRMATION_HEADER);
    }

    private ConfirmationMessage() {
    }
}
