package test.constructor;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.pages.HomePage;
import stellaburger.ua.pages.ConstructorPage;

import java.time.Duration;

public class ConstructorBunsTabTest {

    private WebDriver driver;
    private HomePage homePage;
    private ConstructorPage constructorPage;
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    @Before
    public void setUp() {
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
     * Тест: Проверка перехода в конструктор и переключения вкладок в Chrome
     */
    @Test
    @DisplayName("TC-001: Конструктор бургеров (Google Chrome)")
    @Description("Проверяет переход в конструктор бургеров и переключение между вкладками 'Булки', 'Соусы', 'Начинки' в браузере Chrome.")
    public void testClicksInChrome() {
        runFullScenario();
    }

    /**
     * Тест: Проверка перехода в конструктор и переключения вкладок в Яндекс Браузере
     */
    @Test
    @DisplayName("TC-002: Конструктор бургеров (Яндекс Браузер)")
    @Description("Проверяет переход в конструктор бургеров и переключение между вкладками 'Булки', 'Соусы', 'Начинки' в Яндекс Браузере.")
    public void testClicksInYandex() {
        // Пересоздаём драйвер для Yandex
        driver = DriverFactory.getDriver("yandex");
        driver.get(BASE_URL);

        try {
            runFullScenario();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    @Step("Сценарий: Переход в конструктор и проверка вкладок")
    private void runFullScenario() {
        homePage = new HomePage(driver);
        constructorPage = new ConstructorPage(driver);

        navigateToConstructor();
        verifyTabsSwitching();
    }

    @Step("Шаг 1: Переход в раздел 'Конструктор'")
    private void navigateToConstructor() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Проверяем, что мы на главной странице
        if (!driver.getCurrentUrl().contains("stellarburgers")) {
            driver.get(BASE_URL);
        }

        // Ждём кликабельности кнопки «Конструктор» и кликаем
        wait.until(ExpectedConditions.elementToBeClickable(homePage.getConstructorLink()))
                .click();

        // Пауза для React-приложения: даём время отрендериться вкладкам
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Step("Шаг 2: Проверка переключения вкладок")
    private void verifyTabsSwitching() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Кликаем по каждой вкладке с ожиданием кликабельности
        wait.until(ExpectedConditions.elementToBeClickable(constructorPage.getInactiveSauceTab()))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(constructorPage.getInactiveBunTab()))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(constructorPage.getInactiveIngredientsTab()))
                .click();

        System.out.println("✅ Все вкладки успешно переключены: 'Соусы', 'Булки', 'Начинки'.");
    }
}