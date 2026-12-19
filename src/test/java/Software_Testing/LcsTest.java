package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class LcsTest {


    private WebDriver driver;
    private WebDriverWait wait;

    //private String baseUrl = System.getenv("http://localhost:8000");
    private String baseUrl = "http://localhost:8000";
    private String username = "[USERNAME]";
    private String password = "[YOURPASS]";

    @BeforeEach
    void setUp() {

        driver = new FirefoxDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(5)
        );

        driver.get(baseUrl);

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("username")
        )).sendKeys(username);

        driver.findElement(By.id("password-field")).sendKeys(password);

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();
    }

    @Test
    @Order(1)
    @DisplayName("STC-LCS-01: Create component with valid name")
    void testSTCLCS01() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Microsoft Office 365");

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Misc Software");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        try {
            WebElement quantity = driver.findElement(By.name("seats"));
            quantity.clear();
            quantity.sendKeys("1");
        } catch (NoSuchElementException e) {
            // Quantity field is not present on this form
        }

        // Verify name input
        assertEquals(
                "Microsoft Office 365",
                driver.findElement(By.id("name")).getAttribute("value"),
                "License name should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/licenses"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Microsoft Office 365']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-LCS-02: Create license with empty name")
    void testSTCLCS02() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.clear();

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Misc Software");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        try {
            WebElement quantity = driver.findElement(By.name("seats"));
            quantity.clear();
            quantity.sendKeys("1");
        } catch (NoSuchElementException e) {
            // Quantity field is not present on this form
        }

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 2: Name field should fail HTML validation
        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        licenseName
                ),
                "Empty license name should fail form validation"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-LCS-07: Create license with valid positive integer number")
    void testSTCLCS07() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Microsoft Office 2024");

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Misc Software");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        try {
            WebElement quantity = driver.findElement(By.name("seats"));
            quantity.clear();
            quantity.sendKeys("25");
        } catch (NoSuchElementException e) {
            // Quantity field is not present on this form
        }

        // Verify name input
        assertEquals(
                "Microsoft Office 2024",
                driver.findElement(By.id("name")).getAttribute("value"),
                "License name should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/licenses"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Microsoft Office 365']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-LCS-08: Create license with invalid negative integer number")
    void testSTCLCS08() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Microsoft Office 2024");

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Misc Software");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("-5");

        // Verify name input
        assertEquals(
                "Microsoft Office 2024",
                driver.findElement(By.id("name")).getAttribute("value"),
                "License name should contain valid input"
        );

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 2: Seats field should fail HTML validation
        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        seats
                ),
                "Invalid negative seat should fail form validation"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
