package stepDefinitions.common;

import io.cucumber.java.en.Given;
import object_repository.HomePage;

public class NavigationSteps {

	HomePage hp;

	@Given("user navigates to {string} module")
	public void navigateToModule(String module) {
		hp = new HomePage(Hooks.driver);

		switch (module.toLowerCase()) {
		case "documents":
			hp.clickDocumentsLink();
			break;
		case "opportunities":
			hp.clickOpportunitiesLink();
			break;
		case "organizations":
			hp.clickOrganizationsLink();
			break;
		case "contacts":
			hp.clickContactsLink();
			break;
		}

	}
}
