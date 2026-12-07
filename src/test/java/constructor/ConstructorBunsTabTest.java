package constructor;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page_objects.DriverFactory;
import page_objects.data.PageLocators;

import java.time.Duration;

public class ConstructorBunsTabTest {

    private WebDriver driver;
    private static final String URL = "https://qa-stellarburgers.education-services.ru/";

    @Test
    public void testClicksInYandex() {
        System.out.println("🚀 Запуск теста в Яндекс Браузере...");
        driver = DriverFactory.getDriver("yandex");
        driver.get(URL);
        runScenario();
        System.out.println("✅ Тест в Яндекс Браузере завершен успешно.");
    }


    @Test
    public void testClicksInChrome() {
        System.out.println("🚀 Запуск теста в Chrome...");
        driver = DriverFactory.getDriver("chrome");
        driver.get(URL);
        runScenario();
        System.out.println("✅ Тест в Chrome завершен успешно.");
    }

    /**
     * Единый метод сценария: только клики.
     * Если здесь возникнет ошибка (элемент не найден), тест упадет.
     * Если дойдет до конца — значит, клики сработали.
     */
    private void runScenario() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // 1. Клик на ссылку "Конструктор" в шапке
        // Ждем, пока элемент станет кликабельным
        WebElement constructorLink = wait.until(
                ExpectedConditions.elementToBeClickable(PageLocators.HEADER_CONSTRUCTOR_LINK)
        );
        constructorLink.click();
        System.out.println("👉 Клик по 'Конструктор' выполнен.");

        // ВАЖНО: Пауза 2-3 секунды, чтобы React отрисовал вкладки конструктора.
        // Без этого Selenium попытается кликнуть по элементу, которого еще нет в DOM.
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 2. Клик на вкладку "Соусы"
        // Используем локатор неактивной вкладки (он сработает, даже если вкладка активна,
        // но нам важно просто найти элемент по тексту)
        WebElement sauceTab = wait.until(
                ExpectedConditions.elementToBeClickable(PageLocators.INACTIVE_SAUCES_TAB)
        );
        sauceTab.click();
        System.out.println("👉 Клик по 'Соусы' выполнен.");

        // 3. Клик на вкладку "Булки"
        WebElement bunTab = wait.until(
                ExpectedConditions.elementToBeClickable(PageLocators.INACTIVE_BUNS_TAB)
        );
        bunTab.click();
        System.out.println("👉 Клик по 'Булки' выполнен.");

        // Если код дошел сюда без ошибок — значит, все клики прошли успешно.
    }
    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit(); // Закрывает окно браузера
            } catch (Exception e) {
                System.out.println("Ошибка при закрытии браузера: " + e.getMessage());
            }
        }
    }
}