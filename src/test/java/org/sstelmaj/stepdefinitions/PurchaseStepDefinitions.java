package org.sstelmaj.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import org.sstelmaj.hooks.OpenBrowser;
import org.sstelmaj.questions.ConfirmationMessage;
import org.sstelmaj.tasks.AddProductsToCart;
import org.sstelmaj.tasks.CompletePurchase;
import org.sstelmaj.tasks.FillCheckoutInformation;
import org.sstelmaj.tasks.Login;
import org.sstelmaj.tasks.NavigateToCart;
import org.sstelmaj.tasks.ProceedToCheckout;
import org.sstelmaj.util.TestData;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsStringIgnoringCase;

public class PurchaseStepDefinitions {

    private Actor actor;

    @Given("the user is on the SauceDemo login page")
    public void theUserIsOnTheSauceDemoLoginPage() {
        actor = OnStage.theActorCalled("Standard User");
        actor.attemptsTo(OpenBrowser.withUrl(TestData.BASE_URL));
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        actor.attemptsTo(Login.withCredentials(TestData.STANDARD_USER, TestData.PASSWORD));
    }

    @When("the user adds two products to the cart")
    public void theUserAddsTwoProductsToTheCart() {
        actor.attemptsTo(AddProductsToCart.fromInventory());
    }

    @When("the user navigates to the shopping cart")
    public void theUserNavigatesToTheShoppingCart() {
        actor.attemptsTo(NavigateToCart.fromInventory());
    }

    @When("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {
        actor.attemptsTo(ProceedToCheckout.fromCart());
    }

    @When("the user fills the checkout information")
    public void theUserFillsTheCheckoutInformation() {
        actor.attemptsTo(
                FillCheckoutInformation.with(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.POSTAL_CODE)
        );
    }

    @When("the user completes the purchase")
    public void theUserCompletesThePurchase() {
        actor.attemptsTo(CompletePurchase.onCheckoutOverview());
    }

    @Then("the user should see the confirmation message {string}")
    public void theUserShouldSeeTheConfirmationMessage(String expectedMessage) {
        actor.should(
                seeThat(ConfirmationMessage.displayed(), containsStringIgnoringCase(expectedMessage))
        );
    }
}
