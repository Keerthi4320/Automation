package step_definition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Register {
	@Given("Launch the url")
	public void launch_the_url() {
	   System.out.println("------------");
	}
	@When("Enter the Firstname {string}  and Lastname {string} and email {string}")
	public void enter_the_firstname_and_lastname_and_email(String string, String string2, String string3) {
		 System.out.println("------------");
	}
	@When("Enter the password {string}")
	public void enter_the_password(String string) {
		 System.out.println("------------");
	}
	@When("Click Continue button")
	public void click_continue_button() {
		 System.out.println("------------");
	}
	@Then("Validate that successfully registered the account")
	public void validate_that_successfully_registered_the_account() {
		 System.out.println("------------");
	}
}
