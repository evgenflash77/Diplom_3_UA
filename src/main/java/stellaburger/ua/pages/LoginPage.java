package stellaburger.ua.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;

    // Локаторы элементов формы логина
    @FindBy(xpath = "//label[contains(text(), 'Email')]/following-sibling::input[1]")
    private WebElement emailField;

    @FindBy(xpath = "//label[contains(text(), 'Пароль')]/following-sibling::input[1]")
    private WebElement passwordField;

    @FindBy(xpath = "//button[contains(normalize-space(), 'Войти')]")
    private WebElement submitButton;

    @FindBy(xpath = "//a[@href='/register']")
    private WebElement registrationLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Проверяет, загрузилась ли форма входа (по видимости поля Email)
     */
    public boolean isLoginFormDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(emailField));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Вводит email в поле формы
     */
    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    /**
     * Вводит пароль в поле формы
     */
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Кликает по кнопке «Войти» после ожидания её кликабельности
     */
    public void clickSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submitButton.click();
    }

    /**
     * Полный сценарий авторизации: ввод email, пароля и клик по кнопке «Войти»
     */
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
    }

    /**
     * Сценарий: с главной страницы → на страницу логина → переход к регистрации
     */
    public RegisterPage navigateToRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://qa-stellarburgers.education-services.ru/");

        // Ждём и кликаем кнопку «Войти в аккаунт» на главной странице
        wait.until(ExpectedConditions.elementToBeClickable(
                driver.findElement(By.xpath("//button[contains(normalize-space(), 'Войти в аккаунт')]"))
        ));
        driver.findElement(By.xpath("//button[contains(normalize-space(), 'Войти в аккаунт')]")).click();

        // Ждём загрузки страницы логина
        wait.until(d -> d.getCurrentUrl().contains("/login"));

        // Ждём и кликаем ссылку «Регистрация»
        wait.until(ExpectedConditions.elementToBeClickable(registrationLink));
        registrationLink.click();

        // Ждём перехода на страницу регистрации
        wait.until(d -> d.getCurrentUrl().contains("/register"));
        return new RegisterPage(driver);
    }
    @FindBy(css = "a.Auth_link__1fOlj[href='/forgot-password']")
    private WebElement forgotPasswordLink;

    @Step("Клик по ссылке «Восстановить пароль»")
    public void clickForgotPasswordLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink));
        forgotPasswordLink.click();
    }
}