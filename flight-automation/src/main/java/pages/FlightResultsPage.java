package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class FlightResultsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public FlightResultsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locator for flight prices
    By flightPrices = By.xpath("//div[contains(@class,'priceSection')]//p[contains(@class,'actual-price')]");

    
      //Fetch flight prices as integers
     
    public List<Integer> getFlightPrices() {
        // Wait until at least one price is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(flightPrices));

        List<WebElement> priceElements = driver.findElements(flightPrices);
        List<Integer> prices = new ArrayList<>();

        for (WebElement e : priceElements) {
            // Remove any non-digit characters like ₹, commas
            String text = e.getText().replaceAll("[^0-9]", "");
            if (!text.isEmpty()) {
                prices.add(Integer.parseInt(text));
            }
        }
        return prices;
    }

    
       //Print cheapest and second cheapest flights
        
       public void printCheapestFlights() {
           List<Integer> prices = getFlightPrices();

           if (prices.size() >= 2) {
               // Sort prices ascending
               Collections.sort(prices);
               System.out.println("Cheapest Flight Price: " + prices.get(0));
               System.out.println("Second Cheapest Flight Price: " + prices.get(1));
           } else if (prices.size() == 1) {
               System.out.println("Only one flight found: " + prices.get(0));
           } else {
               System.out.println("No flights found.");
           }
       }

   
}
