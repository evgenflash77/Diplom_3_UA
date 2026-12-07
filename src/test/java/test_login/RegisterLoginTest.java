package test_login;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import page_objects.DriverFactory; // Подключаем фабрику драйверов
import page_objects.pages.LoginPage;
import page_objects.pages.RegisterPage;
import page_objects.pages.PageProfile;
import page_objects.UrlNavigate;
import page_objects.createuser.UserApiClient;

public class RegisterLoginTest {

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
        userCreated = false; // создаём через форму, а не API
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        // Пытаемся удалить пользователя через API
        if (!userCreated) {
            try {
                userApiClient.deleteUser(testEmail);
            } catch (Exception e) {
                System.out.println("Не удалось удалить пользователя: " + e.getMessage());
            }
        }
    }

    @Test
    public void testLoginViaRegisterForm_Chrome() {
        // Используем DriverFactory вместо WebDriverManager
        driver = DriverFactory.getDriver("chrome");
        urlNavigate = new UrlNavigate(driver);
        runScenario();
    }

    @Test
    public void testLoginViaRegisterForm_Yandex() {
        // Используем DriverFactory вместо ручной настройки
        driver = DriverFactory.getDriver("yandex");
        urlNavigate = new UrlNavigate(driver);
        runScenario();
    }

    private void runScenario() {
        // 1. Открываем главную страницу
        driver.get(BASE_URL);

        // 2. Кликаем «Войти в аккаунт» (с главной страницы)
        urlNavigate.fromHomeToLogin();

        // 3. Кликаем ссылку «Зарегистрироваться» (уже с страницы логина)
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickRegistrationLink();

        // 4. Заполняем форму регистрации
        registerPage.enterName(testName);
        registerPage.enterEmail(testEmail);
        registerPage.enterPassword(testPassword);

        // 5. Отправляем форму — кликаем «Зарегистрироваться» внутри формы
        registerPage.clickRegister();

        // 6. Ждём перехода на страницу логина (после успешной регистрации)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.urlContains("/login"));

        // 7. Логинимся (вводим те же данные, что и при регистрации)
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        // 8. Ждём кнопку «Оформить заказ» на странице профиля
        PageProfile profilePage = new PageProfile(driver);
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));

        // 9. Ассерт: проверяем, что кнопка видна
        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
    }
}