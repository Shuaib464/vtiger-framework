package object_repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	WebDriver driver;
	
	public ContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[contains(@title, 'Create Contact')]")
	private WebElement contactPlusIcon;
	
	@FindBy(name = "firstname")
	private WebElement firstNameField;
	
	@FindBy(name = "lastname")
	private WebElement lastNameField;
	
	@FindBy(xpath = "//input[@name='account_name']/..//img")
	private WebElement selectOrganizationIcon;

	@FindBy(css = "input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(name = "search_text")
	private WebElement orgSearchField;
	
	@FindBy(name = "search")
	private WebElement searchOrgBtn;
	
	@FindBy(xpath = "//tr[@class='lvtColDataHover']//td//a")
	private WebElement orgNameField;
	
	@FindBy(xpath = "//span[contains(text(), 'Contact Information')]")
	private WebElement contactInfoHeader;
	
	public WebElement getContactInfoHeader() {
		return contactInfoHeader;
	}
	
	
	public WebElement getOrgSearchField() {
		return orgSearchField;
	}


	public WebElement getSearchOrgBtn() {
		return searchOrgBtn;
	}


	public WebElement getOrgNameField() {
		return orgNameField;
	}


	public WebElement getFirstNameField() {
		return firstNameField;
	}


	public WebElement getLastNameField() {
		return lastNameField;
	}


	public WebElement getSelectOrganizationIcon() {
		return selectOrganizationIcon;
	}


	public WebElement getSaveBtn() {
		return saveBtn;
	}


	public WebElement getContactPlusIcon() {
		return contactPlusIcon;
	}
	
	// specific 
	
	public void selectOrganization(String orgName) {
		getOrgSearchField().sendKeys(orgName);
		getSearchOrgBtn().click();
		
		String xpath = "//a[text()='" + orgName + "']";
		driver.findElement(By.xpath(xpath)).click();;
	}
	
	
}
