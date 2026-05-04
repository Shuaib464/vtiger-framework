package generic_utility;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

	public class WebDriverUtility1 {
	    WebDriver driver;
	    Actions act;

	    //  ============ Constructor ======================
	    public WebDriverUtility1(WebDriver driver) {
	        this.driver = driver;
	        this.act = new Actions(driver);
	    }

	    
	    
	    // ============= Browser Methods =======================
	    
	    public void maxWindow() {
	        driver.manage().window().maximize();
	    }

	    public void minWindow() {
	        driver.manage().window().minimize();
	    }
	    
	    public void fullScreenWindow() {
	        driver.manage().window().fullscreen();
	    }
	    
	    public void closeWindow() {
	        driver.close();
	    }

	    public void quitWindow() {
	        driver.quit();
	    }
	    
	       
	    
	    
	    // ================ Wait methods =======================
	    
	    public void implicitWait(int seconds) {
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	    }
	    
	    public WebElement explicitWaitForVisible(WebElement element, long seconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    public WebElement explicitWaitForClickable(WebElement element, long seconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }

	    public boolean explicitWaitForAlert(long seconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        return wait.until(ExpectedConditions.alertIsPresent()) != null;
	    }

		public boolean waitForUrlContains(String partialUrl, long seconds) {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		    return wait.until(ExpectedConditions.urlContains(partialUrl));
		}
	    
		public void fluentWait(WebElement element, int timeout, int pollingTime) {
		    Wait<WebDriver> wait = new FluentWait<>(driver)
		            .withTimeout(Duration.ofSeconds(timeout))
		            .pollingEvery(Duration.ofSeconds(pollingTime))
		            .ignoring(NoSuchElementException.class);
		    wait.until(ExpectedConditions.visibilityOf(element));
		}
	    
	    
		
		// ================ Page info Methods ===================
	    
	    public String getTitle() {
		    return driver.getTitle();
		}

		public String getPageUrl() {
		    return driver.getCurrentUrl();
		}

		public String getPageSource() {
		    return driver.getPageSource();
		}

//	    public Point getPosition() {
//	        return driver.manage().window().getPosition();
//	    }
	    
		
	    // ================ Navigation Methods =======================

	    public void openUrl(String url) {
	        driver.get(url);
	    }
	    
	    public void navigateTo(String url) {
	    	driver.navigate().to(url);
	    }

	    public void refresh() {
	        driver.navigate().refresh();
	    }

	    public void back() {
	        driver.navigate().back();
	    }

	    public void forward() {
	        driver.navigate().forward();
	    }
	    
	    // ============ WebElement methods ==========================	    
	    public boolean isDisplayed(WebElement element) {
		    return element.isDisplayed();
		}

		public boolean isEnabled(WebElement element) {
		    return element.isEnabled();
		}

		public boolean isSelected(WebElement element) {
		    return element.isSelected();
		}

		public String getElementText(WebElement element) {
		    return element.getText();
		}

		public String getElementAttribute(WebElement element, String attribute) {
		    return element.getAttribute(attribute);
		}

		public void clearAndType(WebElement element, String value) {
		    element.clear();
		    element.sendKeys(value);
		}
		
		
		
		
		//  ================== Locate Element Methods ==========================
		
		public WebElement findById(String id) {
		    return driver.findElement(By.id(id));
		}

		public WebElement findByName(String name) {
		    return driver.findElement(By.name(name));
		}

		public WebElement findByXpath(String xpath) {
		    return driver.findElement(By.xpath(xpath));
		}
		
		public WebElement findByCssSelector(String cssSel) {
		    return driver.findElement(By.cssSelector(cssSel));
		}

		public List<WebElement> findAllByXpath(String xpath) {
		    return driver.findElements(By.xpath(xpath));
		}

		
		
		// =================== DropDown Methods ============================== 
		
		public boolean isMultiSelectDropDown(WebElement dropdown) {
			return new Select(dropdown).isMultiple();
		}
		
		public List<WebElement> getAllOptions(WebElement dropdown) {
		    return new Select(dropdown).getOptions();
		}

		public String getFirstSelectedOption(WebElement dropdown) {
		    return new Select(dropdown).getFirstSelectedOption().getText();
		}
		
		public void selectByIndex(WebElement dropdown, int index) {
	        new Select(dropdown).selectByIndex(index);
	    }

	    public void selectByValue(WebElement dropdown, String value) {
	        new Select(dropdown).selectByValue(value);
	    }

	    public void selectByVisibleText(WebElement dropdown, String visibleText) {
	        new Select(dropdown).selectByVisibleText(visibleText);
	    }

		public void deselectAllOptions(WebElement dropdown) {
		    new Select(dropdown).deselectAll();
		}
		
		public void deselectByIndex(WebElement dropdown, int index) {
		    new Select(dropdown).deselectByIndex(index);
		}

		public void deselectByValue(WebElement dropdown, String value) {
		    new Select(dropdown).deselectByValue(value);
		}

		public void deselectByVisibleText(WebElement dropdown, String text) {
		    new Select(dropdown).deselectByVisibleText(text);
		}
		

	    


	    // ============= Mouse methods =======================

	    public void hover(WebElement targetElement) {
	        act.moveToElement(targetElement).perform();
	    }

	    public void rightClick(WebElement targetElement) {
	        act.contextClick(targetElement).perform();
	    }

	    public void doubleClick(WebElement targetElement) {
	        act.doubleClick(targetElement).perform();
	    }

	    public void leftClick(WebElement targetElement) {
	        act.click(targetElement).perform();
	    }

	    public void dragAndDrop(WebElement src, WebElement dest) {
	        act.dragAndDrop(src, dest).perform();
	    }

	    public void moveByOffset(int x, int y) {
	        act.moveByOffset(x, y).perform();
	    }
	    
	    public void clickAndHold(WebElement element) {
		    act.clickAndHold(element).perform();
		}

		public void release(WebElement element) {
		    act.release(element).perform();
		}

		public void dragAndDropByOffset(WebElement src, int xOffset, int yOffset) {
		    act.dragAndDropBy(src, xOffset, yOffset).perform();
		}

		public void sendKeysWithActions(WebElement element, String text) {
		    act.moveToElement(element).click().sendKeys(text).perform();
		}
	    
	    
	    
	    // ==================== Keyboard Methods ==============================
	    
	    public void keyDown(Keys key) {
	        act.keyDown(key).perform();
	    }

	    public void keyUp(Keys key) {
	        act.keyUp(key).perform();
	    }
	    
	    public void pressEnter(WebElement element) {
		    element.sendKeys(Keys.ENTER);
		}

		public void pressTab(WebElement element) {
		    element.sendKeys(Keys.TAB);
		}

		public void pressEsc(WebElement element) {
		    element.sendKeys(Keys.ESCAPE);
		}
	    
		public void ctrlA(WebElement element) {
		    element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		}

		public void ctrlC(WebElement element) {
		    element.sendKeys(Keys.chord(Keys.CONTROL, "c"));
		}

		public void ctrlV(WebElement element) {
		    element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
		}
	    

		
	    // ================== JavaScript Methods ================================
	    
	    public void jsClick(WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	    }

	    public void jsSendKeys(WebElement element, String value) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].value='" + value + "';", element);
	    }

	    public void scrollIntoView(WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	    }

	    public void scrollBy(int x, int y) {
	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(" + x + "," + y + ")");
	    }

	    public void highlightElement(WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid yellow'", element);
	    }
	    
	    public String jsGetTitle() {
		    return (String) ((JavascriptExecutor) driver).executeScript("return document.title;");
		}

		public void jsRefreshWindow() {
		    ((JavascriptExecutor) driver).executeScript("history.go(0)");
		}

		public String jsGetInnerText(WebElement element) {
		    return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].innerText;", element);
		}
		
		public void zoomIn() {
		    ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='120%'");
		}

		public void zoomOut() {
		    ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='80%'");
		}

		public void scrollToBottom() {
		    ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		}

		public void scrollToTop() {
		    ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
		}
	    
		public void jsSetValue(WebElement element, String value) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('value', '" + value + "')", element);
		}

		
		public void jsOpenNewTab() {
		    ((JavascriptExecutor) driver).executeScript("window.open()");
		}
		
		
		
	    // =============== Alert Methods ==========================
	    
	    public void acceptAlert() {
	        driver.switchTo().alert().accept();
	    }

	    public void dismissAlert() {
	        driver.switchTo().alert().dismiss();
	    }

	    public String getAlertText() {
	        return driver.switchTo().alert().getText();
	    }

	    public void enterValueToAlert(String text) {
	        driver.switchTo().alert().sendKeys(text);
	    }
	    
	    public boolean isAlertPresent() {
		    try {
		        driver.switchTo().alert();
		        return true;
		    } catch (NoAlertPresentException e) {
		        return false;
		    }
		}

	  
	    
	    // ================ Frame Methods ===========================
	    
	    public void switchToFrame(int index) {
	        driver.switchTo().frame(index);
	    }

	    public void switchToFrame(String nameOrId) {
	        driver.switchTo().frame(nameOrId);
	    }

	    public void switchToFrame(WebElement frame) {
	        driver.switchTo().frame(frame);
	    }

	    public void switchToDefaultContent() {
	        driver.switchTo().defaultContent();
	    }


	// =================== ScreenShot methods ========================    
	    public String takeScreenshot(String fileName) throws IOException {
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        String dest = System.getProperty("user.dir") + "/screenshots/" + fileName + ".png";
	        FileUtils.copyFile(src, new File(dest));
	        return dest;
	    }
		
	public String takeElementScreenshot(WebElement element, String fileName) throws IOException {
	    File src = element.getScreenshotAs(OutputType.FILE);
	    String dest = System.getProperty("user.dir") + "/screenshots/" + fileName + ".png";
	    FileUtils.copyFile(src, new File(dest));
	    return dest;
	}
	  	        
	    
	    
  // ================== Window Methods =========================
	
   public void switchToWindow(String partialTitle) {
	  Set<String> windows = driver.getWindowHandles();
	  for (String win : windows) {
	     if (driver.switchTo().window(win).getTitle().contains(partialTitle)) {
	        break;
	      }
	  }
	} 
	
	public int getWindowsCount() {
	    return driver.getWindowHandles().size();
	}
	
	public void switchToLastTab() {
	    Set<String> windows = driver.getWindowHandles();
	    String lastHandle = windows.toArray()[windows.size() - 1].toString();
	    driver.switchTo().window(lastHandle);
	}

	public void closeCurrentTabAndSwitchBack() {
	    String current = driver.getWindowHandle();
	    driver.close();
	    for (String win : driver.getWindowHandles()) {
	        if (!win.equals(current)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }
	}

	public void switchToWindowByIndex(int index) {
	    Set<String> windows = driver.getWindowHandles();
	    int i = 0;
	    for (String win : windows) {
	        if (i == index) {
	            driver.switchTo().window(win);
	            break;
	        }
	        i++;
	    }
	}

	
	
	
	// =============== File Upload ===============================
	public void fileUpload(WebElement element, String filePath) {
	    element.sendKeys(filePath);
	}

}