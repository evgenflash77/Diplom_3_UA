package stellaburger.ua;

import org.openqa.selenium.WebDriver;

public class UrlNavigate {
    private final WebDriver driver;

    public UrlNavigate(WebDriver driver) {
        this.driver = driver;
    }

    // Метод для передачи драйвера в страницы (Page Objects)
    public WebDriver getDriver() {
        return driver;
    }

    // Метод для корректного закрытия браузера из теста
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void toHomePage() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
    }

    public void toLoginPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/login");
    }

    public void toRegistrationPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/register");
    }

    /**
     * Сценарий: с главной страницы → на страницу логина (через ссылку «Войти в аккаунт»)
     */
    public void fromHomeToLogin() {
        toHomePage();
        stellaburger.ua.pages.HomePage homePage = new stellaburger.ua.pages.HomePage(driver);
        homePage.clickLoginLink();
    }

    /**
     * Сценарий: с главной страницы → в личный кабинет (через кнопку «Личный кабинет»)
     */
    public void fromHomeToLoginViaPersonalAccount() {
        toHomePage();
        stellaburger.ua.pages.HomePage homePage = new stellaburger.ua.pages.HomePage(driver);
        homePage.clickPersonalAccountButton();
    }

    /**
     * Сценарий: с главной страницы → в конструктор (через кнопку «Конструктор»)
     */
    public void fromHomeToConstructor() {
        toHomePage();
        stellaburger.ua.pages.HomePage homePage = new stellaburger.ua.pages.HomePage(driver);
        homePage.clickConstructorLink();
    }
} 