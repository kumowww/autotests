package tests;

import java.net.URL;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExampleTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String SEARCH_QUERY = "Selenium WebDriver";

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testHomePageTitle() {
        driver.get(searchPageUrl());
        String actualTitle = driver.getTitle();
        assertEquals("Autotest Search", actualTitle);
    }

    @Test
    public void testSearchFunctionality() {
        driver.get(searchPageUrl());

        WebElement searchInput = driver.findElement(By.cssSelector("input[name='q']"));
        searchInput.sendKeys(SEARCH_QUERY);

        WebElement searchButton = driver.findElement(By.cssSelector("button[type='submit']"));
        searchButton.click();

        WebElement firstResult = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search-result"))
        );
        assertTrue(firstResult.isDisplayed());
        assertEquals("Results for: " + SEARCH_QUERY, firstResult.getText());
    }

    private String searchPageUrl() {
        URL resource = getClass().getResource("/search.html");
        assertNotNull(resource, "Search page test fixture is missing.");
        return resource.toExternalForm();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}