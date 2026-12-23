package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Disabled
public class LcsTest {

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
    @DisplayName("STC-LCS-01: Create license with valid name")
    void testSTCLCS01() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Microsoft Office 365");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        assertEquals(
                "Microsoft Office 365",
                driver.findElement(By.id("name")).getAttribute("value"),
                "License name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.clear();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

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
    @DisplayName("STC-LCS-03: Create license with duplicate name")
    void testSTCLCS03() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Microsoft Office 365");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        assertEquals(
                "Microsoft Office 365",
                driver.findElement(By.id("name")).getAttribute("value"),
                "License name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-LCS-04: Create license with valid category")
    void testSTCLCS04() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 4");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        assertEquals(
                "Misc Software",
                driver.findElement(By.cssSelector("#category_id_select option:checked")).getText(),
                "License category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 4']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(5)
    @DisplayName("STC-LCS-05: Create license with no category")
    void testSTCLCS05() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 5");

        WebElement category = driver.findElement(By.id("category_id_select"));

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        assertNotEquals(
                "Misc Software",
                driver.findElement(By.cssSelector("#category_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        category
                ),
                "Empty component component should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );
    }

    @Test
    @Order(6)
    @DisplayName("STC-LCS-06: View all license category")
    void testSTCLCS06() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Misc Software']")
                )).isDisplayed(),
                "Misc Software is expected to show"
        );
    }

    @Test
    @Order(7)
    @DisplayName("STC-LCS-07: Create license with positive license seats")
    void testSTCLCS07() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 7");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("25");

        assertEquals(
                "25",
                driver.findElement(By.id("seats")).getAttribute("value"),
                "License seats should contain 25"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 7']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(8)
    @DisplayName("STC-LCS-08: Create license with negative license seats")
    void testSTCLCS08() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 8");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("-5");

        assertEquals(
                "-5",
                driver.findElement(By.id("seats")).getAttribute("value"),
                "License seats should contain -5"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Please enter a value greater than or equal to 0.']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );

    }

    @Test
    @Order(9)
    @DisplayName("STC-LCS-09: Create license with no license seats")
    void testSTCLCS09() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 9");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();

        assertEquals(
                "",
                driver.findElement(By.id("seats")).getAttribute("value"),
                "License seats should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='This field is required']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );

    }

    @Test
    @Order(10)
    @DisplayName("STC-LCS-10: Create license with zero seats")
    void testSTCLCS10() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 10");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("0");

        assertEquals(
                "0",
                driver.findElement(By.id("seats")).getAttribute("value"),
                "License seat should contain be 0"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertFalse(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should be redirected to licenses list"
        );

        assertFalse(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='he seats field must be at least 1.']")
                )).isDisplayed(),
                "Error 'he seats field must be at least 1.' is should not be displayed"
        );
    }

    @Test
    @Order(11)
    @DisplayName("STC-LCS-11: Create license with a product key")
    void testSTCLCS11() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 11");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement productKey = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        productKey.sendKeys("ABCD1-EFGH2-IJKL3-MNOP4-QRST5");

        assertEquals(
                "ABCD1-EFGH2-IJKL3-MNOP4-QRST5",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "License seat should contain be 0"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 11']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(12)
    @DisplayName("STC-LCS-12: Create license with no product key")
    void testSTCLCS12() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 12");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement productKey = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        productKey.clear();

        assertEquals(
                "",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "License seat should contain be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 12']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(13)
    @DisplayName("STC-LCS-13: Create license with special characters for product key")
    void testSTCLCS13() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 13");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement productKey = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        productKey.sendKeys("TEST-@123-#456");

        assertEquals(
                "TEST-@123-#456",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "License seat should contain be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 13']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(14)
    @DisplayName("STC-LCS-14: Create license with a selected manufacturer")
    void testSTCLCS14() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 14");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#manufacturer_id_select + .select2-container")
        )).click();

        WebElement manufacturer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        manufacturer.sendKeys("Microsoft");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Microsoft')]")
        )).click();

        assertEquals(
                "Microsoft",
                driver.findElement(By.cssSelector("#manufacturer_id_select option:checked")).getText(),
                "License manufacturer should be Microsoft"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 14']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(15)
    @DisplayName("STC-LCS-15: Create license with without a manufacturer")
    void testSTCLCS15() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 15");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        assertNotEquals(
                "Microsoft",
                driver.findElement(By.cssSelector("#category_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 15']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(16)
    @DisplayName("STC-LCS-16: Changing manufacturer after being selected")
    void testSTCLCS16() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 16");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#manufacturer_id_select + .select2-container")
        )).click();

        WebElement manufacturer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        manufacturer.sendKeys("Microsoft");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Microsoft')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#manufacturer_id_select + .select2-container")
        )).click();

        WebElement manufacturerChange = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        manufacturerChange.sendKeys("Microsoft Plus");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Microsoft Plus')]")
        )).click();

        assertEquals(
                "Microsoft Plus",
                driver.findElement(By.cssSelector("#manufacturer_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 16']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(17)
    @DisplayName("STC-LCS-17: Creating license with valid licensed to email")
    void testSTCLCS17() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 17");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement licensedEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("license_email")
                )
        );

        licensedEmail.sendKeys("micro.soft@gmail.com");


        assertEquals(
                "micro.soft@gmail.com",
                driver.findElement(By.id("license_email")).getAttribute("value"),
                "Licensed email should be micro.soft@gmail.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 17']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(18)
    @DisplayName("STC-LCS-18: Creating license with invalid licensed to email")
    void testSTCLCS18() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 18");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement licensedEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("license_email")
                )
        );

        licensedEmail.sendKeys("micro.soft123");

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        licensedEmail
                ),
                "Empty seats should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Please enter a valid email address']")
                )).isDisplayed(),
                "Error message saying 'Please enter a valid email address' is displayed"
        );
    }

    @Test
    @Order(19)
    @DisplayName("STC-LCS-19: Creating license with no licensed to email")
    void testSTCLCS19() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 19");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement licensedEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("license_email")
                )
        );

        licensedEmail.clear();


        assertEquals(
                "",
                driver.findElement(By.id("license_email")).getAttribute("value"),
                "Licensed email should be micro.soft@gmail.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 19']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(20)
    @DisplayName("STC-LCS-20: Creating license with valid purchase cost")
    void testSTCLCS20() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 20");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseCost = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_cost")
                )
        );

        purchaseCost.sendKeys("150.50");


        assertEquals(
                "150.50",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Licensed email should be micro.soft@gmail.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 20']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(21)
    @DisplayName("STC-LCS-21: Creating license with invalid purchase cost")
    void testSTCLCS21() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 21");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseCost = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_cost")
                )
        );

        purchaseCost.sendKeys("-50.90");


        assertEquals(
                "-50.90",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Licensed email should be micro.soft@gmail.com"
        );

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        purchaseCost
                ),
                "Negative value should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/licenses/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Please enter a valid number (digits, dots, and commas only)']")
                )).isDisplayed(),
                "Error message saying 'Please enter a valid number (digits, dots, and commas only)' is displayed"
        );
    }

    @Test
    @Order(22)
    @DisplayName("STC-LCS-22: Creating license with 0 purchase cost")
    void testSTCLCS22() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 22");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseCost = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_cost")
                )
        );

        purchaseCost.sendKeys("0");


        assertEquals(
                "0",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Licensed email should be micro.soft@gmail.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 22']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(23)
    @DisplayName("STC-LCS-23: Creating license with 0 purchase cost")
    void testSTCLCS23() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 23");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseCost = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_cost")
                )
        );

        purchaseCost.sendKeys("25.555");


        assertEquals(
                "25.555",
                driver.findElement(By.id("purchase_cost")).getAttribute("value"),
                "Licensed email should be micro.soft@gmail.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 23']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(24)
    @DisplayName("STC-LCS-24: Creating license with valid purchase date")
    void testSTCLCS24() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 24");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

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

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 24']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(25)
    @DisplayName("STC-LCS-25: Creating license with valid purchase date")
    void testSTCLCS25() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 25");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseDate = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("purchase_date")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = '';" +
                        "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                        "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                purchaseDate
        );

        assertEquals(
                "",
                driver.findElement(By.id("purchase_date")).getAttribute("value"),
                "Purchase date should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 25']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(26)
    @DisplayName("STC-LCS-26: Changing purchase date after selection")
    void testSTCLCS26() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 26");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseDate = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_date")
                )
        );

        purchaseDate.sendKeys("2026-02-31");

        assertNotEquals(
                "2026-02-31",
                driver.findElement(By.id("purchase_date")).getAttribute("value"),
                "Purchase date should not 2026-02-31"
        );

        WebElement changePurchaseDate = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_date")
                )
        );

        changePurchaseDate.sendKeys("2027-01-09");

        assertNotEquals(
                "2027-01-09",
                driver.findElement(By.id("purchase_date")).getAttribute("value"),
                "Purchase date should not 2026-02-31"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 26']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @Test
    @Order(27)
    @DisplayName("STC-LCS-27: Invalid purchase date entered")
    void testSTCLCS27() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/licenses')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/licenses/create']")
        )).click();

        WebElement licenseName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        licenseName.sendKeys("Software License 27");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement category = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        category.sendKeys("Misc Software");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Misc Software')]")
        )).click();

        WebElement seats = driver.findElement(By.name("seats"));
        seats.clear();
        seats.sendKeys("1");

        WebElement purchaseDate = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("purchase_date")
                )
        );

        purchaseDate.sendKeys("2026-02-31");

        assertNotEquals(
                "2026-02-31",
                driver.findElement(By.id("purchase_date")).getAttribute("value"),
                "Purchase date should not 2026-02-31"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/licenses"));

        assertTrue(
                driver.getCurrentUrl().contains("/licenses"),
                "User should be redirected to licenses list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'License created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Software License 27']")
                )).isDisplayed(),
                "Created license should be visible in licenses list"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
