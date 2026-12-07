package page_objects.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import page_objects.data.PageLocators;

public class RegisterPage {
    private final WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнение поля «Имя»
    public void enterName(String name) {
        WebElement field = driver.findElement(By.xpath(PageLocators.REGISTRATION_NAME_FIELD));
        field.clear();
        field.sendKeys(name);
    }

    // Заполнение поля «Email»
    public void enterEmail(String email) {
        WebElement field = driver.findElement(By.xpath(PageLocators.REGISTRATION_EMAIL_FIELD));
        field.clear();
        field.sendKeys(email);
    }

    // Заполнение поля «Пароль»
    public void enterPassword(String password) {
        WebElement field = driver.findElement(By.xpath(PageLocators.REGISTRATION_PASSWORD_FIELD));
        field.clear();
        field.sendKeys(password);
    }

    // Клик по ссылке «Зарегистрироваться» (переход на страницу регистрации)
    public void clickRegistrationLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.REGISTRATION_BUTTON)
        ));
        link.click();
    }

    // Клик по кнопке «Зарегистрироваться» внутри формы (отправка данных)
    public void clickRegister() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Зарегистрироваться']")
        ));
        button.click();
    }
} 