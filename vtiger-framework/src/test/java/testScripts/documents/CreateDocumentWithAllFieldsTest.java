package testScripts.documents;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import object_repository.DocumentPage;
import object_repository.HomePage;

public class CreateDocumentWithAllFieldsTest extends BaseClass{
	
	@Test(groups = {"functional","regression","documents","positive"})
	public void createDocumentWithMandatoryFieldsTest()  {
		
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
		driver.switchTo().frame(0);
		dp.getDescriptionField().sendKeys("description");
		driver.switchTo().defaultContent();
		
		// upload file
		dp.getFileUploadField().sendKeys(System.getProperty("user.dir") + ".\\src\\test\\resources\\testdata\\dummy_upload.txt");
		
		// enter document version
		dp.getVersionField().sendKeys("1.0");
		
		// click save button
		dp.getSaveBtn().click();
		
		String actTitle = dp.getActTitle().getText();
		
		// Validation
		Assert.assertEquals(actTitle, title);
	}
}
