package listener_utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Dummy {
	
	@Test(retryAnalyzer = listener_utility.Listener_Retry.class)
	public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://www.amazon.com");
		boolean status = driver.findElement(By.id("nav-logo")).isDisplayed();
		
		Assert.assertTrue(false);
		
		driver.quit();
	}
}
