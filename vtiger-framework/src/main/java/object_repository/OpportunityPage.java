package object_repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpportunityPage {
	private WebDriver driver; 
	
	public OpportunityPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "img[title='Create Opportunity...']")
	private WebElement OppPlusIcon;
	
	@FindBy(name = "potentialname")
	private WebElement oppNameField;
	
	@FindBy(css = "img[src='themes/softed/images/select.gif']")
	private WebElement selectOrgIcon;
	
	@FindBy(name = "opportunity_type")
	private WebElement oppTypeDD;
	
	@FindBy(name = "leadsource")
	private WebElement leadSourceDD;
	
	@FindBy(name = "amount")
	private WebElement amountField;
	
	@FindBy(id = "probability")
	private WebElement probabilityField;
	
	@FindBy(name = "description")
	private WebElement descriptionField;
	
	@FindBy(css = "input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(id = "dtlview_Opportunity Name")
	private WebElement actualMsg;
	
	@FindBy(id = "dtlview_Opportunity Name")
	private WebElement actOppName;
	
	@FindBy(name = "closingdate")
	private WebElement closeDateField;
	
	@FindBy(name = "search_text")
	private WebElement searchField;
	
	@FindBy(name = "submit")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//td[contains(text(), 'Opportunity No')]/../td[4]")
	private WebElement oppNo;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opportunityLink;
	
	@FindBy(xpath = "//a[text()='edit']")
	private WebElement editBtn;
	
	@FindBy(linkText = "del")
	private WebElement deleteBtn;
	
	@FindBy(xpath = "//a[@title='Opportunities']")
	private WebElement oppTitleInList;
	
	@FindBy(xpath = "//span[contains(text(),'Opportunity Information')]")
	private WebElement opportunityCreationHeader;
	
	public WebElement getOpportunityCreationHeader() {
		return opportunityCreationHeader;
	}
		
	public WebElement getOppTitleInList() {
		return oppTitleInList;
	}

	public WebElement getEditBtn() {
		return editBtn;
	}

	public WebElement getDeleteBtn() {
		return deleteBtn;
	}

	public WebElement getOpportunityLink() {
		return opportunityLink;
	}
	
	public WebElement getOppNo() {
		return oppNo;
	}

	public WebElement getSearchField() {
		return searchField;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	public WebElement getCloseDateField() {
		return closeDateField;
	}
	
	public WebElement getActOppName() {
		return actOppName;
	}

	public WebElement getOppPlusIcon() {
		return OppPlusIcon;
	}

	public WebElement getOppNameField() {
		return oppNameField;
	}

	public WebElement getSelectOrgIcon() {
		return selectOrgIcon;
	}

	public WebElement getOppTypeDD() {
		return oppTypeDD;
	}

	public WebElement getLeadSourceDD() {
		return leadSourceDD;
	}

	public WebElement getAmountField() {
		return amountField;
	}

	public WebElement getDescriptionField() {
		return descriptionField;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getActualMsg() {
		return actualMsg;
	}
	
	public WebElement getProbabilityField() {
		return probabilityField;
	}
	
	public void clickCreateOpportunityBtn() {
		OppPlusIcon.click();
	}
	
	public void clickSaveBtn() {
		saveBtn.click();
	}

	public void selectOrganization(String orgName) {
		WebElement org = driver.findElement(By.xpath("//a[text()='" + orgName + "']"));
		org.click();
	}
	
}