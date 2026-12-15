package test.constructor;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

import stellaburger.ua.DriverFactory;
import stellaburger.ua.pages.ConstructorPage;

public class ConstructorSauceTest {

    private WebDriver driver;
    private ConstructorPage constructorPage;
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    @Before
    public void setUp() {
        // 1. Выбираем браузер ДИНАМИЧЕСКИ (из переменной BROWSER)
        String browser = System.getProperty("BROWSER", "chrome");

        // 2. Создаем драйвер через фабрику
        driver = DriverFactory.getDriver(browser);

        // 3. Неявное ожидание
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Инициализируем страницу
        constructorPage = new ConstructorPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("🏁 Браузер закрыт после теста");
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка при закрытии браузера: " + e.getMessage());
            }
        }
    }

    // 4. ОСТАЛСЯ ТОЛЬКО ОДИН ТЕСТ
    @Test
    @DisplayName("TC-003: Вкладка 'Соусы' (кроссбраузерное тестирование)")
    @Description("Проверяет переход в конструктор бургеров и активацию вкладки 'Соусы' в выбранном браузере.")
    public void testClickSauceTab() {
        runFullScenario();
    }

    @Step("Сценарий: Переход в конструктор и клик по вкладке 'Соусы'")
    private void runFullScenario() {
        constructorPage.navigateToConstructor();
        constructorPage.clickSauceTab();
        constructorPage.verifySauceTabIsActive();
    }
}