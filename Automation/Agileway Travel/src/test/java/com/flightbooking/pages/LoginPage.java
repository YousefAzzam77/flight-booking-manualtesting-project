package com.flightbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private By username = By.id("username");
    private By password = By.id("password");
    private By signInButton = By.name("commit");
    private By errorMessage = By.id("flash_alert");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(signInButton).click();
    }

    public void loginWithEnterKey(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass + Keys.ENTER);
    }

    public boolean isErrorDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }

    public void waitForPage() {
        wait.until(ExpectedConditions.urlContains("/flights"));
    }

    public void waitForError() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
    }
}
