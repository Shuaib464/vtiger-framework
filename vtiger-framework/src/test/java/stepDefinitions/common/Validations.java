package stepDefinitions.common;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import object_repository.ContactPage;
import object_repository.DocumentPage;
import object_repository.OpportunityPage;
import object_repository.OrganizationPage;

public class Validations {

	@Then("{string} should be created successfully")
	public void verifyCreation(String module) {
		switch (module.toLowerCase()) {
		case "document": {
			DocumentPage page = new DocumentPage(Hooks.driver);
			Assert.assertTrue(page.getDocumentCreationHeader().isDisplayed());
			break;
		}
		case "opportunity": {
			OpportunityPage page = new OpportunityPage(Hooks.driver);
			System.out.println(page.getOpportunityCreationHeader().isDisplayed());
			Assert.assertTrue(page.getOpportunityCreationHeader().isDisplayed());
			break;
		}
		case "organization": {
			OrganizationPage page = new OrganizationPage(Hooks.driver);
			Assert.assertTrue(page.getOrganizationInfoHeader().isDisplayed());
			break;
		}
		case "contact": {
			ContactPage page = new ContactPage(Hooks.driver);
			Assert.assertTrue(page.getContactInfoHeader().isDisplayed());
			break;
		}
		}
	}

}
