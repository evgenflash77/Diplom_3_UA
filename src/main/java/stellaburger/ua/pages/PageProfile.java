package stellaburger.ua.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import stellaburger.ua.data.PageLocators;

public class PageProfile {
    private final WebDriver driver;

    public PageProfile(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Получает элемент кнопки «Оформить заказ».
     * Использует ожидание: элемент должен быть видимым и кликабельным.
     * Время ожидания увеличено до 30 сек, чтобы учесть загрузку профиля после входа.
     */
    public WebElement getOrderButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // ВАЖНО: Используем именно PROFILE_ORDER_BUTTON (без лишнего "_PAGE_")
        return wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(PageLocators.PROFILE_ORDER_BUTTON)
        ));
    }

    /**
     * Проверяет, видна ли кнопка «Оформить заказ».
     * Возвращает true, если кнопка найдена и видна, иначе false.
     * Не выбрасывает ошибку, если кнопка еще не загрузилась.
     */
    public boolean isOrderButtonVisible() {
        try {
            WebElement button = getOrderButton();
            return button.isDisplayed();
        } catch (Exception e) {
            // Если элемент не найден за 30 секунд или не кликабельен — возвращаем false
            return false;
        }
    }
}