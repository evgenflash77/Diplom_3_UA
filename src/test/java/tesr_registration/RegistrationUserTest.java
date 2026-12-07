package tesr_registration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import page_objects.DriverFactory;
import page_objects.UrlNavigate;
import page_objects.pages.RegisterPage;
import page_objects.pages.LoginPage;
import static org.junit.Assert.assertTrue;

public class RegistrationUserTest {

    private WebDriver driver;
    private UrlNavigate navigator;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver("chrome"); // Можно менять на "yandex"
        navigator = new UrlNavigate(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);

    }

    @Test
    public void testSuccessfulRegistrationInChrome() {
        runSuccessfulRegistrationTest();
    }

    @Test
    public void testSuccessfulRegistrationInYandex() {
        driver = DriverFactory.getDriver("yandex");
        navigator = new UrlNavigate(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        runSuccessfulRegistrationTest();
    }

    private void runSuccessfulRegistrationTest() {
        long timestamp = System.currentTimeMillis();
        String testEmail = "maksi_test_" + timestamp + "@example.com";
        String testPassword = "SecurePass123";

        navigator.toRegistrationPage();
        registerPage.enterName("MaksiTestUser");
        registerPage.enterEmail(testEmail);
        registerPage.enterPassword(testPassword);
        registerPage.clickRegister();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(webDriver -> webDriver.getCurrentUrl().contains("/login"));

        assertTrue("Форма входа не отображается после регистрации", loginPage.isLoginFormDisplayed());
        System.out.println("✅ Успешная регистрация пройдена в текущем браузере");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Браузер закрыт после теста");
        }
    }
} 