package test.auth;


import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.createuser.UserApiClient;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.PageProfile;

import java.time.Duration;

public class LoginPageTestTest {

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
    @DisplayName("TC-001: Вход в систему через Яндекс Браузер")
    public void a_testLoginInYandex() { // Буква 'a' гарантирует запуск первым
        driver = DriverFactory.getDriver("yandex");
        runScenario();
    }

    @Test
    @DisplayName("TC-002: Вход в систему через Chrome")
    public void b_testLoginInChrome() { // Буква 'b' гарантирует запуск вторым
        driver = DriverFactory.getDriver("chrome");
        runScenario();
    }

    @Step("Запуск сценария: открытие страницы, вход и проверка доступности кнопки заказа")
    private void runScenario() {
        driver.get(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        LoginPage loginPage = new LoginPage(driver);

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
                // Логика обработки ошибки опущена для краткости — в реальном коде здесь может быть логирование
            }
        }
    }
} 