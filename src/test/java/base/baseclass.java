package base;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class baseclass {
	   public static WebDriver driver;
		public static WebDriverWait wait;

		//	----------------Browser Launch---------------------------

		public static void ChromebrowserLaunch() {
			driver= new ChromeDriver();
		}
		public static void edgebrowserLaunch() {
			driver = new EdgeDriver();
		}
		public static void firefoxbrowserLaunch() {
			driver = new FirefoxDriver();
		}

		public static  void enterApplicationUrl(String Url) {
			driver.get(Url);
		}
		public static  void maximizeWindow() {
			driver.manage().window().maximize();
		}
		public  static void insertvalue(WebElement element,String data) {
			element.clear();
			element.sendKeys(data);
		}
		public static void insertValueAndEnter(WebElement element,String data) {
			element.sendKeys(data,Keys.ENTER);
		}
		public static void pressEnter(WebElement element ) {
			element.sendKeys(Keys.ENTER);
		}
		public static void clickElement(WebElement element) {
			element.click();
		}


		//	-----------------------Find Locators--------------

		public static WebElement findelement(By locator) {
			return
					driver.findElement(locator);
		}
		public static List<WebElement> findelements(By locator) {
			return
					driver.findElements(locator);
		}


		//	--------------get values-------------------------------

		public static String getText( WebElement element) {
			return element.getText();
		}
		public static String getapplicationTitle() {
			String title = driver.getTitle();
			return title;
		}
		public static String geturl() {
			String text = driver.getCurrentUrl();
			return text;
		}
		public static String getDompropertyElement(WebElement element, String attributeName) {
			String domproperty = element.getDomProperty("value");
			return domproperty;
		}


		//    --------------verify-----------------------

		public static boolean isDisplayed(WebElement element) {
			boolean displayed = element.isDisplayed();
			return displayed;
		}
		public  static boolean isEnabled(WebElement element) {
			boolean enabled = element.isEnabled();
			return enabled;
		}
		public static boolean isselected(WebElement element) {
			boolean selected = element.isSelected();
			return selected;
		}
		public static  void clearTextBox(WebElement element) {
			element.clear();
		}

		//	-----------------Waits----------------------------------


		public static void  implicitWait(int seconds) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		}
		public static void waitForvisibility(WebElement element) {
			wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		public static void waitForElementToClickable(WebElement element) {
			wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		
//		--------------------Screenshot----------------------------------
		public void capturescreenshot(String filename) throws IOException{
			TakesScreenshot ts = (TakesScreenshot)driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./Screenshot/"+filename+".png");
			FileUtils.copyFile(src, dest);
		}


		//	--------------------Alerts----------------------------------

		public static void acceptAlert() {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		}
		public static void cancelAlert() {
			Alert alert = driver.switchTo().alert();
			alert.dismiss();
		}
		public static String getAlertText() {
			Alert alert = driver.switchTo().alert();
			return alert.getText();
		}
		public static void sendTextToAlert(String text) {
			Alert alert = driver.switchTo().alert();
			alert.sendKeys(text);
		}


		//	---------------Action class Methods-----------------


		public static void click(WebElement element) {
			Actions actions = new Actions(driver);
			actions.click(element).perform();
		}
		public static void doubleclick(WebElement element) {
			Actions actions = new Actions(driver);
			actions.doubleClick(element).perform();
		}
		public static void rightclick(WebElement element) {
			Actions actions = new Actions(driver);
			actions.contextClick(element).perform();
		}
		public static void mouseover(WebElement element) {
			Actions actions = new Actions(driver);
			actions.moveToElement(element).perform();
		}
		public static void draganddrop(WebElement source,WebElement target) {
			Actions actions = new Actions(driver);
			actions.dragAndDrop(source,target).perform();
		}
		public static void sendkeys(WebElement element,String text) {
			Actions actions = new Actions(driver);
			actions.sendKeys(element,text).perform();
		}

		//	------------------select class methods -------------------

		public static void selectByVisibleText(WebElement element,String text) {
			Select select = new Select(element);
			select.selectByVisibleText(text);
		}
		public static void selectByvalue(WebElement element,String value) {
			Select select = new Select(element);
			select.selectByValue(value);
		}
		public static void selectByIndex(WebElement element,int index) {
			Select select = new Select(element);
			select.selectByIndex(index);
		}
		public static String getfirstSelectedoption(WebElement element) {
			Select select = new Select(element);
			return
					select.getFirstSelectedOption().getText();
		}
		public static void delectByVisibleText(WebElement element,String text) {
			Select select = new Select(element);
			select.deselectByVisibleText(text);
		}
		public static void delectByvalue(WebElement element,String value) {
			Select select = new Select(element);
			select.deselectByValue(value);
		}
		public static void delectByIndex(WebElement element,int index) {
			Select select = new Select(element);
			select.deselectByIndex(index);
		}
		public static void deselectall(WebElement element) {
			Select select = new Select(element);
			select.deselectAll();
		}

		//	----------------JS executor--------------

		public static void jsClick(WebElement element) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
		}
		public static void jsSendKeys(WebElement element, String text) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value=arguments[1];", element, text);
		}
		public static void scrollToElement(WebElement element) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		}
		public static void scrollDown() {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,500)");
		}
		public static void scrollUp() {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,-500)");
		}
		public static String getTitleByJS() {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			return (String) js.executeScript("return document.title;");
		}


		//	    ----------------switch frames-------------------------

		public static void switchToFrame(int index) {
			driver.switchTo().frame(index);
		}
		public static void switchToFrame(String nameOrId) {
			driver.switchTo().frame(nameOrId);
		}
		public static void switchToFrame(WebElement element) {
			driver.switchTo().frame(element);
		}
		public static void switchToParentFrame() {
			driver.switchTo().parentFrame();
		}
		public static void switchToDefaultContent() {
			driver.switchTo().defaultContent();
		}

		//	-------------------Browser close Actions---------------

		public static void closewindow() {
			driver.close();
		}
		public static void quitchrome() {
			driver.quit();
		}




	}



