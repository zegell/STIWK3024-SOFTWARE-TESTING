package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Disabled
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class AccTest {

    private WebDriver driver;
    private WebDriverWait wait;

    //private String baseUrl = System.getenv("http://localhost:8000");
    private String baseUrl = "http://localhost:8000";
    private String username = "admin";
    private String password = "S1gn@lis";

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        assertEquals(
                "Wireless Mouse",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Accessory name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.clear();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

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
    @DisplayName("STC-ACC-03: Create accessory with duplicate name")
    void testSTCACC03() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        assertEquals(
                "Wireless Mouse",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Accessory name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-ACC-04: Select a valid accessory category")
    void testSTCACC04() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 4");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        assertEquals(
                "Wireless Mouse 4",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Accessory name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 4']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(5)
    @DisplayName("STC-ACC-05: Rejects creation without a category")
    void testSTCACC05() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 5");

        assertNotEquals(
                "Wireless Mouse",
                driver.findElement(By.cssSelector("#category_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='This field is required']")
                )).isDisplayed(),
                "Error 'This field is required' should be displayed"
        );
    }

    @Test
    @Order(6)
    @DisplayName("STC-ACC-06: Create an accessory with a valid manufacturer")
    void testSTCACC06() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 6");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#manufacturer_id_select + .select2-container")
        )).click();

        WebElement manufacturer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        manufacturer.sendKeys("Logitech");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Logitech')]")
        )).click();

        assertEquals(
                "Logitech",
                driver.findElement(By.cssSelector("#manufacturer_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 6']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(7)
    @DisplayName("STC-ACC-07: Create an accessory with a without manufacturer")
    void testSTCACC07() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 7");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        assertNotEquals(
                "Logitech",
                driver.findElement(By.cssSelector("#manufacturer_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 7']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(8)
    @DisplayName("STC-ACC-08: Verifying the acceptance of minimum valid quantity")
    void testSTCACC08() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 8");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("0");

        assertEquals(
                "0",
                driver.findElement(By.id("qty")).getAttribute("value"),
                "Component quantity should contain 1"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 8']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(9)
    @DisplayName("STC-ACC-09: Verifying the rejection of below minimum valid quantity")
    void testSTCACC09() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 9");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("-1");

        assertEquals(
                "-1",
                driver.findElement(By.id("qty")).getAttribute("value"),
                "Component quantity should contain -1"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
                "User should be remain in the form"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Please enter a value greater than or equal to 0.')]")
                )
        );
    }

    @Test
    @Order(10)
    @DisplayName("STC-ACC-10: Verifying the acceptance of above minimum valid quantity")
    void testSTCACC10() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 10");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "1",
                driver.findElement(By.id("qty")).getAttribute("value"),
                "Component quantity should contain 1"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 8']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(11)
    @DisplayName("STC-ACC-11: Verifying the acceptance of no quantity input")
    void testSTCACC11() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 11");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();

        assertEquals(
                "",
                driver.findElement(By.id("qty")).getAttribute("value"),
                "Component quantity should contain -1"
        );

        assertTrue(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        quantity
                ),
                "Empty quantity should not fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 11']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(12)
    @DisplayName("STC-ACC-12: Verifying the acceptance of valid purchase date")
    void testSTCACC12() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 12");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement purchaseDate = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("purchase_date")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = '2026-12-06';" +
                        "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                        "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                purchaseDate
        );

        assertEquals(
                "2026-12-06",
                driver.findElement(By.id("purchase_date")).getAttribute("value"),
                "Purchase date should be 06/12/2026"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 12']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(13)
    @DisplayName("STC-ACC-13: Verifying the acceptance of empty purchase date")
    void testSTCACC13() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 13");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement purchaseDate = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("purchase_date")
                )
        );

        purchaseDate.clear();

        assertEquals(
                "",
                driver.findElement(By.id("purchase_date")).getAttribute("value"),
                "Purchase date should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 13']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(14)
    @DisplayName("STC-ACC-14: Verifying the acceptance of valid unit cost")
    void testSTCACC14() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 14");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("select[name='currency'] + span.select2")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'MYR')]")
        )).click();

        WebElement purchaseCost = driver.findElement(By.name("purchase_cost"));
        purchaseCost.clear();
        purchaseCost.sendKeys("150.50");

        assertEquals(
                "MYR",
                driver.findElement(By.name("currency")).getAttribute("value"),
                "Currency should be MYR"
        );

        assertEquals(
                "150.50",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Accessory's purchase cost should be 150.50"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 14']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(15)
    @DisplayName("STC-ACC-15: Verifying the acceptance of empty unit cost")
    void testSTCACC15() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 15");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement purchaseCost = driver.findElement(By.name("purchase_cost"));
        purchaseCost.clear();

        assertEquals(
                "",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Accessory's purchase cost should be empty"
        );

        assertTrue(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        purchaseCost
                ),
                "Empty purchase cost should not fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 15']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(16)
    @DisplayName("STC-ACC-16: Verifying the acceptance of alphabetic characters")
    void testSTCACC16() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 16");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("select[name='currency'] + span.select2")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'MYR')]")
        )).click();

        assertEquals(
                "MYR",
                driver.findElement(By.name("currency")).getAttribute("value"),
                "Currency should be MYR"
        );

        WebElement purchaseCost = driver.findElement(By.name("purchase_cost"));
        purchaseCost.clear();
        purchaseCost.sendKeys("fifty");

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        purchaseCost
                ),
                "Empty purchase cost should not fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
                "User should stay in the creation form"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Please enter a valid number (digits, dots, and commas only)')]")
                )
        );
    }

    @Test
    @Order(17)
    @DisplayName("STC-ACC-17: Verifying the acceptance of negative purchase cost input")
    void testSTCACC17() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 17");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("select[name='currency'] + span.select2")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'MYR')]")
        )).click();

        assertEquals(
                "MYR",
                driver.findElement(By.name("currency")).getAttribute("value"),
                "Currency should be MYR"
        );

        WebElement purchaseCost = driver.findElement(By.name("purchase_cost"));
        purchaseCost.clear();
        purchaseCost.sendKeys("-50");

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        purchaseCost
                ),
                "Empty purchase cost should not fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/accessories/create"),
                "User should stay in the creation form"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Please enter a valid number (digits, dots, and commas only)')]")
                )
        );
    }

    @Test
    @Order(18)
    @DisplayName("STC-ACC-18: Verifying the acceptance of zero as unit cost")
    void testSTCACC18() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 18");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("select[name='currency'] + span.select2")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'MYR')]")
        )).click();

        WebElement purchaseCost = driver.findElement(By.name("purchase_cost"));
        purchaseCost.clear();
        purchaseCost.sendKeys("0.00");

        assertEquals(
                "MYR",
                driver.findElement(By.name("currency")).getAttribute("value"),
                "Currency should be MYR"
        );

        assertEquals(
                "0.00",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Accessory's purchase cost should be 0.00"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 18']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(19)
    @DisplayName("STC-ACC-19: Verifying the acceptance of input with three decimal places for unit cost")
    void testSTCACC19() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 19");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("select[name='currency'] + span.select2")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'MYR')]")
        )).click();

        String inputCost = "25.555";
        String expectedCost = "25.56";

        WebElement purchaseCost = driver.findElement(By.name("purchase_cost"));
        purchaseCost.clear();
        purchaseCost.sendKeys(inputCost);

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "MYR",
                driver.findElement(By.name("currency")).getAttribute("value"),
                "Currency should be MYR"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 19']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='"+ expectedCost +"']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(20)
    @DisplayName("STC-ACC-20: Verifying the acceptance of valid location")
    void testSTCACC20() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 20");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#location_id_location_select + .select2-container")
        )).click();

        WebElement location = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        location.sendKeys("UUM Computer Lab");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'UUM Computer Lab')]")
        )).click();

        assertEquals(
                "UUM Computer Lab",
                driver.findElement(By.cssSelector("#location_id_location_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 20']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(21)
    @DisplayName("STC-ACC-21: Verifying the acceptance of no location")
    void testSTCACC21() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 21");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        assertNotEquals(
                "UUM Computer Lab",
                driver.findElement(By.cssSelector("#location_id_location_select option:checked")).getText(),
                "Location should not be selected"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 21']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }
    @Test
    @Order(22)
    @DisplayName("STC-ACC-22: Verifying the acceptance of valid model number")
    void testSTCACC22() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 22");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement modelNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("model_number")
                )
        );

        modelNumber.sendKeys("K120");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 22']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @Test
    @Order(23)
    @DisplayName("STC-ACC-23: Verifying the acceptance of no model number")
    void testSTCACC23() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/accessories')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/accessories/create']")
        )).click();

        WebElement accessoryName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        accessoryName.sendKeys("Wireless Mouse 23");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Mouse");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Mouse')]")
        )).click();

        WebElement modelNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("model_number")
                )
        );

        modelNumber.clear();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/accessories"));

        assertTrue(
                driver.getCurrentUrl().contains("/accessories"),
                "User should be redirected to accessories list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The accessory was successfully created')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Wireless Mouse 23']")
                )).isDisplayed(),
                "Created accessory should be visible in accessories list"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}