package com.salesforce.login.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.salesforce.login.base.BaseTest;

public class ValidLoginTest extends BaseTest {

    @Test
    public void validLoginWithCredentials() {
        try {
            String username = System.getProperty("salesforce.username");
            String password = System.getProperty("salesforce.password");

            Assert.assertNotNull(username, "Salesforce username is not provided.");
            Assert.assertNotNull(password, "Salesforce password is not provided.");

            loginPage.login(username, password);
            wait.until(driver -> !driver.getCurrentUrl().contains("login"));

            Assert.assertFalse(driver.getCurrentUrl().contains("login"), "User is still on the login page after valid login.");
        } catch (Exception e) {
            Assert.fail("Valid login test failed: " + e.getMessage());
        }
    }
}
