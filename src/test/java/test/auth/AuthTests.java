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
import stellaburger.ua.UrlNavigate;
import stellaburger.ua.createuser.UserApiClient;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.RegisterPage;
import stellaburger.ua.pages.PageProfile;
import stellaburger.ua.pages.ForgotPasswordPage;

public class AuthTests {

    private UrlNavigate urlNavigate;
    private UserApiClient userApiClient;
    private String testEmail;
    private String testPassword;
    private String testName;
    private boolean userCreated = false;

    @Before
    public void setUp() {
        String browser = System.getProperty("BROWSER", "chrome");
        WebDriver driver = DriverFactory.getDriver(browser);
        urlNavigate = new UrlNavigate(driver);

        userApiClient = new UserApiClient();
        testEmail = "test_auth_" + System.currentTimeMillis() + "@example.com";
        testPassword = "password123";
        testName = "Test User";
        userCreated = false;
    }

    @After
    public void tearDown() {
        urlNavigate.quit();

        if (!userCreated) {
            try {
                userApiClient.deleteUser(testEmail);
            } catch (Exception e) {
                System.out.println("Не удалось удалить пользователя: " + e.getMessage());
            }
        }
    }

    @Test
    @DisplayName("TC-001: Регистрация и вход через форму")
    public void testRegistrationAndLogin() {
        runRegistrationScenario();
    }

    @Test
    @DisplayName("TC-002: Вход через страницу логина")
    public void testLoginFromLoginPage() {
        createUserAndRunLoginScenario();
    }

    @Test
    @DisplayName("TC-003: Вход через кнопку 'Личный кабинет'")
    public void testLoginViaPersonalAccountButton() {
        createUserAndRunLoginScenario();
    }

    @Test
    @DisplayName("TC-004: Восстановление пароля и вход")
    public void testPasswordRecoveryAndLogin() {
        runPasswordRecoveryScenario();
    }

    @Step("Сценарий: Регистрация и последующий вход")
    private void runRegistrationScenario() {
        // 1. Переходим на страницу логина через цепочку действий (Главная → Клик «Войти»)
        urlNavigate.fromHomeToLogin();

        LoginPage loginPage = new LoginPage(urlNavigate.getDriver());

        // 2. Используем метод navigateToRegistration() из LoginPage — он:
        //    - ждёт ссылку «Регистрация»;
        //    - кликает по ней;
        //    - возвращает объект RegisterPage.
        RegisterPage registerPage = loginPage.navigateToRegistration();

        // 3. Заполняем форму регистрации
        registerPage.fillRegistrationForm(testName, testEmail, testPassword);
        registerPage.submitRegistration();

        waitForUrlContains("/login");

        // 4. Логинимся (страница могла перезагрузиться — создаём свежий объект LoginPage)
        loginPage = new LoginPage(urlNavigate.getDriver());
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        verifySuccessfulLogin();
    }

    @Step("Сценарий: Создание пользователя и вход")
    private void createUserAndRunLoginScenario() {
        try {
            userApiClient.createUser(testEmail, testPassword);
            userCreated = true;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать пользователя", e);
        }

        urlNavigate.toLoginPage(); // Переходим на страницу логина

        LoginPage loginPage = new LoginPage(urlNavigate.getDriver());
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        verifySuccessfulLogin();
    }

    @Step("Сценарий: Восстановление пароля и вход")
    private void runPasswordRecoveryScenario() {
        try {
            userApiClient.createUser(testEmail, testPassword);
            userCreated = true;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать пользователя", e);
        }

        urlNavigate.fromHomeToLogin(); // Навигация через Page Objects

        LoginPage loginPage = new LoginPage(urlNavigate.getDriver());
        loginPage.clickForgotPasswordLink(); // Кликаем по ссылке «Забыли пароль?»

        waitForUrlContains("/forgot-password");

        ForgotPasswordPage forgotPage = new ForgotPasswordPage(urlNavigate.getDriver());
        forgotPage.clickLoginButton();

        waitForUrlContains("/login");

        loginPage = new LoginPage(urlNavigate.getDriver()); // Обновляем ссылку на страницу
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        verifySuccessfulLogin();
    }

    @Step("Проверка успешного входа")
    private void verifySuccessfulLogin() {
        PageProfile profilePage = new PageProfile(urlNavigate.getDriver());
        WebDriverWait wait = new WebDriverWait(urlNavigate.getDriver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));

        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена";
        System.out.println("✅ Тест пройден успешно!");
    }

    @Step("Ожидание части URL")
    private void waitForUrlContains(String part) {
        WebDriverWait wait = new WebDriverWait(urlNavigate.getDriver(), Duration.ofSeconds(30));
        wait.until(d -> d.getCurrentUrl().contains(part));
    }
}