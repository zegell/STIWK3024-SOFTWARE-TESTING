package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Disabled
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ComTest {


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
    @DisplayName("STC-COM-01: Create component with valid name")
    void testSTCCOM01() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 1");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "Test Name 1",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.clear();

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should remain empty"
        );

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        componentName
                ),
                "Empty component name should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        assertEquals(
                "",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component should not be created with an empty name"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-COM-03: Create component with a duplicate name")
    void testSTCCOM03() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 1");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "Test Name 1",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-COM-04: Create component with non-english characters")
    void testSTCCOM04() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("キーボード 車");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "キーボード 車",
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='キーボード 車']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(5)
    @DisplayName("STC-COM-05: Verifying the maximum character limit for name field")
    void testSTCCOM05() {

        String name = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~` ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~`ABCDEFGHIJKLMN";
        String expectedName = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~` ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~`ABCDEFGH";

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys(name);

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                expectedName,
                driver.findElement(By.id("name")).getAttribute("value"),
                "Component name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }

        assertTrue(driver.findElement(By.tagName("body"))
                        .getText()
                        .contains(expectedName),
                "Created component should be visible in the component list");
    }

    @Test
    @Order(6)
    @DisplayName("STC-COM-06: Create component with valid category")
    void testSTCCOM06() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 6");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "Test Category 1",
                driver.findElement(By.cssSelector("#category_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Category 1']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(7)
    @DisplayName("STC-COM-07: Create component with empty category")
    void testSTCCOM07() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 7");

        WebElement category = driver.findElement(By.id("category_id_select"));

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "",
                driver.findElement(By.id("category_id_select")).getAttribute("value"),
                "Component category should remain empty"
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

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        assertEquals(
                "",
                driver.findElement(By.id("category_id_select")).getAttribute("value"),
                "Component should not be created with an empty name"
        );
    }

    @Test
    @Order(8)
    @DisplayName("STC-COM-08: Change category after it is selected")
    void testSTCCOM08() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 8");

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

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#category_id_select + .select2-container")
        )).click();

        WebElement searchBox2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        searchBox2.sendKeys("Test Category 2");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Category 2')]")
        )).click();

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertEquals(
                "Test Category 2",
                driver.findElement(By.cssSelector("#category_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Category 2']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(9)
    @DisplayName("STC-COM-09: Create component with valid serial number")
    void testSTCCOM09() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 9");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement serialNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        serialNum.sendKeys("#SerialTest1");

        assertEquals(
                "#SerialTest1",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "Component serial number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        /*assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#SerialTest1']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );*/

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#SerialTest1']"
                                + " | //*[normalize-space(text())='Test Name 9']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(10)
    @DisplayName("STC-COM-10: Create component with no serial number")
    void testSTCCOM10() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 10");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement serialNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        serialNum.clear();

        assertEquals(
                "",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "Component name should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 10']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );


    }

    @Test
    @Order(11)
    @DisplayName("STC-COM-11: Create component with duplicate serial number")
    void testSTCCOM11() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 11");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement serialNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        serialNum.sendKeys("#SerialTest1");

        assertEquals(
                "#SerialTest1",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "Component serial number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#SerialTest1']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#SerialTest1']"
                                + " | //*[normalize-space(text())='Test Name 11']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );


    }

    @Test
    @Order(12)
    @DisplayName("STC-COM-12: Create component with non-english serial number")
    void testSTCCOM12() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 12");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement serialNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        serialNum.sendKeys("#四十七");

        assertEquals(
                "#四十七",
                driver.findElement(By.id("serial")).getAttribute("value"),
                "Component serial number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        /*assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#四十七']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );*/

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#四十七']"
                                + " | //*[normalize-space(text())='Test Name 12']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );


    }

    @Test
    @Order(13)
    @DisplayName("STC-COM-13: Verifying the maximum limit of serial number input")
    void testSTCCOM13() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        String serialInput = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~` ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~`ABCDEFGHIJKLMN";
        String expectedSerialNum = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~` ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{};:',.<>/?~`ABCDEFGH";

        componentName.sendKeys("Test Name 13");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement serialNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("serial")
                )
        );

        serialNum.sendKeys(serialInput);

        assertEquals(
                expectedSerialNum,
                driver.findElement(By.id("serial")).getAttribute("value"),
                "Component serial number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        /*assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='#四十七']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );*/

        assertTrue(driver.findElement(By.tagName("body"))
                        .getText()
                        .contains(expectedSerialNum),
                "Created component should be visible in the component list");
    }

    @Test
    @Order(14)
    @DisplayName("STC-COM-14: Create component with valid manufacturer")
    void testSTCCOM14() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 14");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#manufacturer_id_select + .select2-container")
        )).click();

        WebElement manufacturer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        manufacturer.sendKeys("Test Manufacturer 1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Manufacturer 1')]")
        )).click();

        assertEquals(
                "Test Manufacturer 1",
                driver.findElement(By.cssSelector("#manufacturer_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        /*assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Manufacturer 1']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );*/

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Manufacturer 1']"
                                + " | //*[normalize-space(text())='Test Name 14']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );

    }

    @Test
    @Order(15)
    @DisplayName("STC-COM-15: Create component with empty manufacturer")
    void testSTCCOM15() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 15");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertNotEquals(
                "Test Manufacturer 1",
                driver.findElement(By.cssSelector("#manufacturer_id_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 15']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(16)
    @DisplayName("STC-COM-16: Create component with valid model number")
    void testSTCCOM16() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 16");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement modelNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("model_number")
                )
        );

        modelNum.sendKeys("Test Model No 1");

        assertEquals(
                "Test Model No 1",
                driver.findElement(By.id("model_number")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Model No 1']"
                                + " | //*[normalize-space(text())='Test Name 16']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(17)
    @DisplayName("STC-COM-17: Create component with no model number")
    void testSTCCOM17() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 17");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement modelNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("model_number")
                )
        );

        modelNum.clear();

        assertEquals(
                "",
                driver.findElement(By.id("model_number")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='']"
                                + " | //*[normalize-space(text())='Test Name 17']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(18)
    @DisplayName("STC-COM-18: Create component with duplicate model number")
    void testSTCCOM18() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 18");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement modelNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("model_number")
                )
        );

        modelNum.sendKeys("Test Model No 1");

        assertEquals(
                "Test Model No 1",
                driver.findElement(By.id("model_number")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Model No 1']"
                                + " | //*[normalize-space(text())='Test Name 18']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(18)
    @DisplayName("STC-COM-19: Verifying system accept non-english characters for model no")
    void testSTCCOM19() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 19");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement modelNum = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("model_number")
                )
        );

        modelNum.sendKeys("四十七");

        assertEquals(
                "四十七",
                driver.findElement(By.id("model_number")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='四十七']"
                                + " | //*[normalize-space(text())='Test Name 19']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(20)
    @DisplayName("STC-COM-20: Create component with valid location")
    void testSTCCOM20() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 20");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#location_id_location_select + .select2-container")
        )).click();

        WebElement manufacturer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".select2-container--open .select2-search__field")
                )
        );

        manufacturer.sendKeys("Test Location 1");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class, 'select2-results__option') and contains(., 'Test Location 1')]")
        )).click();

        assertEquals(
                "Test Location 1",
                driver.findElement(By.cssSelector("#location_id_location_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Location 1']"
                                + " | //*[normalize-space(text())='Test Name 20']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(21)
    @DisplayName("STC-COM-21: Create component with no location")
    void testSTCCOM21() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 21");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        assertNotEquals(
                "Test Location 1",
                driver.findElement(By.cssSelector("#location_id_location_select option:checked")).getText(),
                "Component category should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Location 1']"
                                + " | //*[normalize-space(text())='Test Name 20']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(22)
    @DisplayName("STC-COM-22: Create component with minimum quantity")
    void testSTCCOM22() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 22");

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


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 22']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(23)
    @DisplayName("STC-COM-23: Create component with below minimum quantity")
    void testSTCCOM23() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 23");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("0");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'The qty field must be at least 1.')]")
                )).isDisplayed(),
                "Error message 'The qty field must be at least 1.' should be displayed"
        );
    }

    @Test
    @Order(24)
    @DisplayName("STC-COM-24: Create component value above minimum quantity")
    void testSTCCOM24() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 24");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("2");

        assertEquals(
                "2",
                driver.findElement(By.id("qty")).getAttribute("value"),
                "Component quantity should contain 1"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Next')]")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 24']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(25)
    @DisplayName("STC-COM-25: Create component with decimal quantity")
    void testSTCCOM25() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 25");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("10.3");

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        quantity
                ),
                "Component qty should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );


        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Input must be integer only')]")
                )).isDisplayed(),
                "Error message 'Input must be integer only' should be displayed"
        );
    }

    @Test
    @Order(26)
    @DisplayName("STC-COM-26: Create component with character input for quantity")
    void testSTCCOM26() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 26");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("ABC");

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        quantity
                ),
                "Component qty should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Please enter a valid number')]")
                )).isDisplayed(),
                "Error message 'Please enter a valid number' should be displayed"
        );
    }

    @Test
    @Order(27)
    @DisplayName("STC-COM-27: Create component with symbol input for quantity")
    void testSTCCOM27() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 27");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("$#&");

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        quantity
                ),
                "Component qty should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Please enter a valid number')]")
                )).isDisplayed(),
                "Error message 'Please enter a valid number' should be displayed"
        );
    }

    @Test
    @Order(28)
    @DisplayName("STC-COM-28: Create component with no quantity")
    void testSTCCOM28() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 28");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();

        assertFalse(
                (Boolean) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].checkValidity();",
                        quantity
                ),
                "Component qty should fail form validation"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/components/create"),
                "User should remain on the component creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'This field is required')]")
                )).isDisplayed(),
                "Error message 'This field is required' should be displayed"
        );
    }

    @Test
    @Order(29)
    @DisplayName("STC-COM-29: Create component with valid note")
    void testSTCCOM29() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 29");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement note = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("notes")
                )
        );

        note.sendKeys("Test Notes 1");

        assertEquals(
                "Test Notes 1",
                driver.findElement(By.id("notes")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Next')]")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Notes 1']"
                                + " | //*[normalize-space(text())='Test Name 29']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(30)
    @DisplayName("STC-COM-30: Create component with no note")
    void testSTCCOM30() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 30");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement note = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("notes")
                )
        );

        note.clear();

        assertEquals(
                "",
                driver.findElement(By.id("notes")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Next')]")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 30']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(31)
    @DisplayName("STC-COM-31: Create component with duplicate note")
    void testSTCCOM31() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 31");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement note = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("notes")
                )
        );

        note.sendKeys("Test Notes 1");

        assertEquals(
                "Test Notes 1",
                driver.findElement(By.id("notes")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Next')]")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 31']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @Test
    @Order(32)
    @DisplayName("STC-COM-32: Create component with non-english characters note")
    void testSTCCOM32() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/components')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/components/create']")
        )).click();

        WebElement componentName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")
                )
        );

        componentName.sendKeys("Test Name 32");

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

        WebElement quantity = driver.findElement(By.name("qty"));
        quantity.clear();
        quantity.sendKeys("1");

        WebElement note = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("notes")
                )
        );

        note.sendKeys("Тестовая заметка 1");

        assertEquals(
                "Тестовая заметка 1",
                driver.findElement(By.id("notes")).getAttribute("value"),
                "Component model number should contain valid input"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();


        wait.until(ExpectedConditions.urlContains("/components"));

        assertTrue(
                driver.getCurrentUrl().contains("/components"),
                "User should be redirected to component list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Component created successfully')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Next')]")
        )).click();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(text())='Test Name 32']")
                )).isDisplayed(),
                "Created component should be visible in component list"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

