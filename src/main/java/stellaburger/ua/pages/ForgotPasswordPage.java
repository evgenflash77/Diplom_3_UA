package stellaburger.ua.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ForgotPasswordPage {
    private final WebDriver driver;

    // Используем рабочий локатор для поля Email из LoginPage
    @FindBy(css = "a.Auth_link__1fOlj[href='/login']")
    private WebElement loginLink;

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Клик по ссылке «Войти» на странице восстановления пароля")
    public void clickLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Ждём, пока ссылка станет кликабельной
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        loginLink.click();
    }
}