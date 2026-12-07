package page_objects.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page_objects.data.PageLocators;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;

    // Используем константы из PageLocators
    @FindBy(xpath = PageLocators.LOGIN_PAGE_EMAIL_FIELD)
    private WebElement emailField;

    @FindBy(xpath = PageLocators.LOGIN_PAGE_PASSWORD_FIELD)
    private WebElement passwordField;

    @FindBy(xpath = PageLocators.LOGIN_PAGE_SUBMIT_BUTTON)
    private WebElement submitButton;

    @FindBy(xpath = PageLocators.PERSONAL_ACCOUNT_BUTTON)
    private WebElement personalAccountButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Метод ввода email с ожиданием
    public void enterEmail(String email) {
        waitUntilClickable(emailField);
        emailField.clear();
        emailField.sendKeys(email);
    }

    // Метод ввода пароля с ожиданием
    public void enterPassword(String password) {
        waitUntilClickable(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    // Клик по кнопке «Войти» с ожиданием
    public void clickSubmit() {
        waitUntilClickable(submitButton);
        submitButton.click();
    }

    // Клик по кнопке «Личный кабинет» с ожиданием
    public void clickPersonalAccountButton() {
        waitUntilClickable(personalAccountButton);
        personalAccountButton.click();
    }

    // Универсальный метод ожидания кликабельности элемента
    private void waitUntilClickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Проверка видимости формы логина
    public boolean isLoginFormDisplayed() {
        try {
            return emailField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void openConstructor() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Передаем готовый объект By напрямую
        WebElement constructorLink = wait.until(ExpectedConditions.elementToBeClickable(
                PageLocators.HEADER_CONSTRUCTOR_LINK
        ));

        constructorLink.click();
    }
}