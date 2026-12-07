package test_login;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import page_objects.DriverFactory; // <-- Подключаем нашу фабрику
import page_objects.pages.LoginPage;
import page_objects.pages.PageProfile;
import page_objects.createuser.UserApiClient;

public class PersonalAccountTest {

    private WebDriver driver;
    private String testEmail;
    private String testPassword;
    private UserApiClient userApiClient;
    private boolean userCreated = false;
    private final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    @Before
    public void setUp() {
        userApiClient = new UserApiClient();
        testEmail = "test_user_" + System.currentTimeMillis() + "@example.com";
        testPassword = "password";
        userApiClient.createUser(testEmail, testPassword);
        userCreated = true;
    }

    @Test
    public void testLoginViaPersonalAccountButton_Chrome() {
        // ИСПРАВЛЕНИЕ: Используем DriverFactory вместо WebDriverManager
        driver = DriverFactory.getDriver("chrome");
        runScenario();
    }

    @Test
    public void testLoginViaPersonalAccountButton_Yandex() {
        // ИСПРАВЛЕНИЕ: Используем DriverFactory вместо ручной настройки
        driver = DriverFactory.getDriver("yandex");
        runScenario();
    }

    private void runScenario() {
        // 1. Открываем главную страницу
        driver.get(BASE_URL);

        // 2. Используем Page Object для клика по кнопке «Личный кабинет»
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonalAccountButton();

        // 3. Вводим данные и логинимся
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        // 4. Ждём кнопку «Оформить заказ» на странице профиля
        PageProfile profilePage = new PageProfile(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));

        // 5. Ассерт: проверяем, что кнопка видна
        assert profilePage.isOrderButtonVisible() : "Кнопка 'Оформить заказ' не найдена. Вход не выполнен.";
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (userCreated) {
            userApiClient.deleteUser(testEmail);
        }
    }
}