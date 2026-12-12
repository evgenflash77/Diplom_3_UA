package test.constructor;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import stellaburger.ua.DriverFactory;
import stellaburger.ua.pages.ConstructorPage;



public class ConstructorSauceTest {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    /**
     * Тест: Проверка переключения на вкладку "Соусы" в Chrome
     */
    @Test
    @DisplayName("TC-003: Вкладка 'Соусы' в Google Chrome")
    @Description("Проверяет переход в конструктор бургеров и активацию вкладки 'Соусы' в браузере Chrome.")
    public void testClickSauceTabInChrome() {
        WebDriver driver = null;
        try {
            driver = DriverFactory.getDriver("chrome");
            driver.get(BASE_URL);

            ConstructorPage constructorPage = new ConstructorPage(driver);
            runFullScenario(constructorPage);

        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    /**
     * Тест: Проверка переключения на вкладку "Соусы" в Яндекс Браузере
     */
    @Test
    @DisplayName("TC-004: Вкладка 'Соусы' в Яндекс Браузере")
    @Description("Проверяет переход в конструктор бургеров и активацию вкладки 'Соусы' в Яндекс Браузере.")
    public void testClickSauceTabInYandex() {
        WebDriver driver = null;
        try {
            driver = DriverFactory.getDriver("yandex");
            driver.get(BASE_URL);

            ConstructorPage constructorPage = new ConstructorPage(driver);
            runFullScenario(constructorPage);

        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    @Step("Сценарий: Переход в конструктор и клик по вкладке 'Соусы'")
    private void runFullScenario(ConstructorPage constructorPage) {
        constructorPage.navigateToConstructor();
        constructorPage.clickSauceTab();
        constructorPage.verifySauceTabIsActive();
    }
}