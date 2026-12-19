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
    @DisplayName("STC-USR-02: Create user with empty first name")
    void testSTCUSR02() {

        // Step 1: Click Users in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        // Step 3: Leave first name empty
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();

        // Step 4: Enter username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 1");

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 1: First name remains empty
        assertEquals(
                "",
                driver.findElement(By.id("first_name")).getAttribute("value"),
                "First name should remain empty"
        );

        // Expected Result 2: User is not saved into the database
        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        // Expected Result 3: Error message should be displayed
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'This field is required')]")
                )).isDisplayed(),
                "Error message 'This field is required' should be displayed"
        );
    }

    @Test
    @Order(2)
    @DisplayName("STC-USR-03: Create user with numeric first name")
    void testSTCUSR03() {

        // Step 1: Click Users in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        // Step 3: Enter numeric first name
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();
        firstName.sendKeys("12345");

        // Step 4: Enter username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        String uniqueUsername = "TestUserMinPass" + System.currentTimeMillis();

        username.sendKeys(uniqueUsername);

        // Step 5: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result: User is not saved into the database
        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        // Expected Result: Error message should be displayed
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The first name field must only contain letters.')]")
                )).isDisplayed(),
                "Error message 'The first name field must only contain letters.' should be displayed"
        );
    }

    @Test
    @Order(3)
    @DisplayName("STC-USR-13: Create user with valid minimum length password")
    void testSTCUSR13() {

        // Step 1: Click Users in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        // Step 3: Enter first name
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();
        firstName.sendKeys("Test First Name 3");

        // Step 4: Enter username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 3");

        // Step 5: Check This user can login
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("activated")
        )).click();

        // Step 6: Enter valid minimum length password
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

        // Step 7: Confirm password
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

        // Step 8: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result 2: User is saved into the database
        wait.until(ExpectedConditions.urlContains("/users"));

        // Expected Result 3: Redirect to user list
        assertTrue(
                driver.getCurrentUrl().contains("/users"),
                "User should be redirected to user list"
        );

        // Expected Result 4: Success alert popup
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
    @Order(4)
    @DisplayName("STC-USR-14: Create user with below minimum length password")
    void testSTCUSR14() {

        // Step 1: Click Users in the sidebar
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '/users')]")
        )).click();

        // Step 2: Click Create New
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'Create New')]")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='http://localhost:8000/users/create']")
        )).click();

        // Step 3: Enter first name
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first_name")
                )
        );

        firstName.clear();
        firstName.sendKeys("Test First Name 4");

        // Step 4: Enter username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("username")
                )
        );

        username.sendKeys("Test User 4");

        // Step 5: Check This user can login
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("activated")
        )).click();

        // Step 6: Enter valid minimum length password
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

        // Step 7: Confirm password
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

        // Step 8: Click Save
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(., 'Save')]")
        )).click();

        // Expected Result: User is not saved into the database
        assertTrue(
                driver.getCurrentUrl().contains("/users/create"),
                "User should remain on the user creation form"
        );

        // Expected Result: Error message should be displayed
        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'The password field must be at least 10 characters.')]")
                )).isDisplayed(),
                "Error message 'The password field must be at least 10 characters.' should be displayed"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

