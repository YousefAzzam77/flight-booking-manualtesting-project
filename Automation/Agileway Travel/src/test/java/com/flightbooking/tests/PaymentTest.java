package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {

    @Test
    public void verifyPaymentWithMasterCard() {
        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);
        PassengerDetailsPage passenger = new PassengerDetailsPage(driver);
        PaymentPage payment = new PaymentPage(driver);
        ConfirmationPage confirmation = new ConfirmationPage(driver);

        login.login("agileway", "test$W1se");

        login.waitForPage();
        flight.selectOneWayTrip();
        flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
        flight.clickContinue();

        flight.waitForPage();
        passenger.enterPassengerDetails("Yousef", "Azzam");
        passenger.clickNext();

        passenger.waitForPage();
        payment.payByMaster("4568 2141 2357 1098", "02", "2027");
        payment.waitForPage();
        Assert.assertTrue(
                confirmation.isBookingConfirmed(),
                "Booking confirmation not displayed"
        );
    }

    @Test
    public void verifyPaymentWithVisaCard() {
        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);
        PassengerDetailsPage passenger = new PassengerDetailsPage(driver);
        PaymentPage payment = new PaymentPage(driver);
        ConfirmationPage confirmation = new ConfirmationPage(driver);

        login.login("agileway", "test$W1se");

        login.waitForPage();
        flight.selectOneWayTrip();
        flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
        flight.clickContinue();

        flight.waitForPage();
        passenger.enterPassengerDetails("Yousef", "Azzam");
        passenger.clickNext();

        passenger.waitForPage();
        payment.payByVisa("4568 2141 2357 1098", "02", "2027");
        payment.waitForPage();
        Assert.assertTrue(
                confirmation.isBookingConfirmed(),
                "Booking confirmation not displayed"
        );
    }
}
