package Base;

import org.openqa.selenium.WebElement;

public interface SeleniumAPI {
	
	void click(WebElement ele);
	
	WebElement ele(String type, String value);
	
	void selectValue(WebElement ele, String value);
	void selectIndex(WebElement ele, int i);
	void selectText(WebElement ele, String text);

	
	void switchToWindow(int i);
	
	void sendKeys(WebElement ele , String data);
	
	
	
	
	
}
		
	
	
