package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.FlightResultsPage;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;

public class FlightBookingTest extends BaseTest {

    @Test
    public void searchFlightsAndOpenGoogle() throws InterruptedException {
        HomePage home = new HomePage(driver);
      
        FlightResultsPage results = new FlightResultsPage(driver);
        home.closeCoachmark(); 
        // Go to Flights
        home.goToFlights();  

        // Enter source and destination
        home.enterFromCity("Bengaluru");
        home.enterToCity("Delhi");
        
     // Example: 27th December 2025
        home.selectNextMonthDate("27", "Dec 2025");

       

        //  Click search
        home.clickSearch();

        //  Wait for results and print cheapest flights
        Thread.sleep(5000); // small static wait, or use better wait in real scenario
        results.printCheapestFlights();

        // 6 Open new tab and go to Google
        ((JavascriptExecutor) driver).executeScript("window.open('https://www.google.com','_blank');");
        // Switch to new tab
        List<String> tabs = new java.util.ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        System.out.println("Navigated to Google: " + driver.getTitle());
    }
}
