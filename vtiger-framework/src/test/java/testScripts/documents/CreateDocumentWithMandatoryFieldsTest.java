package testScripts.documents;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import object_repository.DocumentPage;
import object_repository.HomePage;

public class CreateDocumentWithMandatoryFieldsTest extends BaseClass{
	
	@Test(groups = {"smoke","functional","regression","documents","positive"})
	public void createDocumentWithMandatoryFieldsTest() {
		
		// ======== Navigate to Documents Page ================
		HomePage hp = new HomePage(driver);
		hp.getDocsLink().click();
		
		// ========= Create a new Document ==============
		DocumentPage dp = new DocumentPage(driver);
		dp.getDocPlusIcon().click();
		
		// enter title
//		String title = "abc" + Math.round(Math.random() * 1000)
		String title = "abc" + (int)(Math.random() * 1000);
		dp.getTitleField().sendKeys(title);
		
		// enter description
//		driver.switchTo().frame(0);
//		dp.getDescriptionField().sendKeys("description");
//		driver.switchTo().defaultContent();
		
		// click save button
		dp.getSaveBtn().click();
		
		// Validation
		Assert.assertTrue(dp.getDocumentCreationHeader().isDisplayed(), "Document Info page is not displayed");
	}
}
