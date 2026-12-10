package test.auth;

import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import stellaburger.ua.DriverFactory;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.RegisterPage;
import stellaburger.ua.pages.PageProfile;
import stellaburger.ua.UrlNavigate;
import stellaburger.ua.createuser.UserApiClient;

public class AuthFromRegistrationPageTest {

    private WebDriver driver;
    private String testEmail;
    private String testPassword;
    private String testName;
    private UserApiClient userApiClient;
    private boolean userCreated = false;
    private final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";
    private UrlNavigate urlNavigate;

    @Before
    public void setUp() {
        userApiClient = new UserApiClient();
        testEmail = "test_reg_" + System.currentTimeMillis() + "@example.com";
        testPassword = "password123";
        testName = "Test User";
        userCreated = false;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (!userCreated) {
            try {
                userApiClient.deleteUser(testEmail);
            } catch (Exception e) {
                System.out.println("Не удалось удалить пользователя: " + e.getMessage());
            }
        }
    }

    @Test
    @DisplayName("TC-001: Регистрация и вход через форму (Chrome)")
    public void testLoginViaRegisterForm_Chrome() {
        driver = DriverFactory.getDriver("chrome");
        urlNavigate = new UrlNavigate(driver);
        runScenario();
    }

    @Test
    @DisplayName("TC-002: Регистрация и вход через форму (Yandex)")
    public void testLoginViaRegisterForm_Yandex() {
        driver = DriverFactory.getDriver("yandex");
        urlNavigate = new UrlNavigate(driver);
        runScenario();
    }

    @Step("Сценарий: Регистрация и последующий вход в систему")
    private void runScenario() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // 1. Главная → Клик «Войти в аккаунт»
        driver.get(BASE_URL);
        urlNavigate.fromHomeToLogin();

        // 2. Страница ЛОГИНА → Клик ссылки «Зарегистрироваться»
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickRegistrationLink();

        // 3. Страница ФОРМЫ → Заполняем данные
        registerPage.fillRegistrationForm(testName, testEmail, testPassword);

        // 4. Страница ФОРМЫ → Клик кнопки «Зарегистрироваться»
        registerPage.submitRegistration();

        // 5. Ждём редирект на страницу логина после регистрации
        wait.until(ExpectedConditions.urlContains("/login"));

        // 6. Страница ЛОГИНА → Входим в систему
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        // 7. ГЛАВНЫЙ ШАГ: Ждём появления кнопки «Оформить заказ»
        // Это доказывает, что вход успешен, даже если URL не изменился.
        PageProfile profilePage = new PageProfile(driver);

        // Используем тот же надежный паттерн, что и в рабочем тесте:
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));

        // 8. Финальная проверка (дублирующая, но для ясности)
        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";

        System.out.println("✅ Тест пройден успешно! Кнопка 'Оформить заказ' найдена.");
    }
}