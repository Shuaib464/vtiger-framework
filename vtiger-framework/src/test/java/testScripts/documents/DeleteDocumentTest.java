package testScripts.documents;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import object_repository.DocumentPage;
import object_repository.HomePage;

public class DeleteDocumentTest extends BaseClass {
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

		// get Document no
		docNo = dp.getDocNo().getText();
		String actTitle = dp.getActTitle().getText();

		// Validation
		Assert.assertEquals(actTitle, docTitle, "Document creation failed in precondition.");
	}

	@Test(groups = { "regression", "functional", "positive", "documents" })
	public void deleteDocument() throws InterruptedException {
		DocumentPage dp = new DocumentPage(driver);

		// return to Documents Home Page
		dp.getDocumentsLink().click();

		// search document
		dp.searchDocumentByDocNo(docNo);
		
		Thread.sleep(3000);
		// click edit button
		dp.clickDeleteBtn();
		
//		Thread.sleep(7000);
		/**
		// accept confirmation popup
		Alert al = driver.switchTo().alert();
		Thread.sleep(3000);
		System.out.println(al.getText());
		al.accept();
**/

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert al = wait.until(ExpectedConditions.alertIsPresent());
		al.accept();
		Thread.sleep(2500);
		
		dp.searchDocumentByDocNo(docNo);

		// Validation
		Assert.assertTrue(dp.getNoDocFoundBox().isDisplayed(), "Document was not deleted successfully.");

	}
}
