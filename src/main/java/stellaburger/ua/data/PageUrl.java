package stellaburger.ua.data;

import org.openqa.selenium.WebDriver;

public class PageUrl {
    public static final String HOME_PAGE = "https://qa-stellarburgers.education-services.ru/"; // URL главной страница
        public static final String LOGIN_PAGE = "https://qa-stellarburgers.education-services.ru/login";//URL страницы авторзиции
    public static final String REGISTRATION_PAGE = "https://qa-stellarburgers.education-services.ru/register";//URL страницы регистрации
    public static final String FORGOT_PASSWORD_PAGE = "https://qa-stellarburgers.education-services.ru/forgot-password";//URL восстановления пароля
    public static final String PAGE_PROFILE_PAGE = "https://qa-stellarburgers.education-services.ru/";
    public static void navigateTo(WebDriver driver, String pageUrl) {
        driver.get(pageUrl);
    }
}
