package Software_Testing;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UsrTest {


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
    @DisplayName("STC-USR-01: Create user with alphabetic first name")
    void testSTCUSR01() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 1");

        assertEquals(
                "Ali",
                driver.findElement(By.id("first_name")).getAttribute("value"),
                "First name should be Ali"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-USR-02: Create user with empty first name")
    void testSTCUSR02() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 2");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertEquals(
                "",
                driver.findElement(By.id("first_name")).getAttribute("value"),
                "First name should remain empty"
        );

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'This field is required')]")
                )).isDisplayed(),
                "Error message 'This field is required' should be displayed"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-USR-03: Create user with numeric first name")
    void testSTCUSR03() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();
        firstName.sendKeys("12345");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        String uniqueUsername = "TestUserMinPass" + System.currentTimeMillis();

        username.sendKeys(uniqueUsername);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The first name field must only contain letters.')]")
                )).isDisplayed(),
                "Error message 'The first name field must only contain letters.' should be displayed"
        );
    }

    @Test
    @Order(4)
    @DisplayName("STC-USR-04: Create user with alphabetic last name")
    void testSTCUSR04() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement lastName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("last_name")
                )
        );

        lastName.sendKeys("Ahmad");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 4");

        assertEquals(
                "Ahmad",
                driver.findElement(By.id("last_name")).getAttribute("value"),
                "Last name should be Ahmad"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(5)
    @DisplayName("STC-USR-05: Create user with empty last name")
    void testSTCUSR05() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement lastName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("last_name")
                )
        );

        lastName.clear();

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 5");

        assertEquals(
                "",
                driver.findElement(By.id("last_name")).getAttribute("value"),
                "Last name should be Ahmad"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(6)
    @DisplayName("STC-USR-06: Create user with numeric last name")
    void testSTCUSR06() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement lastName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("last_name")
                )
        );

        lastName.sendKeys("12345");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        String uniqueUsername = "TestUserMinPass" + System.currentTimeMillis();

        username.sendKeys(uniqueUsername);

        assertEquals(
                "12345",
                driver.findElement(By.id("last_name")).getAttribute("value"),
                "Last name should be 12345"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The last name field must only contain letters.')]")
                )).isDisplayed(),
                "Error message 'The last name field must only contain letters.' should be displayed"
        );
    }

    @Test
    @Order(7)
    @DisplayName("STC-USR-07: Create user with unique alphabetical username")
    void testSTCUSR07() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("ali101");

        assertEquals(
                "ali101",
                driver.findElement(By.id("username")).getAttribute("value"),
                "Username should be ali101"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(8)
    @DisplayName("STC-USR-08: Create user with blank username")
    void testSTCUSR08() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        assertEquals(
                "",
                driver.findElement(By.id("username")).getAttribute("value"),
                "Last name should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'This field is required')]")
                )).isDisplayed(),
                "Error message 'This field is required' should be displayed"
        );
    }

    @Test
    @Order(9)
    @DisplayName("STC-USR-09: Create user with duplicate username")
    void testSTCUSR09() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("ali101");

        assertEquals(
                "ali101",
                driver.findElement(By.id("username")).getAttribute("value"),
                "Username should be ali101"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The username must be unique.')]")
                )).isDisplayed(),
                "Error message 'The username must be unique.' should be displayed"
        );
    }

    @Test
    @Order(10)
    @DisplayName("STC-USR-10: Create user with valid email format")
    void testSTCUSR10() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 10");

        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        email.sendKeys("ali@example.com");

        assertEquals(
                "ali@example.com",
                driver.findElement(By.id("email")).getAttribute("value"),
                "Email should be ali@example.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(11)
    @DisplayName("STC-USR-11: Create user with empty email")
    void testSTCUSR11() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 11");

        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        assertEquals(
                "",
                driver.findElement(By.id("email")).getAttribute("value"),
                "Email should be ali@example.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(12)
    @DisplayName("STC-USR-12: Create user with missing @ for email")
    void testSTCUSR12() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 11");

        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        email.sendKeys("aliexample.com");

        assertEquals(
                "aliexample.com",
                driver.findElement(By.id("email")).getAttribute("value"),
                "Email should be ali@example.com"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'Please enter a valid email address')]")
                )).isDisplayed(),
                "Error message 'Please enter a valid email address' should be displayed"
        );

    }

    @Test
    @Order(13)
    @DisplayName("STC-USR-13: Create user with valid minimum length password")
    void testSTCUSR13() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 14");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("activated")
        )).click();

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                password
        );

        password.sendKeys("Abcd123456");

        WebElement passwordConfirm = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password_confirm")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                passwordConfirm
        );

        passwordConfirm.sendKeys("Abcd123456");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(14)
    @DisplayName("STC-USR-14: Create user with below minimum length password")
    void testSTCUSR14() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();
        firstName.sendKeys("Test First Name 4");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 4");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("activated")
        )).click();

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                password
        );

        password.sendKeys("Abcd12345");

        WebElement passwordConfirm = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password_confirm")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                passwordConfirm
        );

        passwordConfirm.sendKeys("Abcd12345");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The password field must be at least 10 characters.')]")
                )).isDisplayed(),
                "Error message 'The password field must be at least 10 characters.' should be displayed"
        );
    }

    @Test
    @Order(15)
    @DisplayName("STC-USR-15: Create user with valid above minimum length password")
    void testSTCUSR15() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 15");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("activated")
        )).click();

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                password
        );

        password.sendKeys("Abcd1234567");

        WebElement passwordConfirm = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password_confirm")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                passwordConfirm
        );

        passwordConfirm.sendKeys("Abcd1234567");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(16)
    @DisplayName("STC-USR-16: Create user with mismatch password and confirm password values")
    void testSTCUSR16() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 16");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("activated")
        )).click();

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                password
        );

        password.sendKeys("Abcd123456");

        WebElement passwordConfirm = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("password_confirm")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('readonly');",
                passwordConfirm
        );

        passwordConfirm.sendKeys("Xyz9876543");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The password field confirmation does not match.')]")
                )).isDisplayed(),
                "Error message 'The password field confirmation does not match.' should be displayed"
        );
    }

    @Test
    @Order(17)
    @DisplayName("STC-USR-17: Create user with numberic phone number")
    void testSTCUSR17() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 17");

        WebElement phone = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("phone")
                )
        );

        phone.sendKeys("0123456789");

        assertEquals(
                "0123456789",
                driver.findElement(By.id("phone")).getAttribute("value"),
                "Phone should be 0123456789"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(18)
    @DisplayName("STC-USR-18: Create user with blank phone number")
    void testSTCUSR18() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 18");

        WebElement phone = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("phone")
                )
        );

        phone.clear();

        assertEquals(
                "",
                driver.findElement(By.id("phone")).getAttribute("value"),
                "Phone should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        wait.until(ExpectedConditions.urlContains("/users"));

        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        WebElement successAlert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'User was successfully created.')]")
                )
        );

        assertTrue(
                successAlert.isDisplayed(),
                "Success message should be displayed"
        );
    }

    @Test
    @Order(19)
    @DisplayName("STC-USR-19: Create user with alphabetical phone number")
    void testSTCUSR19() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.sendKeys("Ali");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 19");

        WebElement phone = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("phone")
                )
        );

        phone.sendKeys("ABCDEFGHIJ");

        assertEquals(
                "ABCDEFGHIJ",
                driver.findElement(By.id("phone")).getAttribute("value"),
                "Phone should be empty"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The phone field must contain numbers only')]")
                )).isDisplayed(),
                "Error message 'The phone field must contain numbers only' should be displayed"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

