package test.registration;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.pages.LoginPage;
import stellaburger.ua.pages.RegisterPage;
import static org.junit.Assert.assertTrue;

@DisplayName("Тестирование валидации пароля при регистрации")
public class RegisterUserWrongPasswordTest {

    private WebDriver driver;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("TC-005: Проверка ошибки при коротком пароле (Chrome)")
    @Description("Сценарий: Главная -> Логин -> Регистрация -> Ввод пароля '123' -> Проверка сообщения об ошибке в Chrome")
    public void testRegistrationWithShortPasswordInChrome() {
        runScenario("chrome");
    }

    @Test
    @DisplayName("TC-006: Проверка ошибки при коротком пароле (Yandex)")
    @Description("Сценарий: Главная -> Логин -> Регистрация -> Ввод пароля '123' -> Проверка сообщения об ошибке в Yandex Browser")
    public void testRegistrationWithShortPasswordInYandex() {
        runScenario("yandex");
    }

    @Step("Запуск сценария валидации пароля в браузере: {browserName}")
    private void runScenario(String browserName) {
        driver = DriverFactory.getDriver(browserName);
        navigateToRegistrationPage();
        fillRegistrationFormWithShortPassword();
        submitRegistrationForm();
        verifyErrorMessageAppeared();
    }

    @Step("Переход на страницу регистрации через цепочку ссылок")
    private void navigateToRegistrationPage() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        registerPage = loginPage.navigateToRegistration();
    }

    @Step("Заполнение формы регистрации некорректными данными (короткий пароль)")
    private void fillRegistrationFormWithShortPassword() {
        registerPage.fillRegistrationForm(
                "MaksiTestUser",
                "maksi_test@example.com",
                "123" // Короткий пароль для проверки валидации
        );
    }

    @Step("Отправка формы регистрации")
    private void submitRegistrationForm() {
        registerPage.submitRegistration();
    }

    @Step("Проверка отображения сообщения об ошибке")
    private void verifyErrorMessageAppeared() {
        String errorMessageText = registerPage.getErrorMessageText();


        assertTrue("Сообщение об ошибке не появилось на странице", !errorMessageText.isEmpty());

        System.out.println("✅ Найдено сообщение об ошибке: '" + errorMessageText + "'");
    }
} 