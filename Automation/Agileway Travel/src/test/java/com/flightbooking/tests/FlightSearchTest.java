package com.flightbooking.tests;

import com.flightbooking.base.BaseTest;
import com.flightbooking.pages.FlightSearchPage;
import com.flightbooking.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightSearchTest extends BaseTest {

    @Test
    public void verifyFlightSearchWithOneWayTrip() {
        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);

        login.login("agileway", "test$W1se");

        login.waitForPage();
        flight.selectOneWayTrip();
        flight.searchOneWayFlight("New York", "Sydney", "02", "January 2026");
        flight.clickContinue();
        flight.waitForPage();
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/select_date"),
                "User not navigated to passenger details page"
        );
    }

    @Test
    public void verifyFlightSearchWithReturnTrip() {
        LoginPage login = new LoginPage(driver);
        FlightSearchPage flight = new FlightSearchPage(driver);

        login.login("agileway", "test$W1se");
        login.waitForPage();
        flight.selectReturnTrip();

        flight.searchReturnFlight("New York", "Sydney", "02", "January 2026", "10", "July 2026");
        flight.clickContinue();
        flight.waitForPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/select_date"),
                "User not navigated to passenger details page"
        );
    }
}
