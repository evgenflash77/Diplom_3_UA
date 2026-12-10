package stellaburger.ua.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stellaburger.ua.data.PageLocators;
import stellaburger.ua.pages.RegisterPage;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Сценарий: с главной страницы → на страницу логина (через ссылку «Войти в аккаунт»)
     */
    public RegisterPage navigateToRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get(BASE_URL);

        WebElement mainLoginBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.MAIN_PAGE_LOGIN_ACCOUNT_BUTTON)
        ));
        mainLoginBtn.click();

        wait.until(d -> d.getCurrentUrl().contains("/login"));

        WebElement regLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.REGISTRATION_BUTTON)
        ));
        regLink.click();

        wait.until(d -> d.getCurrentUrl().contains("/register"));
        return new RegisterPage(driver);
    }

    /**
     * Проверка: видна ли форма входа (поле Email)?
     * Используется в тесте регистрации.
     */
    public boolean isLoginFormDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(
                    driver.findElement(By.xpath(PageLocators.LOGIN_PAGE_EMAIL_FIELD))
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // --- Методы для авторизации ---

    /**
     * Ввод email в поле формы логина
     */
    public LoginPage enterEmail(String email) {
        WebElement emailInput = driver.findElement(By.xpath(PageLocators.LOGIN_PAGE_EMAIL_FIELD));
        emailInput.clear();
        emailInput.sendKeys(email);
        return this;
    }

    /**
     * Ввод пароля в поле формы логина
     */
    public LoginPage enterPassword(String password) {
        WebElement passwordInput = driver.findElement(By.xpath(PageLocators.LOGIN_PAGE_PASSWORD_FIELD));
        passwordInput.clear();
        passwordInput.sendKeys(password);
        return this;
    }

    /**
     * Клик по кнопке «Войти» на странице логина
     */
    public LoginPage clickSubmit() {
        WebElement submitButton = driver.findElement(By.xpath(PageLocators.LOGIN_PAGE_SUBMIT_BUTTON));
        submitButton.click();
        return this;
    }

    /**
     * Полный метод авторизации: email + пароль + клик по кнопке
     */
    public void loginWithCredentials(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
    }
}