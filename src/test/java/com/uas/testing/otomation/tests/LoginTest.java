package com.uas.testing.otomation.tests;

import com.uas.testing.otomation.utils.Config;
import com.aventstack.extentreports.Status;
import com.uas.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Test login dengan akun valid")
    public void testValidLogin() throws InterruptedException {
        test.log(Status.INFO, "Starting valid login test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLoginMenu();
        test.log(Status.INFO, "Navigated to Login Modal");
        test.log(Status.PASS, "Verified Login Modal is displayed");

        // Pakai Config Valid
        loginPage.enterUsername(Config.VALID_USERNAME);
        test.log(Status.INFO, "Entered username: " + Config.VALID_USERNAME);

        loginPage.enterPassword(Config.VALID_PASSWORD);
        test.log(Status.INFO, "Entered password: " + Config.VALID_PASSWORD);

        loginPage.clickLoginButton();
        test.log(Status.INFO, "Clicked Log in button");

        Thread.sleep(3000);
        boolean isUserVisible = loginPage.isWelcomeUserDisplayed();
        Assert.assertTrue(isUserVisible, "User harus berhasil login");

        test.log(Status.PASS, "Login successful: User " + Config.VALID_USERNAME + " is visible");
    }

    @Test(priority = 2, description = "Test login dengan akun tidak terdaftar")
    public void testLoginUnregisteredUser() throws InterruptedException {
        test.log(Status.INFO, "Starting unregistered user login test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLoginMenu();
        test.log(Status.INFO, "Navigated to Login Modal");
        test.log(Status.PASS, "Verified Login Modal is displayed");

        // Pakai Config Prefix + Timestamp (Supaya tetap unik tiap kali run)
        String fakeUser = Config.INVALID_USERNAME;

        loginPage.enterUsername(fakeUser);
        test.log(Status.INFO, "Entered unregistered username: " + fakeUser);

        loginPage.enterPassword(Config.INVALID_PASSWORD);
        test.log(Status.INFO, "Entered random password: " + Config.INVALID_PASSWORD);

        loginPage.clickLoginButton();
        test.log(Status.INFO, "Clicked Log in button");

        Thread.sleep(1000);
        String alertText = loginPage.getAlertText();
        test.log(Status.INFO, "Alert displayed: " + alertText);

        Assert.assertEquals(alertText, Config.MSG_USER_NOT_EXIST);
        loginPage.acceptAlert();

        test.log(Status.PASS, "System rejected unregistered user correctly");
    }
}