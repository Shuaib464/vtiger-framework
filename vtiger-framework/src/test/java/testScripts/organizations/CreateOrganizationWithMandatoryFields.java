package testScripts.organizations;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.JavaUtility;
import object_repository.HomePage;
import object_repository.OrganizationPage;

public class CreateOrganizationWithMandatoryFields extends BaseClass{


	@Test(groups = { "regression", "functional", "positive", "organizations" })
	public void createOrganization() {
		
		// navigate to organization
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		
		// ======== create organization =============
		OrganizationPage op = new OrganizationPage(driver);
		op.getOrgPlusIcon().click();
		
		String orgName = "pqr" + JavaUtility.getRandomNumber();
		op.getOrgNameField().sendKeys(orgName);
		
		op.getOrgDescField().sendKeys(orgName + " description");
		
		op.getSaveBtn().click();
		
		Assert.assertEquals(orgName, op.getActualOrgName().getText(), "Organization name does not match");
	}
}
