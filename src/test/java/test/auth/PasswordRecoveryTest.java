package test.auth;


import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.UrlNavigate;
import stellaburger.ua.createuser.UserApiClient;
import stellaburger.ua.data.PageLocators;
import stellaburger.ua.pages.ForgotPasswordPage;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.PageProfile;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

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

        // Создаём пользователя через API один раз перед запуском тестов
        userApiClient.createUser(testEmail, testPassword);
        userCreated = true;
    }

    @Test
    @DisplayName("TC-001: Восстановление пароля и вход (Chrome и Yandex)")
    public void testLoginViaForgotPassword() {
        // Список браузеров для проверки в рамках одного теста
        List<String> browsers = Arrays.asList("chrome", "yandex");

        for (String browserName : browsers) {
            System.out.println("--- Запуск теста в браузере: " + browserName + " ---");

            // Инициализация драйвера через фабрику (требование ревьюера)
            driver = DriverFactory.getDriver(browserName);
            urlNavigate = new UrlNavigate(driver);

            try {
                runScenario();
            } finally {
                // Гарантированно закрываем браузер после каждого прогона
                if (driver != null) {
                    driver.quit();
                    driver = null;
                }
            }
        }
    }

    @Step("Запуск сценария проверки восстановления пароля")
    private void runScenario() {
        // 1. Открываем главную
        driver.get(BASE_URL);

        // 2. Переходим на страницу логина
        urlNavigate.fromHomeToLogin();

        // 3. Кликаем ссылку «Восстановить пароль»
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement forgotLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(PageLocators.FORGET_PASSWORD_BUTTON)
        ));
        forgotLink.click();

        // 4. Сразу кликаем «Войти» на странице восстановления (без ввода email)
        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.clickLoginButton();

        // 5. Ждём перехода на страницу логина
        wait.until(ExpectedConditions.urlContains("/login"));

        // 6. Логинимся под тем же пользователем
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        // 7. Ждём кнопку «Оформить заказ»
        PageProfile profilePage = new PageProfile(driver);
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));

        // 8. Проверка результата
        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
    }

    @After
    public void tearDown() {
        // Дополнительная страховка: если драйвер остался висеть
        if (driver != null) {
            driver.quit();
        }

        // Удаляем тестового пользователя
        if (userCreated) {
            try {
                userApiClient.deleteUser(testEmail);
            } catch (Exception e) {
                System.out.println("Не удалось удалить пользователя: " + e.getMessage());
            }
        }
    }
} 