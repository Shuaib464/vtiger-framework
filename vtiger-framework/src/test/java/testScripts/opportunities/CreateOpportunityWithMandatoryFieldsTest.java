package testScripts.opportunities;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import object_repository.DocumentPage;
import object_repository.HomePage;
import object_repository.OpportunityPage;

public class CreateOpportunityWithMandatoryFieldsTest extends BaseClass{
	
	@Test(groups = {"smoke","functional","regression","opportunites","positive"})
	public void createOpportunityWithMandatoryFields()  {
		
		// ======== Navigate to Opportunity Page ================
		HomePage hp = new HomePage(driver);
		hp.getOppLink().click();
		
		// ========= Create a new Opportunity ==============
		OpportunityPage op = new OpportunityPage(driver);
		op.getOppPlusIcon().click();
		
		// enter opportunity name
		String oppName = "xyz" + (int)(Math.random()*1000);
		op.getOppNameField().sendKeys(oppName);
		
		// select organization
		String pId = driver.getWindowHandle();
		op.getSelectOrgIcon().click();
		
		Set<String> IDs = driver.getWindowHandles();

		
		for(String id : IDs) {
			driver.switchTo().window(id);
			if(!id.equals(pId)) {
				op.selectOrganization("vtiger");
				break;
			}
		}
		
		driver.switchTo().window(pId);
		
		// enter closing date 
		op.getCloseDateField().sendKeys("2026-06-18");
		
		// click save btn
		op.getSaveBtn().click();
		
		// validation
		Assert.assertEquals(oppName, op.getActOppName().getText(), "Opportunity title does not match");
		
		
	}
}
