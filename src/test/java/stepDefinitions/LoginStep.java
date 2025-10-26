package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep {
    @Given("User is on Login Page")
    public void user_is_on_login_page() {
        System.out.println("User is on Login Page");
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password() {
        System.out.println("User enters valid username and password");
    }

    @Then("User should be navigated to Home Page")
    public void user_is_navigated_to_the_home_page() {
        System.out.println("User should be navigated to Home Page");
        /* @Given, @When, @Then annotations tell Cucumber how to match steps.
          The text inside the quotes must exactly match your .feature file.  */
    }

}
