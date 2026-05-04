package stepDefinitions.common;

import java.io.IOException;

import io.cucumber.java.en.Given;
import object_repository.LoginPage;

public class LoginSteps {

	LoginPage lp;
	
	@Given("user is logged into CRM")
	public void userIsLoggedIn() throws IOException {
		lp = new LoginPage(Hooks.driver);
		lp.login();
	}
}
