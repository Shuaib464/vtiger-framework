package testScripts.contacts;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.JavaUtility;
import object_repository.ContactPage;
import object_repository.HomePage;
import object_repository.OrganizationPage;

public class CreateContactWithOrganizationTest extends BaseClass {
	
	String orgName;
	
	@BeforeMethod
	public void createOrganization() throws EncryptedDocumentException, IOException {

		// navigate to organization
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// ======== create organization =============
		OrganizationPage op = new OrganizationPage(driver);
		op.getOrgPlusIcon().click();

		FileUtility ful = new FileUtility();
		String orgTitle = ful.getData("Organization", 1, 0);
		orgName = orgTitle + JavaUtility.getRandomNumber();
		String orgDesc = ful.getData("Organization", 1, 2) + JavaUtility.getRandomNumber();
		
		op.getOrgNameField().sendKeys(orgName);
		op.getOrgDescField().sendKeys(orgDesc);

		op.getSaveBtn().click();

		Assert.assertEquals(orgName, op.getActualOrgName().getText(), "Organization name does not match");
	}

	@Test(groups = { "integration", "contacts", "regression" })
	public void createContact() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		ContactPage cp = new ContactPage(driver);
		cp.getContactPlusIcon().click();

		FileUtility ful = new FileUtility();
		String firstName = ful.getData("Contact", 2, 0) + JavaUtility.getRandomNumber();
		String lastName = ful.getData("Contact", 2, 1);
		
		cp.getFirstNameField().sendKeys(firstName);
		cp.getLastNameField().sendKeys(lastName);
		
		// select organization
		cp.getSelectOrganizationIcon().click();
		
		String PID = driver.getWindowHandle();
		Set<String> ids = driver.getWindowHandles();
		for(String id : ids) {
			if(!id.equals(PID)) {
				driver.switchTo().window(id);
			}
		}
	
		cp.selectOrganization(orgName);
		
		driver.switchTo().window(PID);
		
		// click save btn
		cp.getSaveBtn().click();
		
		Assert.assertTrue(cp.getContactInfoHeader().isDisplayed(), "Contact Info Page is not displayed");
	}

}
