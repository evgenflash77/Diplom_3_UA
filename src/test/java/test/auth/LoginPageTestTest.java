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
        // Получаем браузер из переменной окружения, по умолчанию — Chrome
        String browser = System.getProperty("BROWSER", "chrome");
        driver = DriverFactory.getDriver(browser);

        // Создаём тестового пользователя
        userApiClient = new UserApiClient();
        testEmail = "test_user_" + System.currentTimeMillis() + "@example.com";
        testPassword = "password";
        userApiClient.createUser(testEmail, testPassword);
        userCreated = true;
    }

    @Test
    @DisplayName("TC-001: Вход в систему")
    public void testLogin() {
        runScenario();
    }

    @Step("Запуск сценария: открытие страницы, ввод данных, вход и проверка кнопки заказа")
    private void runScenario() {
        driver.get(BASE_URL);
        System.out.println("Текущий URL: " + driver.getCurrentUrl());
        System.out.println("Заголовок: " + driver.getTitle());

        LoginPage loginPage = new LoginPage(driver);

        if (!loginPage.isLoginFormDisplayed()) {
            throw new IllegalStateException("Форма входа не загрузилась!");
        }

        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        PageProfile profilePage = new PageProfile(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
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
                // Логика обработки ошибки опущена для краткости
            }
        }
    }
} 