package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageInput {

	public PageInput(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath="//a[.=' Edit ']")
	public WebElement InputEdit;
	
	@FindBy(xpath="//input[@id='fullName']")
	public WebElement EnterName;
	
	@FindBy(xpath= "//input[@id='join']")
	public WebElement Appendtext;
	
	@FindBy(xpath= "//input[@id='getMe']")
	public WebElement GetText;
	
	@FindBy(xpath = "//input[@id = 'clearMe']")
	public WebElement ClearText;
	
	
	@FindBy(xpath="//input[@id='noEdit']")
	public WebElement clickable;
	
	@FindBy(xpath= "//input[@id='dontwrite']")
	public WebElement ReadOnly;
	
	
	
	
	
	
	

}
