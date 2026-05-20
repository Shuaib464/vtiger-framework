package base_utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.HomePage;
import object_repository.LoginPage;

public class BaseClass {
	protected WebDriver driver;
//	public static WebDriver sdriver;
	public WebDriverUtility webUtil;
	
	public FileUtility fUtil = new FileUtility();
	
	@BeforeClass
	@Parameters("browser")
	public void openBrowser(@Optional("") String browserFromXml, ITestContext context) throws IOException {
		System.out.println("before class started");	
		String BROWSER;
		
		if(browserFromXml != null && !browserFromXml.isEmpty()) {
			BROWSER = browserFromXml;  // set Browser value from xml
		}else {
			BROWSER = fUtil.getDataFromPropertiesFile("bro");  // from properties file
		}
		
		if (BROWSER.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "./resources/msedgedriver.exe");
			driver = new EdgeDriver();
		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		System.out.println(BROWSER);
		
		context.setAttribute("driver", driver);
		
		webUtil = new WebDriverUtility(driver);
		webUtil.maximizeWindow();
		webUtil.waitForPageLoad();
		
	}
	
	@BeforeMethod
	public void login() throws IOException {
		
		String URL = fUtil.getDataFromPropertiesFile("url");
		
		driver.get(URL);
		
		LoginPage lp = new LoginPage(driver);
		lp.login();
	}
	
	@AfterMethod
	public void logout() {
		HomePage hp = new HomePage(driver);
		WebElement profilePic = hp.getProfilePic();
		
		webUtil.hover(profilePic);
		
		hp.getSignOutLink().click();
	}
	
	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
	}
}
