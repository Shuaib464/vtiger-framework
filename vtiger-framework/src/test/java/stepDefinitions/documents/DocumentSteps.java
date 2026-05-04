package stepDefinitions.documents;

import java.io.IOException;

import generic_utility.FileUtility;
import generic_utility.JavaUtility;
import io.cucumber.java.en.When;
import object_repository.DocumentPage;
import stepDefinitions.common.Hooks;

public class DocumentSteps {
	
	DocumentPage dp;
	String docTitle;
	
	@When("user create a document with mandatory fields")
	public void createDocumentMandatoryFields() {
		dp = new DocumentPage(Hooks.driver);
		dp.clickCreateDocumentBtn();
		
		docTitle = "abc" + JavaUtility.getRandomNumber();
		dp.getTitleField().sendKeys(docTitle);
		
		dp.clickSaveBtn();
	}
	
	@When("user create a document with all fields")
	public void createDocumentAllFields() throws IOException {
		dp = new DocumentPage(Hooks.driver);
		dp.clickCreateDocumentBtn();
		
		docTitle = "abc" + JavaUtility.getRandomNumber();
		dp.getTitleField().sendKeys(docTitle);
		
		// enter description
		Hooks.driver.switchTo().frame(0);
		dp.getDescriptionField().sendKeys("description");
		Hooks.driver.switchTo().defaultContent();
				
		// upload file
		FileUtility ful = new FileUtility();
		String dummyFilePath = ful.getDataFromPropertiesFile("dummyFile");
		dp.getFileUploadField().sendKeys(System.getProperty("user.dir") + dummyFilePath);
				
		// enter document version
		dp.getVersionField().sendKeys("1.0");
				
		dp.clickSaveBtn();
	}
}
