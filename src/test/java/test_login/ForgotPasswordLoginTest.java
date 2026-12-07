package test_login;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import page_objects.DriverFactory; // <-- Подключаем нашу фабрику
import page_objects.pages.LoginPage;
import page_objects.pages.ForgotPasswordPage;
import page_objects.pages.PageProfile;
import page_objects.UrlNavigate;
import page_objects.data.PageLocators;
import page_objects.createuser.UserApiClient;

public class ForgotPasswordLoginTest {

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

        // Создаём пользователя через API
        userApiClient.createUser(testEmail, testPassword);
        userCreated = true;
    }

    @Test
    public void testLoginViaForgotPassword_Chrome() {
        // ИСПРАВЛЕНИЕ: Используем DriverFactory вместо WebDriverManager
        driver = DriverFactory.getDriver("chrome");
        urlNavigate = new UrlNavigate(driver);
        runScenario();
    }

    @Test
    public void testLoginViaForgotPassword_Yandex() {
        // ИСПРАВЛЕНИЕ: Используем DriverFactory вместо ручной настройки
        driver = DriverFactory.getDriver("yandex");
        urlNavigate = new UrlNavigate(driver);
        runScenario();
    }

    private void runScenario() {
        // 1. Открываем главную
        driver.get(BASE_URL);

        // 2. Переходим на страницу логина
        urlNavigate.fromHomeToLogin();

        // 3. Кликаем ссылку «Восстановить пароль» на странице логина
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement forgotLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(PageLocators.FORGET_PASSWORD_BUTTON)
        ));
        forgotLink.click();

        // 4. Сразу кликаем «Войти» на странице восстановления (поле email НЕ трогаем!)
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

        // 8. Ассерт
        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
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