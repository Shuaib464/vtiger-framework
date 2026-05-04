package stepDefinitions.common;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import object_repository.DocumentPage;
import object_repository.OpportunityPage;

public class Validations {

	@Then("{string} should be created successfully")
	public void verifyCreation(String module) {
		switch (module.toLowerCase()) {
		case "document": {
			DocumentPage dp = new DocumentPage(Hooks.driver);
			Assert.assertTrue(dp.getDocumentCreationHeader().isDisplayed());
			break;
		}
		case "opportunity": {
			OpportunityPage page = new OpportunityPage(Hooks.driver);
			System.out.println(page.getOpportunityCreationHeader().isDisplayed());
			Assert.assertTrue(page.getOpportunityCreationHeader().isDisplayed());
			break;
		}
		}
	}

}
