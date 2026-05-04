package stepDefinitions.opportunities;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.WebDriver;

import generic_utility.FileUtility;
import generic_utility.JavaUtility;
import io.cucumber.java.en.When;
import object_repository.DocumentPage;
import object_repository.OpportunityPage;
import stepDefinitions.common.Hooks;

public class OppotunitySteps {
	
	OpportunityPage page;
	String oppTitle;
	WebDriver driver = Hooks.driver;
	
	@When("user create a opportunity with mandatory fields")
	public void createOpportunityMandatoryFields() throws InterruptedException {
		page = new OpportunityPage(Hooks.driver);
		page.clickCreateOpportunityBtn();
		
		oppTitle = "xyz" + JavaUtility.getRandomNumber();
		page.getOppNameField().sendKeys(oppTitle);
		
		// select organization
		String pId = driver.getWindowHandle();
		page.getSelectOrgIcon().click();
						
		Set<String> IDs = driver.getWindowHandles();

					
		for(String id : IDs) {
			driver.switchTo().window(id);
			if(!id.equals(pId)) {
				page.selectOrganization("vtiger");
				break;
			}
		}
				
		driver.switchTo().window(pId);
		
		page.clickSaveBtn();
		Thread.sleep(3000);
	}
	
	@When("user create a opportunity with all fields")
	public void createOpportunityAllFields() throws IOException, InterruptedException {
		page = new OpportunityPage(Hooks.driver);
		page.clickCreateOpportunityBtn();
		
		oppTitle = "xyz" + JavaUtility.getRandomNumber();
		page.getOppNameField().sendKeys(oppTitle);
		
		// select organization
		String pId = driver.getWindowHandle();
		page.getSelectOrgIcon().click();
				
		Set<String> IDs = driver.getWindowHandles();

				
		for(String id : IDs) {
			driver.switchTo().window(id);
			if(!id.equals(pId)) {
				page.selectOrganization("vtiger");
				break;
			}
		}
		
		driver.switchTo().window(pId);
				
		// enter amount 
		page.getAmountField().sendKeys("" + JavaUtility.getRandomNumber() * 1000);
				
		// enter closing date 
		page.getCloseDateField().sendKeys("2026-06-18");
				
		//enter probability
		page.getProbabilityField().sendKeys("17");
				
		// enter description
		page.getDescriptionField().sendKeys(oppTitle + "description");
				
		page.clickSaveBtn();
		Thread.sleep(3000);
	}
}
