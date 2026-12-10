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
import java.util.Arrays;
import java.util.List;

import stellaburger.ua.DriverFactory;
import stellaburger.ua.pages.HomePage;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.PageProfile;
import stellaburger.ua.createuser.UserApiClient;


public class LoginViaPersonalAccountButtonTest {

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

        // Создаём пользователя один раз перед всеми прогонами
        try {
            userApiClient.createUser(testEmail, testPassword);
            userCreated = true;
            System.out.println("✅ Пользователь создан: " + testEmail);
        } catch (Exception e) {
            System.out.println("❌ Ошибка создания пользователя: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("TC-001: Вход через кнопку 'Личный кабинет' (Chrome и Yandex)")
    public void testLoginViaPersonalAccountButton() {
        List<String> browsers = Arrays.asList("chrome", "yandex");

        for (String browserName : browsers) {
            System.out.println("--- Запуск теста в браузере: " + browserName + " ---");

            driver = DriverFactory.getDriver(browserName);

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

    @Step("Сценарий: Вход через кнопку 'Личный кабинет'")
    private void runScenario() {
        driver.get(BASE_URL);

        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton(); // Теперь использует константу

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testEmail);
        loginPage.enterPassword(testPassword);
        loginPage.clickSubmit();

        PageProfile profilePage = new PageProfile(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(profilePage.getOrderButton()));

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
                System.out.println("✅ Пользователь успешно удалён: " + testEmail);
            } catch (RuntimeException e) {
                System.out.println("⚠️ Не удалось удалить пользователя (статус 404 или другая ошибка): " + e.getMessage());
                System.out.println("   Это не влияет на результат проверки входа.");
            } catch (Exception e) {
                System.out.println("⚠️ Произошла непредвиденная ошибка при удалении: " + e.getMessage());
            }
        }
    }
}