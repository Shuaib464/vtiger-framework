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

public class CreateOpportunityWithoutMandatoryFieldsTest extends BaseClass{
	
	@Test(groups = {"functional","regression","opportunites","negative"})
	public void createOpportunity()  {
		
		// ======== Navigate to Opportunity Page ================
		HomePage hp = new HomePage(driver);
		hp.getOppLink().click();
		
		// ========= Create a new Opportunity ==============
		OpportunityPage op = new OpportunityPage(driver);
		op.getOppPlusIcon().click();
		
		// enter amount 
		op.getAmountField().sendKeys("3000");
		
		// enter closing date 
		op.getCloseDateField().sendKeys("2026-06-18");
		
		//enter probability
		op.getProbabilityField().sendKeys("25");
		
		// enter description
		op.getDescriptionField().sendKeys("opportunity description");
		
		// click save btn
		op.getSaveBtn().click();
		
		Alert alert = driver.switchTo().alert();
		String msg = alert.getText();
		alert.accept();
		
		// validation
		Assert.assertEquals(msg, "Opportunity Name cannot be empty");
		
		
	}
}
