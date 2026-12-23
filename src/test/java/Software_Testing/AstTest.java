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
public class AstTest {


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
    @DisplayName("STC-AST-01: Create asset with a valid company")
    void testSTCAST01() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#company_id_select + .select2-container")
        )).click();

        WebElement company = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        company.sendKeys("John Corp.");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'John Corp')]")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("JC001");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertEquals(
                "John Corp.",
                driver.findElement(By.cssSelector("#company_id_select option:checked")).getText(),
                "Company should be John Corp."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag JC001 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='JC001']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-AST-02: Create asset with a empty company")
    void testSTCAST02() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("JC002");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertNotEquals(
                "John Corp.",
                driver.findElement(By.cssSelector("#company_id_select option:checked")).getText(),
                "Company should not be John Corp."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag JC002 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='JC002']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-AST-03: Create accessory with valid name")
    void testSTCAST03() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST001");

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

        assertEquals(
                "AST001",
                driver.findElement(By.name("asset_tags[1]")).getAttribute("value"),
                "Asset tag should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST001 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST001']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-AST-04: Create accessory with blank asset tag")
    void testSTCAST04() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.clear();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertEquals(
                "",
                driver.findElement(By.name("asset_tags[1]")).getText(),
                "Asset tag should be empty"
        );

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        assetTag
                ),
                "Empty asset tag should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='This field is required']")
                )).isDisplayed(),
                "Error message saying 'This field is required' is displayed"
        );
    }

    @Test
    @Order(5)
    @DisplayName("STC-AST-05: Create accessory with duplicate asset tag")
    void testSTCAST05() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST001");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertEquals(
                "AST001",
                driver.findElement(By.name("asset_tags[1]")).getAttribute("value"),
                "Asset tag should be duplicate"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='The Asset Tag must be unique.']")
                )).isDisplayed(),
                "Error message saying 'The Asset Tag must be unique.' is displayed"
        );
    }

    @Test
    @Order(6)
    @DisplayName("STC-AST-06: Verifying the acceptance of alphanumberic characters for serial number")
    void testSTCAST06() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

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

        assertEquals(
                "SN-987654A",
                driver.findElement(By.name("serials[1]")).getAttribute("value"),
                "Serial number should be SN-987654A"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST006 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST006']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(7)
    @DisplayName("STC-AST-07: Verifying the acceptance of empty serial number")
    void testSTCAST07() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST007");


        WebElement serials = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serials[1]")
                )
        );

        serials.clear();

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

        assertEquals(
                "",
                driver.findElement(By.name("serials[1]")).getAttribute("value"),
                "Serial number should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST007 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST007']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(8)
    @DisplayName("STC-AST-08: Create asset with a valid model")
    void testSTCAST08() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#company_id_select + .select2-container")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'John Corp')]")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST008");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertEquals(
                "Laptop - Lenovo Legion Slim 5",
                driver.findElement(By.cssSelector("#model_select_id option:checked")).getText(),
                "License manufacturer should be Laptop - Lenovo Legion Slim 5."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST008 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST008']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(9)
    @DisplayName("STC-AST-09: Create asset with empty model")
    void testSTCAST09() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#company_id_select + .select2-container")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'John Corp')]")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST009");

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

        assertEquals(
                "",
                driver.findElement(By.cssSelector("#model_select_id")).getAttribute("value"),
                "Model should be empty."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='This field is required']")
                )).isDisplayed(),
                "Error message saying 'This field is required' is displayed"
        );
    }

    @Test
    @Order(10)
    @DisplayName("STC-AST-10: Create asset with a valid status")
    void testSTCAST10() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#company_id_select + .select2-container")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'John Corp')]")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST010");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertEquals(
                "Ready to Deploy",
                driver.findElement(By.cssSelector("#status_select_id option:checked")).getText(),
                "License manufacturer should be Laptop - Lenovo Legion Slim 5."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST010 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST010']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(11)
    @DisplayName("STC-AST-11: Create asset with a empty status")
    void testSTCAST11() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST011");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.clear();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

        assertEquals(
                "",
                driver.findElement(By.cssSelector("#status_select_id")).getAttribute("value"),
                "Status should be empty."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='This field is required']")
                )).isDisplayed(),
                "Error message saying 'This field is required' is displayed"
        );
    }

    @Test
    @Order(12)
    @DisplayName("STC-AST-12: Create asset with a valid location")
    void testSTCAST12() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST012");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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
                "Location should be UUM Computer Lab."
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST012 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST012']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(13)
    @DisplayName("STC-AST-13: Create asset with empty location")
    void testSTCAST13() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#company_id_select + .select2-container")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'John Corp')]")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST013");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#model_select_id + .select2-container")
        )).click();

        WebElement model = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        model.sendKeys("Laptop - Lenovo Legion Slim 5");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Laptop - Lenovo Legion Slim 5')]")
        )).click();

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

        assertEquals(
                "",
                driver.findElement(By.cssSelector("#location_id_location_select")).getText(),
                "Asset Location should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST013 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST013']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(14)
    @DisplayName("STC-AST-14: Verifying the acceptance of alphanumerical characters for asset name")
    void testSTCAST14() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST014");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement assetName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("name")
                )
        );

        assetName.sendKeys("Dell Laptop 01");

        assertEquals(
                "Dell Laptop 01",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Asset Name should be Dell Laptop 01"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST014 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST014']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(15)
    @DisplayName("STC-AST-15: Verifying the acceptance of empty asset name")
    void testSTCAST15() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST015");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement assetName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("name")
                )
        );

        assetName.clear();

        assertEquals(
                "",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Asset Name should be Dell Laptop 01"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST015 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST015']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(16)
    @DisplayName("STC-AST-16: Verifying the rejection of minimum value for warranty")
    void testSTCAST16() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST016");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement warranty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("warranty_months")
                )
        );

        warranty.clear();
        warranty.sendKeys("0");

        assertEquals(
                "0",
                driver.findElement(By.id("warranty_months")).getAttribute("value"),
                "Asset warranty should be 0"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST016 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST016']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(17)
    @DisplayName("STC-AST-17: Verifying the rejection of below minimum value for warranty")
    void testSTCAST17() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST017");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement warranty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("warranty_months")
                )
        );

        warranty.clear();
        warranty.sendKeys("-1");

        assertEquals(
                "-1",
                driver.findElement(By.id("warranty_months")).getAttribute("value"),
                "Asset warranty should be 0"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "Asset creation should be rejected when warranty is negative"
        );
    }

    @Test
    @Order(18)
    @DisplayName("STC-AST-18: Verifying the acceptance of above minimum value for warranty")
    void testSTCAST18() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST018");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement warranty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("warranty_months")
                )
        );

        warranty.clear();
        warranty.sendKeys("1");

        assertEquals(
                "1",
                driver.findElement(By.id("warranty_months")).getAttribute("value"),
                "Asset warranty should be 0"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST018 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST018']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(19)
    @DisplayName("STC-AST-19: Verifying the acceptance of blank input for warranty")
    void testSTCAST19() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST019");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement warranty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("warranty_months")
                )
        );

        warranty.clear();

        assertEquals(
                "",
                driver.findElement(By.id("warranty_months")).getAttribute("value"),
                "Asset warranty should be blank"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/hardware"));

        assertTrue(
                driver.getCurrentUrl().contains("/hardware"),
                "User should be redirected to hardware list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Asset with tag AST019 was created successfully.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='AST019']")
                )).isDisplayed(),
                "Created asset should be visible in accessories list"
        );
    }

    @Test
    @Order(20)
    @DisplayName("STC-AST-20: Verifying the acceptance of alphabetical characters for warranty")
    void testSTCAST20() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/hardware')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/hardware/create']")
        )).click();

        WebElement assetTag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("asset_tags[1]")
                )
        );

        assetTag.sendKeys("AST020");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("optional_info")
        )).click();

        WebElement warranty = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("warranty_months")
                )
        );

        warranty.clear();
        warranty.sendKeys("ABC");

        assertEquals(
                "ABC",
                driver.findElement(By.id("warranty_months")).getAttribute("value"),
                "Asset warranty should be 0"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/hardware/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='The warranty months field must be a number.']")
                )).isDisplayed(),
                "Error message saying 'The warranty months field must be a number.' is displayed"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}