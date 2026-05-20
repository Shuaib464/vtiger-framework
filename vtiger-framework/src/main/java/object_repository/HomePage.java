package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Organizations")
	private WebElement orgLink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement oppLink;
	
	@FindBy(linkText = "Documents")
	private WebElement docsLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactLink;
	
	@FindBy(css = "img[src='themes/softed/images/user.PNG']")
	private WebElement profilePic;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signOutLink;
	
	@FindBy(linkText = "Home")
	private WebElement homeLink;
	
	// ================== Getters ==============================
	
	public WebElement getHomeLink() {
		return homeLink;
	}
	
	public WebElement getContactLink() {
		return contactLink;
	}
	
	public WebElement getOrgLink() {
		return orgLink;
	}
	
	public WebElement getOppLink() {
		return oppLink;
	}
	
	public WebElement getDocsLink() {
		return docsLink;
	}

	public WebElement getProfilePic() {
		return profilePic;
	}

	public WebElement getSignOutLink() {
		return signOutLink;
	}
	
	// ==================  methods ===========================
	public void clickDocumentsLink() {
		docsLink.click();
	}
	
	public void clickOrganizationsLink() {
		orgLink.click();
	}
	
	public void clickOpportunitiesLink() {
		oppLink.click();
	}
	
	public void clickContactsLink() {
		contactLink.click();
	}
}