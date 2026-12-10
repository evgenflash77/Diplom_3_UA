package stellaburger.ua.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private final WebDriver driver;

    @FindBy(css = "a[aria-current='page']")
    private WebElement constructorLink;

    @FindBy(xpath = "//button[contains(normalize-space(), 'Войти в аккаунт')]")
    private WebElement loginLinkButton;

    @FindBy(xpath = "//a[@href='/account' and contains(@class, 'AppHeader_header__link__3D_hX')]")
    private WebElement personalAccountButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickConstructorLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink));
        constructorLink.click();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickLoginLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(loginLinkButton));
        loginLinkButton.click();
    }

    public void clickPersonalAccountButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton));
        personalAccountButton.click();
    }

    public WebElement getConstructorLink() {
        return constructorLink;
    }

    /**
     * Ждёт появления кнопки «Личный кабинет» и возвращает true, если она видна.
     * Возвращает false, если таймаут истёк.
     */
    public boolean waitForPersonalAccountButtonVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOf(personalAccountButton));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}