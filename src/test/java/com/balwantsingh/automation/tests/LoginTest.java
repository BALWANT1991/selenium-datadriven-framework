package com.balwantsingh.automation.tests;

import com.balwantsingh.automation.core.BaseTest;
import com.balwantsingh.automation.core.ConfigManager;
import com.balwantsingh.automation.pages.HomePage;
import com.balwantsingh.automation.pages.LoginPage;
import com.balwantsingh.automation.utils.TestDataUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@Test(dataProvider = "loginData", dataProviderClass = TestDataUtil.class)
	public void loginScenarios(String username, String password, String expectedOutcome) {
		int explicit = ConfigManager.getInt("explicitWait");
		LoginPage login = new LoginPage(driver, explicit);

		login.enterUsername(username).enterPassword(password).clickLogin();

		if ("You logged into a secure area!".equalsIgnoreCase(expectedOutcome)) {
			HomePage home = new HomePage(driver);
			Assert.assertTrue(home.isLoaded(), "Home page should be loaded after successful login");
			login.clickOnLogoutButton();

		} else if ("Your username is invalid!".equalsIgnoreCase(expectedOutcome)) {
			String err = login.getErrorMessage();
			Assert.assertNotNull(err, "Error message should be displayed");
		}

		else {
			Assert.fail("Unknown expectedOutcome: " + expectedOutcome);
		}
	}
}
