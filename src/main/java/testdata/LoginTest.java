package testdata;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import initialization.DriverManager;
import pages.LoginPage;
import utilities.LoggerUtil;


public class LoginTest {

	@BeforeMethod

	public void intialSetup() {

		LoggerUtil.info("Setting up test...");

		DriverManager.getDriver().manage().window().maximize();

		DriverManager.getDriver().manage().deleteAllCookies();

	}

	@AfterMethod

	public void tearDown() {

		DriverManager.quitDriver();

		LoggerUtil.info("Finishing test.");

	}
	

	@Test


	public void LoginIntoApplication() {

		LoginPage loginPage = new LoginPage();

		loginPage.navigateToLoginPage();

		loginPage.login();

	}
}


