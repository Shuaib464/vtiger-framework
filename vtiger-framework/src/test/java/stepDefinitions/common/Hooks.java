package stepDefinitions.common;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	public static WebDriver driver;
	
	@Before
	public void setUp() throws IOException {
		driver = new ChromeDriver();
		
		WebDriverUtility wul = new WebDriverUtility(driver);
		wul.maximizeWindow();
		wul.waitForPageLoad();
		
		FileUtility ful = new FileUtility();
		String URL = ful.getDataFromPropertiesFile("url");
		
		driver.get(URL);
	}
	
	@After
	public void tearDown() {
		driver.quit();
	}
}
