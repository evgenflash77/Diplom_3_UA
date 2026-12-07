package test_login;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import page_objects.DriverFactory;
import page_objects.createuser.UserApiClient;
import page_objects.pages.LoginPage;
import page_objects.pages.PageProfile;

import java.time.Duration;

public class LoginTest {

    private WebDriver driver;
    private String testEmail;
    private String testPassword;
    private UserApiClient userApiClient;
    private boolean userCreated = false;
    private final String BASE_URL = "https://qa-stellarburgers.education-services.ru/login";

    @Before
    public void setUp() {
        userApiClient = new UserApiClient();
        testEmail = "test_user_" + System.currentTimeMillis() + "@example.com";
        testPassword = "password";
        userApiClient.createUser(testEmail, testPassword);
        userCreated = true;
    }

    // Сначала Яндекс
    @Test
    public void a_testLoginInYandex() { // Буква 'a' гарантирует запуск первым
        driver = DriverFactory.getDriver("yandex");
        runScenario();
    }

    @Test
    public void b_testLoginInChrome() { // Буква 'b' гарантирует запуск вторым
        driver = DriverFactory.getDriver("chrome");
        runScenario();
    }

    private void runScenario() {
        driver.get(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        PageProfile profilePage = new PageProfile(driver);
        wait.until(driver1 -> profilePage.isOrderButtonVisible());

        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }

        if (userCreated) {
            try {
                userApiClient.deleteUser(testEmail);
            } catch (Exception e) {

            }
        }
    }
}