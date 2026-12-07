package page_objects;

import org.openqa.selenium.WebDriver;
import page_objects.data.Page_Url;
import page_objects.pages.HomePage;
import page_objects.pages.LoginPage;
import page_objects.pages.RegisterPage;

public class UrlNavigate {
    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    public UrlNavigate(WebDriver driver) {
        this.driver = driver;
        this.homePage = new HomePage(driver);
        this.loginPage = new LoginPage(driver);
        this.registerPage = new RegisterPage(driver);
    }

    public void toHomePage() {
        Page_Url.navigateTo(driver, Page_Url.HOME_PAGE);
    }

    public void toLoginPage() {
        Page_Url.navigateTo(driver, Page_Url.LOGIN_PAGE);
    }

    public void toRegistrationPage() {
        Page_Url.navigateTo(driver, Page_Url.REGISTRATION_PAGE);
    }

    public void fromHomeToLogin() {
        toHomePage();
        homePage.clickLoginLink();
    }

    public HomePage getHomePage() {
        return homePage;
    }

    public void fromHomeToLoginViaPersonalAccount() {
        toHomePage();
        loginPage.clickPersonalAccountButton();
    }
} 