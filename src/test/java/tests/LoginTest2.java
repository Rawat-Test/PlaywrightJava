package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest{

	@Test
	public void loginTest1() {
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);
		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		loginPage.addUsername("Admin");
		test.info("Adding user name");
		loginPage.addPassword("admin123");
		loginPage.clickLoginButton();
		homePage.clickTimeLink();
		test.info("All steps done");
	}

	@Test
	public void loginTest2() {
		test.skip("skipping this test");
		throw new SkipException("Skippin this test");
		
	}
	@Test
	public void loginTest3() {
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);
		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		loginPage.addUsername("Admin");
		test.info("Adding user name");
		loginPage.addPassword("admin123");
		loginPage.clickLoginButton();
		homePage.clickTimeLink();
	}
}