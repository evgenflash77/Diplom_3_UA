package stellaburger.ua.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageProfile {
    private final WebDriver driver;


    private static final String ORDER_BUTTON_XPATH =
            "//button[contains(@class, 'button_button__33qZ0') " +
                    "and contains(@class, 'button_button_type_primary__1O7Bx') " +
                    "and contains(@class, 'button_button_size_large__G21Vg')]";

    public PageProfile(WebDriver driver) {
        this.driver = driver;
        // PageFactory здесь НЕ нужен, так как мы не используем @FindBy
    }

    /**
     * Получает элемент кнопки «Оформить заказ».
     * Ищет элемент динамически в момент вызова с долгим ожиданием.
     */
    public WebElement getOrderButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // Ищем элемент именно здесь, когда он уже должен быть готов
        return wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(ORDER_BUTTON_XPATH)
        ));
    }

    /**
     * Проверяет, видна ли кнопка «Оформить заказ».
     */
    public boolean isOrderButtonVisible() {
        try {
            WebElement button = getOrderButton();
            return button.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
} 