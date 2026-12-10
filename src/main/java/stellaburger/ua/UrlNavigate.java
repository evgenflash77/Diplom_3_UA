package stellaburger.ua;

import org.openqa.selenium.WebDriver;
import stellaburger.ua.pages.HomePage;

public class UrlNavigate {
    private WebDriver driver;

    public UrlNavigate(WebDriver driver) {
        this.driver = driver;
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
        HomePage homePage = new HomePage(driver);
        homePage.clickLoginLink(); // Теперь метод существует!
    }

    /**
     * Сценарий: с главной страницы → в личный кабинет (через кнопку «Личный кабинет»)
     */
    public void fromHomeToLoginViaPersonalAccount() {
        toHomePage();
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();
    }

    /**
     * Сценарий: с главной страницы → в конструктор (через кнопку «Конструктор»)
     */
    public void fromHomeToConstructor() {
        toHomePage();
        HomePage homePage = new HomePage(driver);
        homePage.clickConstructorLink();
    }
} 