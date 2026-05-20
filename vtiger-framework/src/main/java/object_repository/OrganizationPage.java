package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "img[alt='Create Organization...']")
	private WebElement orgPlusIcon;

	@FindBy(name = "accountname")
	private WebElement orgNameField;

	@FindBy(css = "input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(name = "description")
	private WebElement orgDescField;

	@FindBy(id = "dtlview_Organization Name")
	private WebElement actualOrgName;
	
	@FindBy(xpath = "//span[contains(text(), 'Organization Information')]")
	private WebElement organizationInfoHeader;
	
	public WebElement getOrganizationInfoHeader() {
		return organizationInfoHeader;
	}
	
	public WebElement getActualOrgName() {
		return actualOrgName;
	}

	public WebElement getOrgPlusIcon() {
		return orgPlusIcon;
	}

	public WebElement getOrgNameField() {
		return orgNameField;
	}

	public WebElement getOrgDescField() {
		return orgDescField;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
}
