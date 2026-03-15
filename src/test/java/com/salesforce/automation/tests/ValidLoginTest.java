package com.salesforce.automation.tests;

import com.salesforce.automation.base.BaseTest;
import com.salesforce.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidLoginTest extends BaseTest {
    @Test
    public void testValidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("valid.user@salesforce.com", "password123");
            Assert.assertTrue(driver.getCurrentUrl().contains("home"), "Login failed for valid user");
        } catch (Exception e) {
            Assert.fail("Valid login test encountered an exception", e);
        }
    }
}
