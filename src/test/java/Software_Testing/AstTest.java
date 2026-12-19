package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class AstTest {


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
    @DisplayName("STC-AST-03: Create accessory with valid name")
    void testSTCAST03() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST001");

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Laptop - Lenovo Legion Slim 5");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#status_select_id + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement status = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        status.sendKeys("Ready to Deploy");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Ready to Deploy')]")
        )).click();

        // Verify name input
        assertEquals(
                "AST001",
                driver.findElement(By.name("asset_tags[1]")).getAttribute("value"),
                "Asset tag should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/hardware"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST001 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST001']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-AST-06: Verifying the acceptance of alphanumberic characters for serial number")
    void testSTCAST06() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST006");


        WebElement serials = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serials[1]")
                )
        );

        serials.sendKeys("SN-987654A");

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Laptop - Lenovo Legion Slim 5");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#status_select_id + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement status = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        status.sendKeys("Ready to Deploy");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Ready to Deploy')]")
        )).click();

        // Verify name input
        assertEquals(
                "SN-987654A",
                driver.findElement(By.name("serials[1]")).getAttribute("value"),
                "Asset tag should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/hardware"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST006 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST006']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-AST-14: Verifying the acceptance of alphanumerical characters for asset name")
    void testSTCAST14() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        // Step 3: Enter a valid component name
        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST014");

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        searchBox.sendKeys("Laptop - Lenovo Legion Slim 5");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

        // Step 1: Click the visible Select2 Category dropdown
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#status_select_id + .select2-container")
        )).click();

        // Step 2: Wait for the search field
        WebElement status = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        // Step 3: Search for the category
        status.sendKeys("Ready to Deploy");

        // Step 4: Select the matching category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Ready to Deploy')]")
        )).click();

        // Click Optional Information to expand the section
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement assetName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("name")
                )
        );

        assetName.sendKeys("Dell Laptop 01");

        // Verify name input
        assertEquals(
                "Dell Laptop 01",
                driver.findElement(By.name("name")).getAttribute("value"),
                "Asset name should contain valid input"
        );

        // Submit form afterward

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        // Expected Result 2: Component is saved
        wait.until(ExpectedConditions.urlContains("/hardware"));

        // Expected Result 3: Redirect to component list
        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        // Expected Result 4: Success alert popup
        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST014 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        // Verify the component appears in the list
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST014']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }


    @Test
    @Order(4)
    @DisplayName("STC-AST-17: Verifying the rejection of below minimum value for warranty")
    void testSTCAST17() {

        // Step 1: Click Components in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        // Step 3: Enter a valid asset tag
        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST017");

        // Step 4: Select Model
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        searchBox.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

        // Step 5: Select Status
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#status_select_id + .select2-container")
        )).click();

        WebElement status = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        status.sendKeys("Ready to Deploy");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Ready to Deploy')]")
        )).click();

        // Step 6: Click Optional Information to expand the section
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        // Step 7: Enter invalid negative warranty
        WebElement warranty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("warranty_months")
                )
        );

        warranty.clear();
        warranty.sendKeys("-1");

        // Verify warranty input
        assertEquals(
                "-1",
                warranty.getAttribute("value"),
                "Warranty should contain invalid input"
        );

        // Step 8: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result: Asset creation should be rejected
        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "Asset creation should be rejected when warranty is negative"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}