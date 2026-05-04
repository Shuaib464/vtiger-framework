package testScripts.documents;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.WebDriverUtility;
import object_repository.DocumentPage;
import object_repository.HomePage;

public class CreateDocumentWithoutMandatoryFieldsTest extends BaseClass{
	
	@Test(groups = {"functional","regression","documents","negative"})
	public void createDocumentWithMandatoryFieldsTest()  {
		
		// ======== Navigate to Documents Page ================
		HomePage hp = new HomePage(driver);
		hp.getDocsLink().click();
		
		// ========= Create a new Document ==============
		DocumentPage dp = new DocumentPage(driver);
		dp.getDocPlusIcon().click();
		
		// enter description
		driver.switchTo().frame(0);
		dp.getDescriptionField().sendKeys("description");
		driver.switchTo().defaultContent();
		
		// upload file
		dp.getFileUploadField().sendKeys(System.getProperty("user.dir") + ".\\src\\test\\resources\\testdata\\dummy_upload.txt");
		
		// click save button
		dp.getSaveBtn().click();
		
		try {
			// Wait for alert
			WebDriverUtility wul = new WebDriverUtility(driver);
			Alert alert = wul.waitForAlertPresent();
			String msg = alert.getText();
			alert.accept();
			
			// Validation
			Assert.assertEquals(msg, "Title cannot be empty");
		} catch (Exception e) {
			Assert.fail("Expected alert was not displayed");
		}
	}
}
