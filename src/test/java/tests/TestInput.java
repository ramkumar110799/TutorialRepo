package tests;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Base.BaseClass;
import Base.SeleniumBase;
import pages.PageInput;
import utils.GetData;

public class TestInput extends BaseClass {
	
	Logger logger = Logger.getLogger(TestInput.class);
	
	PageInput pi ;
	SeleniumBase base = new SeleniumBase();
	
	
	@BeforeMethod
	public void setup() {
	pi = new PageInput(driver);
	}
	
	@Test(priority = 0)
	public void ClickEdit() {
		Assert.assertTrue(pi.InputEdit.isEnabled(), "edit button should be enabled");
		pi.InputEdit.click();		
		
	}
	
	@Test(dataProvider = "getData", dataProviderClass = GetData.class, priority = 1)
	public void enteringName(String name) {
		test= report.createTest("Entering Name from Excel");
		test.assignAuthor("Ramkumar");
		pi.EnterName.sendKeys(name);
		test.log(Status.INFO, "Datas eneterd from EXCEL");
		logger.info("Name Entered from Excel");
		String actual = pi.EnterName.getText();
		logger.info("Getting the text of the data");
		System.out.println(actual);
		logger.info("Printing the name of the data");
		pi.EnterName.clear();
		test.log(Status.PASS, "Name entered and cleared");
		//String actual = pi.EnterName.getAttribute("value");
		//System.out.println(actual);
		
		
		
//		pi.EnterName.sendKeys(pro.getProperty("name"));
//		String actual=  pi.EnterName.getAttribute("value");
//		Assert.assertEquals(actual, "ramkumar");
		
	}
	
	@Test(priority = 2)
	public void getTextandAppendName() { 
		test = report.createTest("APPENDING Name");
	String textPresent = 	pi.Appendtext.getText();
	test.log(Status.INFO, "getted the text already present");
	System.out.println(textPresent);
	logger.info("Getting the actual text");

//	pi.Appendtext.clear();
	test.log(Status.INFO, "Cleared the already present text and append the new Text");
	base.sendKeys(pi.Appendtext , pro.getProperty("appendname"));
	logger.info("Clearing and sending the new name");

	String afterAppendText = pi.Appendtext.getAttribute("value");
	test.log(Status.INFO, "Verifying the text");
	Assert.assertEquals(afterAppendText, "ramkumar Ravi" );
	logger.info("Verifing thSe data");
	test.log(Status.PASS, "verified entered name is same as ramkumar Ravi");
	//Assert.ass
	
	}
	
	
	@Test(priority = 3)
	public void testGetText() {
		String textPresentInTheBox = pi.GetText.getAttribute("value");
		System.out.println(textPresentInTheBox);
		Assert.assertEquals(textPresentInTheBox , "ortonikc");
	}

	
	@Test(priority = 4)
	public void testClearText() {
		pi.ClearText.clear();
		String ExpextedClearText = pi.ClearText.getAttribute("value");
		String ActualClearText ="";
		Assert.assertEquals(ActualClearText, ExpextedClearText);
		
	}
	
	
	@Test(priority = 5)
	public void testDisabled() {
		boolean isDisbaled = pi.clickable.isEnabled();
		System.out.println(isDisbaled);
		
		Assert.assertEquals(isDisbaled, false);
		
	}
	@Test(priority = 6)
	public void testReadOnly() {
		
	String Read = 	pi.ReadOnly.getAttribute("readonly");
	System.out.println(Read);
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}