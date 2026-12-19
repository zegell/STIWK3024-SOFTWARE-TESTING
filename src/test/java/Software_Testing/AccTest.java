package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class AccTest {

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
    @DisplayName("STC-ACC-01: Create accessory with valid name")
    void testSTCACC01() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse");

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
        searchBox.sendKeys("Mouse");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        // Verify name input
        assertEquals(
                "Wireless Mouse",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Accessory name should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/accessories"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-ACC-02: Verify system rejects empty accessory name")
    void testSTCLCS02() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.clear();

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
        searchBox.sendKeys("Mouse");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 2: Name field should fail HTML validation
        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        accessoryName
                ),
                "Empty license name should fail form validation"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
                "User should remain on the component creation form"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-ACC-08: Verifying system rejects value below minimum")
    void testSTCACC09() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("VXE R1 PRO");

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
        searchBox.sendKeys("Mouse");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("-1");

        // Verify name input
        assertEquals(
                "VXE R1 PRO",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Accessory name should contain valid input"
        );

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 2: qty field should fail HTML validation
        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        quantity
                ),
                "Invalid negative seat should fail form validation"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
                "User should remain on the component creation form"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-ACC-16: Verifying system rejects alphabetical input for unit cost")
    void testSTCACC16() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("VXE R1 PRO V2");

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
        searchBox.sendKeys("Mouse");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement unitCost = driver.findElement(By.name("purchase_cost"));
        unitCost.clear();
        unitCost.sendKeys("fifty");

        // Verify name input
        assertEquals(
                "VXE R1 PRO V2",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Accessory name should contain valid input"
        );

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 2: qty field should fail HTML validation
        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        unitCost
                ),
                "Invalid negative seat should fail form validation"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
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