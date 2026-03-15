package com.salesforce.automation.tests;

import com.salesforce.automation.base.BaseTest;
import com.salesforce.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {
    @Test
    public void testInvalidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("jant@gmail", "jan123");
            String actualError = loginPage.getErrorMessageText();
            Assert.assertTrue(actualError.contains("check your username and password"), "Error message mismatch");
        } catch (Exception e) {
            Assert.fail("Invalid login test encountered an exception", e);
        }
    }
}
