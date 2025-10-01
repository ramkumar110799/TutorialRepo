package Base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumBase implements SeleniumAPI{

	//RemoteWebDriver driver = null;
	WebDriverWait wait = null;
	Select select = null;
	int seconds = 10;
	
	public static WebDriver driver = null;

	
	public static void browser(String brwrName) {
		switch(brwrName.toLowerCase()) {
		case "chrome" :
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			break;
		case "firefox" :
			driver = new FirefoxDriver();
			driver.manage().window().maximize(); 
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			break;
		case "edge" :
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			break;
		default :
			System.out.println("No browser found");
			break;
			
		}
		
	
	}
	
	
	
	

	public void ExWait() {
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	}

	@Override
	public void click(WebElement ele) {
		ExWait();
		WebElement element =  wait.until(ExpectedConditions.elementToBeClickable(ele));
		element.click();
	}

	@Override
	public WebElement ele(String type, String value) {
		WebElement element = null;
		switch(type.toLowerCase()) {
		case "xpath":
			element  = 	driver.findElement(By.xpath(value));
			break;

		case "id":
			element =	driver.findElement(By.id(value));
			break;

		case "class":
			element =	driver.findElement(By.className(value));
			break;

		case "text":
			element = driver.findElement(By.linkText(value));
			break;

		case "patiallinktext":
			element = 	driver.findElement(By.partialLinkText(value));
			break;

		default:
			System.out.println("No locators found");
			break;

		}

		return element;

	}

	@Override
	public void selectValue(WebElement ele, String values) {
		select = new Select(ele);
		select.selectByValue(values);






	}

	@Override
	public void selectIndex(WebElement ele, int i) {
		select = new Select(ele);
		select.selectByIndex(i);

	}
 
	@Override
	public void selectText(WebElement ele, String text) {
		select = new Select(ele);
		select.selectByVisibleText(text);

	}

	@Override
	public void switchToWindow(int i) {

		Set<String> window = driver.getWindowHandles();
		List<String> getWindow = new ArrayList<String>(window);
		driver.switchTo().window(getWindow.get(i));

	}

	@Override
	public void sendKeys(WebElement ele, String data) {
		ExWait();
		WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
		element.clear();
	//	wait.until(ExpectedConditions.elementToBeClickable(element));
		element.sendKeys(data);
	}

}
