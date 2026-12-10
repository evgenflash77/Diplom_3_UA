package stellaburger.ua.data;

import org.openqa.selenium.By;

public class PageLocators {
    public static final String MAIN_PAGE_LOGIN_ACCOUNT_BUTTON = "//button[contains(normalize-space(), 'Войти в аккаунт')]"; ; // локатор кнопки "Войти в аккаунт"
    public static final String LOGIN_PAGE_EMAIL_FIELD = "//label[contains(text(), 'Email')]/following-sibling::input[1]";; //локатор поля Email на странице авторизации
    public static final String LOGIN_PAGE_PASSWORD_FIELD = "//label[contains(text(), 'Пароль')]/following-sibling::input[1]"; // локатор поля Password на странице авторизации
    public static final String LOGIN_PAGE_SUBMIT_BUTTON = "//button[contains(normalize-space(), 'Войти')]"; // локатор кнопки "Войти" локатор кнопки на странице авторизации
    public static final String PERSONAL_ACCOUNT_BUTTON = "//a[@href='/account' and contains(@class, 'AppHeader_header__link__3D_hX')]";//локатор кнопки "Личный кабинет"
    public static final String REGISTRATION_ERROR_MESSAGE = "//p[contains(@class, 'input__error') and contains(@class, 'text_type_main-default')]";
    public static final String REGISTRATION_BUTTON = "//a[@href='/register']"; //локатор кнопки "Зарегистрироваться"
    public static final String REGISTRATION_LOGIN_BUTTON = "//a[@class='Auth_link__1fOlj' and text()='Войти']";// локатор кнопки "Войти" на странице регистрации
    public static final String REGISTRATION_NAME_FIELD = "//label[contains(text(), 'Имя')]/following-sibling::input[1]";//локатор поля Имя страницы регистрации
    public static final String REGISTRATION_EMAIL_FIELD = "//label[contains(text(), 'Email')]/following-sibling::input[1]";//локатор поля Email на странице регистрации
    public static final String REGISTRATION_PASSWORD_FIELD = "//label[contains(text(), 'Пароль')]/following-sibling::input[1]";//локатор поля пароль страницы регистрации
    public static final String REGISTRATION_LINK = "//a[@href='/register']";
    public static final String REGISTRATION_FORM_SUBMIT_BUTTON = "//button[contains(@class, 'button_button__33qZ0') and contains(@class, 'button_button_type_primary__1O7Bx')]";
    public static final String PROFILE_ORDER_BUTTON = "//button[contains(@class, 'button_button__33qZ0') and contains(@class, 'button_button_type_primary__1O7Bx') and contains(@class, 'button_button_size_large__G21Vg')]";
    public static final String FORGET_PASSWORD_BUTTON = "a[class='Auth_link__1fOlj'][href='/forgot-password']";// локатор кнопки "Восстановить пароль"
    public static final String FORGET_PASSWORD_EMAIL_FIELD = "input[name='email']";
    public static final String FORGET_PASSWORD_LOGIN_BUTTON = "//a[contains(@class, 'Auth_link__1fOlj') and @href='/login']";// локатор кнопки "Войти" страницы восстановления пароля
    public static final String PROFILE_PAGE_ORDER_BUTTON = "//button[contains(@class, 'button_button__33qZ0') and contains(@class, 'button_button_type_primary__1O7Bx')]"; ;// локатор кнопки "Оформить заказ" на странице зарегистрированного/авторизованного пользователя
    public static final String LOGIN_PAGE_EMAIL_LABEL = "//label[contains(text(), 'Email') and contains(@class, 'input__placeholder')]";//локаторы поля почты страницы авторизации для проверки
    public static final String LOGIN_PAGE_PASSWORD_LABEL = "//label[contains(text(), 'Пароль') and contains(@class, 'input__placeholder')]";//локатор поля пароль авторизации для проверки
                                                   /// ////ЛОКАТОРЫ КОНСТРУТОРА//////
    public static final By HEADER_CONSTRUCTOR_LINK = By.cssSelector("a[aria-current='page']");


    public static final By ACTIVE_SAUCES_TAB = By.xpath(
            "//div[contains(@class, 'tab_tab_type_current__') and .//span[text()='Соусы']]"
    );
    public static final By ACTIVE_BUNS_TAB = By.xpath(
            "//div[contains(@class, 'tab_tab_type_current__') and .//span[text()='Булки']]"
    );
    public static final By ACTIVE_INGREDIENTS_TAB = By.xpath(
            "//div[contains(@class, 'tab_tab_type_current__') and .//span[text()='Начинки']]"
    );

    // --- НЕАКТИВНЫЕ ВКЛАДКИ ---
    // Ищем div БЕЗ класса tab_tab_type_current__ и с нужным текстом
    public static final By INACTIVE_SAUCES_TAB = By.xpath(
            "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Соусы']]"
    );
    public static final By INACTIVE_BUNS_TAB = By.xpath(
            "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Булки']]"
    );
    public static final By INACTIVE_INGREDIENTS_TAB = By.xpath(
            "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Начинки']]"
    );
}




