package base;

import java.lang.reflect.Method;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod
	public void setUp(Method method) {
		//Reports
		extent = ExtentManager.getInstance();
		//
		test = extent.createTest(method.getName());
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
		page.setDefaultTimeout(4000);
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		//Reporting logic
		if(result.getStatus()==ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			//Capture and attach Screenshot
			String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
			String userDir = System.getProperty("user.dir");
			String absolutePath = userDir + "/" + screenshotPath;
			test.addScreenCaptureFromPath(absolutePath); 
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			test.pass("Test Passed");
		}else {
			test.skip("Test Skipped");
		}
		extent.flush();
		//Browser cleanup
		if (browser != null)
			browser.close();
		if (playwright != null)
			playwright.close();
	}
}
