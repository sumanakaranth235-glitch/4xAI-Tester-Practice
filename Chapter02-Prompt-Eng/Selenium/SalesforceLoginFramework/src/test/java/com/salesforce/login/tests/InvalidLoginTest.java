package com.salesforce.login.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.salesforce.login.base.BaseTest;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLoginWithWrongCredentials() {
        try {
            loginPage.login("wronguser@example.com", "WrongPassword123");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Expected an error message for invalid credentials.");
        } catch (Exception e) {
            Assert.fail("Invalid login test failed: " + e.getMessage());
        }
    }

    @Test
    public void invalidLoginWithEmptyUsername() {
        try {
            loginPage.login("", "WrongPassword123");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Expected a validation error for empty username.");
        } catch (Exception e) {
            Assert.fail("Empty username test failed: " + e.getMessage());
        }
    }

    @Test
    public void invalidLoginWithEmptyPassword() {
        try {
            loginPage.login("validuser@example.com", "");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Expected a validation error for empty password.");
        } catch (Exception e) {
            Assert.fail("Empty password test failed: " + e.getMessage());
        }
    }
}
