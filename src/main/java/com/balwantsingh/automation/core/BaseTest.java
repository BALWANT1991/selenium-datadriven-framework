package com.balwantsingh.automation.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.balwantsingh.automation.reports.ExtentManager;
import com.balwantsingh.automation.utils.ScreenshotUtil;
import java.lang.reflect.Method;

public class BaseTest {
	protected WebDriver driver;
	protected final Logger log = LogManager.getLogger(getClass());
	private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();


	@BeforeSuite(alwaysRun = true)
	public void beforeSuite() {
		log.info("===== Test Suite Start =====");
	}

	@BeforeMethod(alwaysRun = true)
	public void setUp(Method method) {
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		driver.get(ConfigManager.get("baseUrl"));
		log.info("Navigated to: {}", ConfigManager.get("baseUrl"));
		// Start Extent test
		test.set(extent.createTest(method.getName()));

	}

	@AfterMethod(alwaysRun = true)
	public void tearDown(ITestResult result) {
	    if (result.getStatus() == ITestResult.FAILURE) {
	        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
	        test.get().log(Status.FAIL, result.getThrowable());
            test.get().addScreenCaptureFromPath(screenshotPath);
	        log.error("Test failed. Screenshot saved at: {}", screenshotPath);
	    }else if (result.getStatus() == ITestResult.SUCCESS) {
            test.get().log(Status.PASS, "Test passed");
        } else {
            test.get().log(Status.SKIP, "Test skipped");
        }

	    DriverFactory.quitDriver();
	}


	@AfterSuite(alwaysRun = true)
	public void afterSuite() {
		extent.flush(); // ✅ Generate the HTML report
		log.info("===== Test Suite End =====");
	}
}