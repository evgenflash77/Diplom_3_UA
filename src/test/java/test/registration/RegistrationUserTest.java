package test.registration;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import stellaburger.ua.DriverFactory;
import stellaburger.ua.UrlNavigate;
import stellaburger.ua.pages.RegisterPage;
import stellaburger.ua.pages.LoginPage;

public class RegistrationUserTest {

    private WebDriver driver;
    private UrlNavigate navigator;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        // ВЫБОР БРАУЗЕРА: из системной переменной BROWSER, по умолчанию "chrome"
        String browser = System.getProperty("BROWSER", "chrome");

        // Создание драйвера через фабрику
        driver = DriverFactory.getDriver(browser);

        // Установка неявного ожидания (стандартная практика, заменяет лишние sleep)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        initPages();
    }

    private void initPages() {
        navigator = new UrlNavigate(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
    }


    @Test
    @DisplayName("TC-REG-001: Успешная регистрация пользователя (кроссбраузерное тестирование)")
    @Step("Основной сценарий: Успешная регистрация")
    public void testSuccessfulRegistration() {
        runRegistrationFlow();
    }


    private void runRegistrationFlow() {
        navigateToRegistrationPage();
        fillAndSubmitRegistrationForm();
        waitForRedirectToLogin();
        verifyLoginFormIsDisplayed();
    }

    @Step("Шаг 1: Переход на страницу регистрации")
    private void navigateToRegistrationPage() {
        navigator.toRegistrationPage();
        Allure.attachment("URL после перехода", driver.getCurrentUrl());
    }

    @Step("Шаг 2: Заполнение формы регистрации и отправка")
    private void fillAndSubmitRegistrationForm() {
        long timestamp = System.currentTimeMillis();
        String testEmail = "maksi_test_" + timestamp + "@example.com";
        String testPassword = "SecurePass123";

        registerPage.enterName("MaksiTestUser");
        registerPage.enterEmail(testEmail);
        registerPage.enterPassword(testPassword);
        registerPage.clickLoginButton();

        System.out.println("✅ Форма регистрации заполнена и отправлена.");

        // Сохраняем данные для отчёта
        Allure.parameter("Email", testEmail);
        Allure.parameter("Password", testPassword);
    }

    @Step("Шаг 3: Ожидание редиректа на страницу логина (/login)")
    private void waitForRedirectToLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(webDriver -> webDriver.getCurrentUrl().contains("/login"));
        System.out.println("✅ Редирект на страницу логина произошёл.");
    }

    @Step("Шаг 4: Проверка отображения формы входа (успешность регистрации)")
    private void verifyLoginFormIsDisplayed() {
        boolean isFormVisible = loginPage.isLoginFormDisplayed();

        if (!isFormVisible) {
            throw new AssertionError("❌ Форма входа НЕ отображается после регистрации.");
        }

        System.out.println("✅ Успешная регистрация подтверждена.");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("🏁 Браузер закрыт после теста");
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка при закрытии браузера: " + e.getMessage());
            }
        }
    }
} 