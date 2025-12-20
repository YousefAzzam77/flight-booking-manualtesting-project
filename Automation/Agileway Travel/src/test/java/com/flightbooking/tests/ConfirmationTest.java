package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ConfirmationTest extends BaseTest {

    @Test
    public void verifyPassengerNameOnConfirmationPage() {

        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);
        PassengerDetailsPage passenger = new PassengerDetailsPage(driver);
        PaymentPage payment = new PaymentPage(driver);
        ConfirmationPage confirmation = new ConfirmationPage(driver);

        String firstName = "Yousef";
        String lastName = "Azzam";

        login.login("agileway", "test$W1se");

        login.waitForPage();
        flight.selectOneWayTrip();
        flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
        flight.clickContinue();

        flight.waitForPage();
        passenger.enterPassengerDetails(firstName, lastName);
        passenger.clickNext();

        passenger.waitForPage();
        payment.payByMaster("4568 2141 2357 1098", "02", "2027");
        payment.waitForPage();

        Assert.assertEquals(
                confirmation.getPassengerName(),
                firstName + " " + lastName,
                "Passenger name mismatch on confirmation page"
        );
    }
}
