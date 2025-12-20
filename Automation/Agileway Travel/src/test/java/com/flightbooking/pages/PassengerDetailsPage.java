package com.flightbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PassengerDetailsPage extends BasePage {

    private By firstName = By.name("passengerFirstName");
    private By lastName = By.name("passengerLastName");
    private By nextButton = By.cssSelector("input[value='Next']");
    private By errorMessage = By.id("flash_alert");


    public PassengerDetailsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        wait.until(ExpectedConditions.urlContains("/passenger"));
    }

    public void enterPassengerDetails(String first, String last) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
    }

    public void enterPassengerDetailsWithEnterKey(String first, String last) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last, Keys.ENTER);
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    public void waitForError() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
    }
}
