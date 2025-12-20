package com.flightbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PaymentPage extends BasePage {

    private By masterCard = By.cssSelector("input[value='master']");
    private By visaCard = By.cssSelector("input[value='visa']");
    private By cardNumber = By.name("card_number");
    private By expiryMonth = By.name("expiry_month");
    private By expiryYear = By.name("expiry_year");
    private By payNow = By.cssSelector("input[value='Pay now']");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[normalize-space()='Confirmation']")
                )
        );
    }

    public void payByMaster(String number, String month, String year) {
        driver.findElement(masterCard).click();
        driver.findElement(cardNumber).sendKeys(number);
        new Select(driver.findElement(expiryMonth)).selectByVisibleText(month);
        new Select(driver.findElement(expiryYear)).selectByVisibleText(year);
        driver.findElement(payNow).click();
    }
    public void payByVisa(String number, String month, String year) {
        driver.findElement(visaCard).click();
        driver.findElement(cardNumber).sendKeys(number);
        new Select(driver.findElement(expiryMonth)).selectByVisibleText(month);
        new Select(driver.findElement(expiryYear)).selectByVisibleText(year);
        driver.findElement(payNow).click();
    }
}
