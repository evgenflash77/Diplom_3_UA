package stellaburger.ua.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import stellaburger.ua.data.PageLocators;

public class RegisterPage {
    private final WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- МЕТОДЫ ДЛЯ НАВИГАЦИИ (Переход и возврат) ---

    /**
     * Клик по ссылке «Зарегистрироваться» НА СТРАНИЦЕ ЛОГИНА.
     * Ведёт на форму регистрации.
     */
    public void clickRegistrationLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.REGISTRATION_LINK)
        )).click();
    }

    /**
     * Клик по кнопке «Войти» на странице регистрации.
     * Позволяет вернуться на страницу логина.
     */
    public void clickLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.REGISTRATION_LOGIN_BUTTON)
        )).click();
    }

    // --- МЕТОДЫ ДЛЯ ОТПРАВКИ ДАННЫХ (Твои основные методы) ---

    /**
     * Клик по кнопке «Зарегистрироваться» НА СТРАНИЦЕ ФОРМЫ.
     * Отправляет данные.
     */
    public void clickRegister() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.REGISTRATION_FORM_SUBMIT_BUTTON)
        )).click();
    }

    // --- МЕТОДЫ ДЛЯ ВВОДА ДАННЫХ (Твои основные методы) ---

    public void enterName(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(PageLocators.REGISTRATION_NAME_FIELD)
        )).sendKeys(name);
    }

    public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(PageLocators.REGISTRATION_EMAIL_FIELD)
        )).sendKeys(email);
    }

    public void enterPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(PageLocators.REGISTRATION_PASSWORD_FIELD)
        )).sendKeys(password);
    }

    // --- МЕТОДЫ-ОБЁРТКИ ДЛЯ СОВМЕСТИМОСТИ (Чтобы не было ошибок Cannot resolve) ---

    /**
     * Заполняет всю форму регистрации одним вызовом.
     * Вызывает существующие методы enterName, enterEmail, enterPassword.
     */
    public void fillRegistrationForm(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
    }

    /**
     * Отправляет форму регистрации.
     * Просто вызывает существующий метод clickRegister().
     */
    public void submitRegistration() {
        clickRegister();
    }

    /**
     * Получает текст сообщения об ошибке.
     * Если ошибки нет, возвращает пустую строку (чтобы тест не падал).
     */
    public String getErrorMessageText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // Короткое ожидание для ошибки
        try {
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(PageLocators.REGISTRATION_ERROR_MESSAGE)
            ));
            return errorElement.getText();
        } catch (Exception e) {
            // Если ошибки нет или она не появилась за 5 секунд, возвращаем пустую строку
            return "";
        }
    }
}
