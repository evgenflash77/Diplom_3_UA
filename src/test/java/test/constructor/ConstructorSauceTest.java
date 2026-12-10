package test.constructor;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.data.PageLocators;

import java.time.Duration;

public class ConstructorSauceTest {

    private WebDriver driver;
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    @Before
    public void setUp() {
        // Базовая подготовка: создаем драйвер для Chrome (по умолчанию)
        driver = DriverFactory.getDriver("chrome");
        driver.get(BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка при закрытии браузера: " + e.getMessage());
            }
        }
    }

    /**
     * Тест: Проверка переключения на вкладку "Соусы" в Chrome
     */
    @Test
    @DisplayName("TC-003: Вкладка 'Соусы' в Google Chrome")
    @Description("Проверяет переход в конструктор бургеров и активацию вкладки 'Соусы' в браузере Chrome.")
    public void testClickSauceTabInChrome() {
        runFullScenario();
    }

    /**
     * Тест: Проверка переключения на вкладку "Соусы" в Яндекс Браузере
     * Примечание: Здесь мы пересоздаем драйвер, чтобы изолировать среду Yandex.
     */
    @Test
    @DisplayName("TC-004: Вкладка 'Соусы' в Яндекс Браузере")
    @Description("Проверяет переход в конструктор бургеров и активацию вкладки 'Соусы' в Яндекс Браузере.")
    public void testClickSauceTabInYandex() {
        // Пересоздаем драйвер специально для этого теста
        driver = DriverFactory.getDriver("yandex");
        driver.get(BASE_URL);

        try {
            runFullScenario();
        } finally {
            // Гарантируем закрытие даже если тест упадет
            if (driver != null) {
                driver.quit();
            }
        }
    }

    @Step("Сценарий: Переход в конструктор и клик по вкладке 'Соусы'")
    private void runFullScenario() {
        navigateToConstructor();
        clickSauceTabAndVerify();
    }

    @Step("Шаг 1: Переход в раздел 'Конструктор'")
    private void navigateToConstructor() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Ждем, пока кнопка конструктора станет кликабельной
        wait.until(ExpectedConditions.elementToBeClickable(PageLocators.HEADER_CONSTRUCTOR_LINK))
                .click();

        // Пауза необходима для React-приложения (Stellar Burgers), чтобы отрендерились вкладки
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Step("Шаг 2: Клик по вкладке 'Соусы' и проверка активности")
    private void clickSauceTabAndVerify() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Находим вкладку "Соусы" (ту, которая НЕ активна в данный момент)
        WebElement sauceTab = wait.until(ExpectedConditions.elementToBeClickable(PageLocators.INACTIVE_SAUCES_TAB));
        sauceTab.click();

        // Дополнительная проверка: убеждаемся, что вкладка действительно стала активной
        // Ищем элемент с классом tab_tab_type_current__ и текстом "Соусы"
        By activeSauceLocator = By.xpath(
                "//div[contains(@class, 'tab_tab_type_current__') and .//span[text()='Соусы']]"
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(activeSauceLocator));

        System.out.println("✅ Вкладка 'Соусы' успешно активирована.");
    }
}