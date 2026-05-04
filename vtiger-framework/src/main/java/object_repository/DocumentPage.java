package object_repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class DocumentPage {
	private WebDriver driver;
	public DocumentPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css = "img[title='Create Document...']")
	private WebElement docPlusIcon;
	
	@FindBy(name = "notes_title")
	private WebElement titleField;
	
	@FindBy(tagName = "body")
	private WebElement descriptionField;
	
	@FindBy(css = "input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(id = "dtlview_Title")
	private WebElement actTitle;
	
	@FindBy(id = "filename_I__")
	private WebElement fileUploadField;
	
	@FindBy(id = "fileversion")
	private WebElement versionField;
	
	@FindBy(xpath = "//a[@class='hdrLink']")
	private WebElement documentsLink;
	
	@FindBy(name = "search_text")
	private WebElement searchField;
	
	@FindBy(name = "search_field")
	private WebElement searchBaseDropDown;
	
	@FindBy(xpath = "//a[@title='Documents']")
	private WebElement docTitleInList;
	
	@FindBy(xpath = "//span[contains(text(), 'No Document Found')]")
	private WebElement noDocFoundBox;
	
	@FindBy(xpath = "//div[@id='tblBasicInformation']/table//tr[2]//td[2]")
	private WebElement docNo;
	
	@FindBy(xpath = "//span[contains(text(),'Document Information')]")
	private WebElement documentCreationHeader;
	
	public WebElement getDocumentCreationHeader() {
		return documentCreationHeader;
	}
	
	public WebElement getDocPlusIcon() {
		return docPlusIcon;
	}

	@FindBy(name = "submit")
	private WebElement searchBtn;
	
	public WebElement getTitleField() {
		return titleField;
	}

	public WebElement getDescriptionField() {
		return descriptionField;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getActTitle() {
		return actTitle;
	}

	public WebElement getFileUploadField() {
		return fileUploadField;
	}

	public WebElement getVersionField() {
		return versionField;
	}
	
	 public WebElement getDocumentsLink() {
		return documentsLink;
	}
 
	public WebElement getSearchField() {
		return searchField;
	}

	public WebElement getSearchBaseDropDown() {
		return searchBaseDropDown;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}
		
	public WebElement getDocTitleInList() {
		return docTitleInList;
	}

	public WebElement getNoDocFoundBox() {
		return noDocFoundBox;
	}
	
	public WebElement getDocNo() {
		return docNo;
	}

	/**
	// Dynamic locator method
    public WebElement getEditButton(String docTitle) {
        return driver.findElement(
            By.xpath("//div[@id='FileList_1']//a[text()='" 
                     + docTitle + 
                     "']/../..//a[text()='edit']")
        );
    }
    
    **/
	
	public void searchDocumentByTitle(String docTitle) {
		getSearchField().sendKeys(docTitle);
		
		Select select = new Select(getSearchBaseDropDown());
		select.selectByVisibleText("Title");
		
		getSearchBtn().click();
	}
	
	public void searchDocumentByDocNo(String docNo) {
		getSearchField().sendKeys(docNo);
		getSearchBtn().click();
	}
	
    public void clickEditBtn() {
    	WebElement editBtn = driver.findElement(By.xpath("//a[text()='edit']"));
        editBtn.click();
    }
    
    public void clickDeleteBtn() {
    	WebElement deleteBtn = driver.findElement(By.xpath("//a[text()='del']"));
        deleteBtn.click();
    }
    
    public void clickCreateDocumentBtn() {
    	docPlusIcon.click();
    }
    
    public void clickSaveBtn() {
    	saveBtn.click();
    }
  
}