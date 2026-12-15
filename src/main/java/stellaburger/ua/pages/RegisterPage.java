package stellaburger.ua.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private final WebDriver driver;

    // Локаторы теперь объявлены как поля с @FindBy
    @FindBy(xpath = "//a[@href='/register']")
    private WebElement registrationLink;

    @FindBy(xpath = "//a[@class='Auth_link__1fOlj' and text()='Войти']")
    private WebElement loginButton;

    @FindBy(xpath = "//button[contains(@class, 'button_button__33qZ0') and contains(@class, 'button_button_type_primary__1O7Bx')]")
    private WebElement submitButton;

    @FindBy(xpath = "//label[contains(text(), 'Имя')]/following-sibling::input[1]")
    private WebElement nameField;

    @FindBy(xpath = "//label[contains(text(), 'Email')]/following-sibling::input[1]")
    private WebElement emailField;

    @FindBy(xpath = "//label[contains(text(), 'Пароль')]/following-sibling::input[1]")
    private WebElement passwordField;

    @FindBy(xpath = "//p[contains(@class, 'input__error') and contains(@class, 'text_type_main-default')]")
    private WebElement errorMessageElement;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        // Инициализируем все поля с @FindBy
        PageFactory.initElements(driver, this);
    }

    /**
     * Клик по ссылке «Зарегистрироваться» НА СТРАНИЦЕ ЛОГИНА.
     */
    @Step("Клик по ссылке «Зарегистрироваться»")
    public void clickRegistrationLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(registrationLink)).click();
    }

    /**
     * Клик по кнопке «Войти» на странице регистрации.
     */
    @Step("Клик по кнопке «Войти» на странице регистрации")
    public void clickLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    /**
     * Клик по кнопке «Зарегистрироваться» НА СТРАНИЦЕ ФОРМЫ.
     */
    @Step("Отправка формы регистрации")
    public void clickRegister() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    /**
     * Ввод имени.
     */
    @Step("Ввод имени: {name}")
    public void enterName(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(nameField)).sendKeys(name);
    }

    /**
     * Ввод email.
     */
    @Step("Ввод email: {email}")
    public void enterEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(email);
    }

    /**
     * Ввод пароля.
     */
    @Step("Ввод пароля")
    public void enterPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(password);
    }

    /**
     * Заполняет всю форму регистрации одним вызовом.
     */
    @Step("Заполнение формы регистрации")
    public void fillRegistrationForm(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
    }

    /**
     * Отправляет форму регистрации.
     */
    @Step("Отправка формы регистрации")
    public void submitRegistration() {
        clickRegister();
    }

    /**
     * Получает текст сообщения об ошибке.
     */
    @Step("Получение текста ошибки")
    public String getErrorMessageText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessageElement));
            return errorMessageElement.getText();
        } catch (Exception e) {
            return "";
        }
    }
}