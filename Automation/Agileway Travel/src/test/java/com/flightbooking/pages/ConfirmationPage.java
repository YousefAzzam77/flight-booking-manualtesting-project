package com.flightbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ConfirmationPage extends BasePage {

    private By bookingNumber = By.id("booking_number");
    private By passengerLabel = By.xpath("//label[contains(text(),'Passenger Details:')]");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isBookingConfirmed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bookingNumber));
        return driver.findElement(bookingNumber).isDisplayed();
    }

    public String getPassengerName() {
        return driver.findElement(passengerLabel)
                .getText()
                .replace("Passenger Details:", "")
                .trim();
    }
}
