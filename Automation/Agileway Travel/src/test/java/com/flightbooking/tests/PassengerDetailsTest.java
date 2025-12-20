package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PassengerDetailsTest extends BaseTest {

    @Test
    public void verifyPassengerDetailsWithValidInputsUsingNextButton() {
        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);
        PassengerDetailsPage passenger = new PassengerDetailsPage(driver);

        login.login("agileway", "test$W1se");

        login.waitForPage();
        flight.selectOneWayTrip();
        flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
        flight.clickContinue();

        flight.waitForPage();
        passenger.enterPassengerDetails("Yousef", "Azzam");
        passenger.clickNext();
passenger.waitForPage();
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/passenger"),
                "Passenger details page did not navigate to payment page"
        );
    }

    @Test
    public void verifyPassengerDetailsWithValidInputsUsingEnterKey() {
        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);
        PassengerDetailsPage passenger = new PassengerDetailsPage(driver);

        login.login("agileway", "test$W1se");

        login.waitForPage();
        flight.selectOneWayTrip();
        flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
        flight.clickContinue();

        flight.waitForPage();
        passenger.enterPassengerDetailsWithEnterKey("Yousef", "Azzam");
passenger.waitForPage();
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/passenger"),
                "Passenger details page did not navigate to payment page"
        );
    }

    @Test
    public void verifyPassengerDetailsWithMissingLastName() {
        {
            LoginPage login = new LoginPage(driver);
            FlightSearchPage flight = new FlightSearchPage(driver);
            PassengerDetailsPage passenger = new PassengerDetailsPage(driver);

            login.login("agileway", "test$W1se");

            login.waitForPage();
            flight.selectOneWayTrip();
            flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
            flight.clickContinue();

            flight.waitForPage();
            passenger.enterPassengerDetails("Yousef", "");
            passenger.clickNext();

            passenger.waitForError();
            Assert.assertTrue(driver.findElement(By.id("flash_alert")).isDisplayed(), "Passenger Details Succeed : System is navigated to payment page");

        }

    }
    @Test
    public void verifyPassengerDetailsWithMissingFirstNameAndLastName() {
        {
            LoginPage login = new LoginPage(driver);
            FlightSearchPage flight = new FlightSearchPage(driver);
            PassengerDetailsPage passenger = new PassengerDetailsPage(driver);

            login.login("agileway", "test$W1se");

            login.waitForPage();
            flight.selectOneWayTrip();
            flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
            flight.clickContinue();

            flight.waitForPage();
            passenger.enterPassengerDetails("", "");
            passenger.clickNext();

            passenger.waitForError();
            Assert.assertTrue(driver.findElement(By.id("flash_alert")).isDisplayed(), "Passenger Details Succeed : System is navigated to payment page");

        }

    }

}
