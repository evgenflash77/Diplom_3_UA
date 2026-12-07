package tesr_registration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import page_objects.DriverFactory;
import page_objects.UrlNavigate;
import page_objects.pages.RegisterPage;
import static org.junit.Assert.assertTrue;

public class RegisterUserWrongPasswordTest {

    private WebDriver driver;
    private String browserName;

    @Before
    public void setUp() {
        browserName = "chrome"; // задаём значение ПЕРЕД созданием драйвера
        driver = DriverFactory.getDriver(browserName);
    }

    @Test
    public void testRegistrationWithShortPasswordInChrome() {
        runWrongPasswordTest();
    }

    @Test
    public void testRegistrationWithShortPasswordInYandex() {
        browserName = "yandex"; // переопределяем для второго теста
        runWrongPasswordTest();
    }

    private void runWrongPasswordTest() {
        UrlNavigate navigator = new UrlNavigate(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        navigator.toRegistrationPage();
        registerPage.enterName("MaksiTestUser");
        registerPage.enterEmail("maksi_test@example.com");
        registerPage.enterPassword("123");
        registerPage.clickRegister();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMessage = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("p.input__error.text_type_main-default")
        ));

        String text = errorMessage.getText();
        assertTrue(!text.isEmpty());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}