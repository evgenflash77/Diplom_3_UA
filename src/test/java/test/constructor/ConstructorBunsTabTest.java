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
        String browser = System.getProperty("BROWSER", "chrome");
        driver = DriverFactory.getDriver(browser);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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


    @Test
    @DisplayName("TC-001: Конструктор бургеров (Кроссбраузерное тестирование)")
    @Description("Проверяет переход в конструктор бургеров и переключение между вкладками 'Булки', 'Соусы', 'Начинки'. " +
            "Браузер выбирается динамически (Chrome/Yandex) через переменную BROWSER.")
    public void testFullConstructorScenario() {
        runFullScenario();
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

        // Проверка URL (на случай редиректов)
        if (!driver.getCurrentUrl().contains("stellarburgers")) {
            driver.get(BASE_URL);
        }


        wait.until(ExpectedConditions.elementToBeClickable(homePage.getConstructorLink()))
                .click();

    }

    @Step("Шаг 2: Проверка переключения вкладок")
    private void verifyTabsSwitching() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        wait.until(ExpectedConditions.elementToBeClickable(constructorPage.getInactiveSauceTab()))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(constructorPage.getInactiveBunTab()))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(constructorPage.getInactiveIngredientsTab()))
                .click();

        System.out.println("✅ Все вкладки успешно переключены: 'Соусы', 'Булки', 'Начинки'.");
    }
}