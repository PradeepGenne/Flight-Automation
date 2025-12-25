package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get("https://www.makemytrip.com/");

        // Add implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Handle popup by clicking anywhere on page
        Actions actions = new Actions(driver);
        actions.moveByOffset(10, 10).click().perform();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
