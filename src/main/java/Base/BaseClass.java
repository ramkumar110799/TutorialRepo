package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class BaseClass extends SeleniumBase {

	public Properties pro = null;
	
	Logger logger = Logger.getLogger(BaseClass.class);
	
	public ExtentReports report = null;
	public ExtentTest test = null;
	
	public void initializeExtentReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
		report = new ExtentReports();
		report.attachReporter(spark);
		
		
	}
	
		
	public void loadPropertyFile() throws IOException  {
		FileInputStream fis = new FileInputStream("config.properties");  
		pro = new Properties();
		pro.load(fis);

	}  
  

	@BeforeSuite
	public void browserOpen() throws IOException {
		initializeExtentReport();
		test = report.createTest("Opening Browser");
		test.assignAuthor("Ramkumar");
		PropertyConfigurator.configure("log4j.properties");
		loadPropertyFile();
		test.log(Status.INFO, "Browser get initialized");
		browser(pro.getProperty("browser"));
		logger.info("Broweser get initialized");
		driver.get(pro.getProperty("url"));
		test.log(Status.INFO, "Browser get Navigated to the Expected URL");

		logger.info("Navigated to the URL");
		test.log(Status.PASS, "URL opened successfully");






	}

	@AfterSuite
	public void tearDown() {
		test =report.createTest("Closing Browser");
		test.assignAuthor("Ramkumar");
		driver.quit();
		test.log(Status.PASS, "Browser quitted successfully");
		logger.info("Browser get closed");
	
		
		report.flush();


	}



}
