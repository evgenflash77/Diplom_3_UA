package test.auth;

import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.UrlNavigate;
import stellaburger.ua.createuser.UserApiClient;
import stellaburger.ua.pages.ForgotPasswordPage;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.PageProfile;

public class PasswordRecoveryTest {

    private WebDriver driver;
    private String testEmail;
    private String testPassword;
    private UserApiClient userApiClient;
    private boolean userCreated = false;
    private final String BASE_URL = "https://qa-stellarburgers.education-services.ru/login";
    private UrlNavigate urlNavigate;

    @Before
    public void setUp() {
        userApiClient = new UserApiClient();
        testEmail = "test_fp_" + System.currentTimeMillis() + "@example.com";
        testPassword = "password123";

        userApiClient.createUser(testEmail, testPassword);
        userCreated = true;
    }

    @Test
    @DisplayName("TC-001: Восстановление пароля и вход (Chrome и Yandex)")
    public void testLoginViaForgotPassword() {
        List<String> browsers = Arrays.asList("chrome", "yandex");

        for (String browserName : browsers) {
            System.out.println("--- Запуск теста в браузере: " + browserName + " ---");

            driver = DriverFactory.getDriver(browserName);
            urlNavigate = new UrlNavigate(driver);

            try {
                runScenario();
            } finally {
                if (driver != null) {
                    driver.quit();
                    driver = null;
                }
            }
        }
    }

    @Step("Запуск сценария проверки восстановления пароля")
    private void runScenario() {
        // 1. Открываем главную страницу
        driver.get(BASE_URL);

        // 2. Переходим на страницу логина
        urlNavigate.fromHomeToLogin();

        // 3. Кликаем ссылку «Забыли пароль»
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPasswordLink();

        // 4. Ждём перехода на страницу восстановления
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(d -> d.getCurrentUrl().contains("/forgot-password"));

        // 5. Кликаем кнопку «Войти» на странице восстановления
        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.clickLoginButton();

        // 6. Ждём возврата на страницу логина
        wait.until(d -> d.getCurrentUrl().contains("/login"));

        // 7. Входим под тем же пользователем
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();




        // 9. Проверяем наличие кнопки «Оформить заказ»
        PageProfile profilePage = new PageProfile(driver);


        // 10. Финальная проверка
        assert profilePage.isOrderButtonVisible() :
                "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }

        if (userCreated) {
            try {
                userApiClient.deleteUser(testEmail);
            } catch (Exception e) {
                System.out.println("Не удалось удалить пользователя: " + e.getMessage());
            }
        }
    }
} 