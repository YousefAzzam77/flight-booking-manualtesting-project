package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.BasePage;
import com.flightbooking.pages.LoginPage;
import net.bytebuddy.asm.Advice;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;


public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginWithValidCredentialsUsingSignInButton() {
        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("agileway", "test$W1se");
        loginpage.waitForPage();
        Assert.assertTrue(driver.getCurrentUrl().contains("/flights"), "Login failed: User not redirected to flight search page");
    }

    @Test
    public void verifyLoginWithValidCredentialsUsingEnterKey() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.loginWithEnterKey("agileway", "test$W1se");
        loginpage.waitForPage();
        Assert.assertTrue(driver.getCurrentUrl().contains("/flights"), "Login failed: User not redirected to flight search page");
    }

    @Test
    public void verifyLoginWithInValidUserName() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("invalid", "test$W1se");
        loginpage.waitForError();
        Assert.assertTrue(loginpage.isErrorDisplayed(), "Login Succeed: User redirected to flight search page");
    }

    @Test
    public void verifyLoginWithInValidPassword() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("agileway", "invalid");
        loginpage.waitForError();
        Assert.assertTrue(loginpage.isErrorDisplayed(), "Login Succeed: User redirected to flight search page");
    }

    @Test
    public void verifyLoginWithInValidUserNameAndPassword() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("invalid", "invalid");
        loginpage.waitForError();
        Assert.assertTrue(loginpage.isErrorDisplayed(), "Login Succeed: User redirected to flight search page");
    }

    @Test
    public void verifyLoginWithEmptyUserName() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("", "test$W1se");
        loginpage.waitForError();
        Assert.assertTrue(loginpage.isErrorDisplayed(), "Login Succeed: User redirected to flight search page");
    }

    @Test
    public void verifyLoginWithEmptyPassword() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("invalid", "");
        loginpage.waitForError();
        Assert.assertTrue(loginpage.isErrorDisplayed(), "Login Succeed: User redirected to flight search page");
    }

    @Test
    public void verifyLoginWithEmptyUserNameAndPassword() {

        LoginPage loginpage = new LoginPage(driver);
        loginpage.login("", "");
        loginpage.waitForError();
        Assert.assertTrue(loginpage.isErrorDisplayed(), "Login Succeed: User redirected to flight search page");
    }

}




