package testScripts.login;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import generic_utility.DataProviderClass;
import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.HomePage;
import object_repository.LoginPage;
import base_utility.BaseClass;

public class LoginTest{
	WebDriver driver;
	@Test(dataProvider = "loginData", dataProviderClass = DataProviderClass.class, groups = {"smoke", "regression", "functional", "login"})
	public void loginTest(String username, String password, String expResult) throws IOException {
		boolean actualResult ;
		boolean expectedResult = expResult.equalsIgnoreCase("true");
		driver = new ChromeDriver();
		
		WebDriverUtility wul = new WebDriverUtility(driver);
		wul.maximizeWindow();
		wul.waitForPageLoad();
		
		FileUtility ful = new FileUtility();
		String url = ful.getDataFromPropertiesFile("url");
		
		driver.get(url);
		
		LoginPage lp = new LoginPage(driver);
		lp.login(username, password);
		
		HomePage hp = new HomePage(driver);
		
		try {
			actualResult = hp.getHomeLink().isDisplayed();
		} catch (Exception e) {
			actualResult = false;
		}
		Assert.assertEquals(expectedResult, actualResult);
		
		
	
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
	
}
