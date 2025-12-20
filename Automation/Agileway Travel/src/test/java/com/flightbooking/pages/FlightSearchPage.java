package com.flightbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FlightSearchPage extends BasePage {

    private By oneWay = By.cssSelector("input[value='oneway']");
    private By returnTrip = By.cssSelector("input[value='return']");
    private By fromPort = By.name("fromPort");
    private By toPort = By.name("toPort");
    private By departDay = By.name("departDay");
    private By departMonth = By.name("departMonth");
    private By returnDay = By.name("returnDay");
    private By returnMonth = By.name("returnMonth");
    private By continueButton = By.cssSelector("input[value='Continue']");

    public FlightSearchPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPage() {
        wait.until(ExpectedConditions.urlContains("/select_date"));
    }

    public void selectOneWayTrip() {
        driver.findElement(oneWay).click();
    }

    public void selectReturnTrip() {
        driver.findElement(returnTrip).click();
    }

    public void searchOneWayFlight(String from, String to, String day, String month) {
        new Select(driver.findElement(fromPort)).selectByVisibleText(from);
        new Select(driver.findElement(toPort)).selectByVisibleText(to);
        new Select(driver.findElement(departDay)).selectByVisibleText(day);
        new Select(driver.findElement(departMonth)).selectByVisibleText(month);
        driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
    }
    public void searchReturnFlight(String from, String to, String DepartDay, String DepartMonth, String ReturnDay, String ReturnMonth) {
        new Select(driver.findElement(fromPort)).selectByVisibleText(from);
        new Select(driver.findElement(toPort)).selectByVisibleText(to);
        new Select(driver.findElement(departDay)).selectByVisibleText(DepartDay);
        new Select(driver.findElement(departMonth)).selectByVisibleText(DepartMonth);
        new Select(driver.findElement(returnDay)).selectByVisibleText(ReturnDay);
        new Select(driver.findElement(returnMonth)).selectByVisibleText(ReturnMonth);
        driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
    }



    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
}
