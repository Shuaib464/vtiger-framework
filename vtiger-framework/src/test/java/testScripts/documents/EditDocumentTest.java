package testScripts.documents;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import object_repository.DocumentPage;
import object_repository.HomePage;

public class EditDocumentTest extends BaseClass {
	String docTitle = "";
	String docNo = "";

	@BeforeMethod
	public void createDocument() {
		// ======== Navigate to Documents Page ================
		HomePage hp = new HomePage(driver);
		hp.getDocsLink().click();

		// ========= Create a new Document ==============
		DocumentPage dp = new DocumentPage(driver);
		dp.getDocPlusIcon().click();

		// enter title
//				String title = "abc" + Math.round(Math.random() * 1000)
		docTitle = "abc" + (int) (Math.random() * 1000);
		dp.getTitleField().sendKeys(docTitle);

		// enter description
		driver.switchTo().frame(0);
		dp.getDescriptionField().sendKeys("description");
		driver.switchTo().defaultContent();

		// click save button
		dp.getSaveBtn().click();

		// get Doc no
		docNo = dp.getDocNo().getText();
		String actTitle = dp.getActTitle().getText();

		// Validation
		Assert.assertEquals(actTitle, docTitle);
	}

	@Test(groups = { "regression", "functional", "positive", "documents" })
	public void editDocument() {
		DocumentPage dp = new DocumentPage(driver);

		// return to Documents Home Page
		dp.getDocumentsLink().click();

		// search document
		dp.searchDocumentByDocNo(docNo);
		
		// click edit button
		dp.clickEditBtn();

		// enter new title after clearing old title
//		String title = "abc" + Math.round(Math.random() * 1000)
		docTitle = "abc" + (int) (Math.random() * 1000);
		dp.getTitleField().clear();
		dp.getTitleField().sendKeys(docTitle);

		// enter  new description
		driver.switchTo().frame(0);
		dp.getDescriptionField().clear();
		dp.getDescriptionField().sendKeys("description");
		driver.switchTo().defaultContent();

		// click save button
		dp.getSaveBtn().click();
		
		dp.searchDocumentByDocNo(docNo);

		String updatedTitle = dp.getDocTitleInList().getText();

		// Validation
		Assert.assertEquals(updatedTitle, docTitle);

	}
}
