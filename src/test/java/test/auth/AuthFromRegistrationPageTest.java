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

        // Вызываем отдельные шаги — каждый из них будет отдельным пунктом в отчёте Allure
        navigateToLoginPage(wait);
        goToRegistrationPage();
        fillRegistrationFormData();
        submitRegistrationForm();
        waitForLoginRedirect(wait);
        loginWithCredentials(wait);
        verifySuccessfulLogin(wait);
    }

    @Step("Переход с главной страницы к форме логина")
    private void navigateToLoginPage(WebDriverWait wait) {
        driver.get(BASE_URL);
        urlNavigate.fromHomeToLogin();
    }

    @Step("Переход к странице регистрации")
    private void goToRegistrationPage() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickRegistrationLink();
    }

    @Step("Заполнение формы регистрации")
    private void fillRegistrationFormData() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.fillRegistrationForm(testName, testEmail, testPassword);
    }

    @Step("Отправка формы регистрации")
    private void submitRegistrationForm() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.submitRegistration();
    }

    @Step("Ожидание редиректа после регистрации")
    private void waitForLoginRedirect(WebDriverWait wait) {
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Step("Авторизация с созданными данными")
    private void loginWithCredentials(WebDriverWait wait) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();
    }

    @Step("Проверка успешного входа по наличию кнопки 'Оформить заказ'")
    private void verifySuccessfulLogin(WebDriverWait wait) {
        PageProfile profilePage = new PageProfile(driver);
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));
        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
        System.out.println("✅ Тест пройден успешно! Кнопка 'Оформить заказ' найдена.");
    }
}