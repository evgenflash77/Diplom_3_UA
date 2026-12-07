package constructor;

import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page_objects.DriverFactory;
import page_objects.data.PageLocators;

import java.time.Duration;

public class ConstructorSauceTest {

    private WebDriver driver;
    private static final String URL = "https://qa-stellarburgers.education-services.ru/";

    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Ошибка при закрытии браузера: " + e.getMessage());
            }
        }
    }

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

    private void runScenario() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // 1. Конструктор
        WebElement constructorLink = wait.until(
                ExpectedConditions.elementToBeClickable(PageLocators.HEADER_CONSTRUCTOR_LINK)
        );
        constructorLink.click();
        System.out.println("👉 Клик по 'Конструктор' выполнен.");

        // Пауза для React
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 2. Соусы
        WebElement sauceTab = wait.until(
                ExpectedConditions.elementToBeClickable(PageLocators.INACTIVE_SAUCES_TAB)
        );
        sauceTab.click();
        System.out.println("👉 Клик по 'Соусы' выполнен.");

        // 3. Булки
        WebElement bunTab = wait.until(
                ExpectedConditions.elementToBeClickable(PageLocators.INACTIVE_BUNS_TAB)
        );
        bunTab.click();
        System.out.println("👉 Клик по 'Булки' выполнен.");

        // 4. Начинки — ищем по тексту 'Начинки' без привязки к активности
        WebElement fillingTab = driver.findElement(
                By.xpath("//div[.//span[text()='Начинки']]")
        );
        fillingTab.click();
        System.out.println("👉 Клик по 'Начинки' выполнен.");
    }
}