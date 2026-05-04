package testScripts.opportunities;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.WebDriverUtility;
import object_repository.DocumentPage;
import object_repository.HomePage;
import object_repository.OpportunityPage;

public class EditOpportunity extends BaseClass {

	String oppTitle = "";
	String oppNo = "";

	@BeforeMethod
	public void createOpportunity() {
		// ======== Navigate to Opportunity Page ================
		HomePage hp = new HomePage(driver);
		hp.getOppLink().click();

		// ========= Create a new Opportunity ==============
		OpportunityPage op = new OpportunityPage(driver);
		op.getOppPlusIcon().click();

		// enter title
		oppTitle = "xyz" + (int) (Math.random() * 1000);
		op.getOppNameField().sendKeys(oppTitle);

		// select organization
		String pId = driver.getWindowHandle();
		op.getSelectOrgIcon().click();

		Set<String> IDs = driver.getWindowHandles();

		for (String id : IDs) {
			driver.switchTo().window(id);
			if (!id.equals(pId)) {
				op.selectOrganization("vtiger");
				break;
			}
		}

		driver.switchTo().window(pId);

		// enter closing date
		op.getCloseDateField().sendKeys("2026-06-18");

		// click save btn
		op.getSaveBtn().click();
		
		oppNo = op.getOppNo().getText();

		// validation
		Assert.assertEquals(oppTitle, op.getActOppName().getText(), "Opportunity title does not match");

	}
	
	@Test(groups = { "regression", "functional", "positive", "opportunities" })
	public void editOpportunity() throws InterruptedException {
		
		OpportunityPage op = new OpportunityPage(driver);
		
		// Navigate to Opportunity home page
		op.getOpportunityLink().click();;
		
		// search for Opportunity
		op.getSearchField().sendKeys(oppNo);
		op.getSearchBtn().click();
		
		Thread.sleep(3000);
		// click edit button
		op.getEditBtn().click();
		
		// update title
		op.getOppNameField().clear();
		oppTitle = "xyz" + (int) (Math.random() * 1000);
		op.getOppNameField().sendKeys(oppTitle);
		
		
		// save the update
		op.getSaveBtn().click();
		
		// search update opp
		op.getSearchField().sendKeys(oppNo);
		op.getSearchBtn().click();
		
		String actualTitle = op.getOppTitleInList().getText();
		
		Assert.assertEquals(actualTitle, oppTitle, "Updated Title does not match");
	}
	
}
