package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;


public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        // Explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    By flightsTab = By.xpath("//li[@data-cy='menu_Flights']");
    By fromCityInput = By.id("fromCity");
    By toCityInput = By.id("toCity");
    By searchBtn = By.xpath("//a[text()='Search']");

    
     //Navigate to Flights tab
     
    public void goToFlights() {
        wait.until(ExpectedConditions.elementToBeClickable(flightsTab)).click();
    }

    
     //Enter 'From' city and select from dropdown
     
    public void enterFromCity(String city) {
        driver.findElement(fromCityInput).click();
        driver.findElement(fromCityInput).sendKeys(city);
        // Wait for suggestion and click
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'" + city + "')]"))).click();
    }

    
     //Enter 'To' city and select from dropdown
     
    public void enterToCity(String city) {
        driver.findElement(toCityInput).click();
        driver.findElement(toCityInput).sendKeys(city);
        // Wait for suggestion and click
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'" + city + "')]"))).click();
    }

    
     //Click Search button
     
    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
    }

    
     // close initial popups by clicking anywhere on page
     
    public void closeInitialPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//body"))).click();
    }
    By departureDates = By.xpath("//div[@aria-label]"); // all dates

    public void selectNextMonthDate(String day, String monthYear) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Click the date input to open calendar
        WebElement dateInput = driver.findElement(By.id("departure"));
        wait.until(ExpectedConditions.elementToBeClickable(dateInput)).click();

        // Navigate to next month if needed
        WebElement nextMonthBtn = driver.findElement(By.xpath("//span[@aria-label='Next Month']"));
        wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();

        // Build dynamic XPath based on day and month-year
        String xpath = String.format("//div[contains(@aria-label,'%s') and contains(@aria-label,'%s')]", day, monthYear);

        WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

        // Click using Javascript to avoid interception
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dateElement);
    }


    public void closeCoachmark() {
        try {
            WebElement overlay = driver.findElement(By.cssSelector("span.coachmark"));
            if (overlay.isDisplayed()) {
                overlay.click(); // close popup
            }
        } catch (Exception e) {
            // If popup not present, ignore
        }
    }

    

}
