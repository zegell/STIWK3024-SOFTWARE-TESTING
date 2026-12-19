package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ComTest {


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
    @DisplayName("STC-COM-01: Create component with valid name")
    void testSTCCOM01() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 1");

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
        searchBox.sendKeys("Test Category 1");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Category 1')]")
        )).click();

        // Step 4: Fill other required fields if necessary
        // Example: Quantity, if required by your Snipe-IT form
        try {
            WebElement quantity = driver.findElement(By.name("qty"));
            quantity.clear();
            quantity.sendKeys("1");
        } catch (NoSuchElementException e) {
            // Quantity field is not present on this form
        }

        // Verify name input
        assertEquals(
                "Test Name 1",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/components"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 1']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-COM-02: Create component with empty name")
    void testSTCCOM02() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        // Step 3: Leave component name empty
        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.clear();

        // Step 4: Select a category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        searchBox.sendKeys("Test Category 1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Category 1')]")
        )).click();

        // Step 5: Fill quantity if available
        try {
            WebElement quantity = driver.findElement(By.name("qty"));
            quantity.clear();
            quantity.sendKeys("1");
        } catch (NoSuchElementException e) {
            // Quantity field is not present
        }

        // Expected Result 1: Component name remains empty
        assertEquals(
                "",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should remain empty"
        );

        // Expected Result 2: Name field should fail HTML validation
        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        componentName
                ),
                "Empty component name should fail form validation"
        );

        // Step 6: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 3: Form submission should be blocked
        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        // Expected Result 4: Component name should still be empty
        assertEquals(
                "",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component should not be created with an empty name"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-COM-25: Create component with decimal quantity")
    void testSTCCOM25() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        // Step 3: Enter component name
        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.clear();
        componentName.sendKeys("Test Name 25");

        // Step 4: Select a category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        searchBox.sendKeys("Test Category 1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Category 1')]")
        )).click();

        // Step 5: Enter decimal quantity
        WebElement quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("qty")
                )
        );

        quantity.clear();
        quantity.sendKeys("10.5");

        // Step 6: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 1: Invalid component quantity
        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        // Expected Result 2: Component is not saved into the database
        assertFalse(
                driver.getPageSource().contains("Test Name 25"),
                "Component with decimal quantity should not be created"
        );

        // Expected Result 3: Display error message
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Please enter a valid number')]")
                )).isDisplayed(),
                "Error message 'Please enter a valid number' should be displayed"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-COM-25: Create component with decimal quantity")
    void testSTCCOM26() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        // Step 3: Enter component name
        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.clear();
        componentName.sendKeys("Test Name 26");

        // Step 4: Select a category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        searchBox.sendKeys("Test Category 1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Category 1')]")
        )).click();

        // Step 5: Enter decimal quantity
        WebElement quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("qty")
                )
        );

        quantity.clear();
        quantity.sendKeys("ABC");

        // Step 6: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 1: Invalid component quantity
        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        // Expected Result 2: Component is not saved into the database
        assertFalse(
                driver.getPageSource().contains("Test Name 26"),
                "Component with alphabet input should not be created"
        );

        // Expected Result 3: Display error message
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Please enter a valid number')]")
                )).isDisplayed(),
                "Error message 'Please enter a valid number' should be displayed"
        );
    }


    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

