package stellaburger.ua.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ConstructorPage {
    private final WebDriver driver;

    // Локаторы неактивных вкладок
    @FindBy(xpath = "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Соусы']]")
    private WebElement inactiveSauceTab;

    @FindBy(xpath = "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Булки']]")
    private WebElement inactiveBunTab;

    @FindBy(xpath = "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Начинки']]")
    private WebElement inactiveIngredientsTab;

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Кликает по вкладке «Соусы»
     */
    public void clickSauceTab() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(inactiveSauceTab));
        inactiveSauceTab.click();
    }

    /**
     * Кликает по вкладке «Булки»
     */
    public void clickBunTab() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(inactiveBunTab));
        inactiveBunTab.click();
    }

    /**
     * Кликает по вкладке «Начинки»
     */
    public void clickIngredientsTab() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(inactiveIngredientsTab));
        inactiveIngredientsTab.click();
    }

    // Геттеры для использования в тестах
    public WebElement getInactiveSauceTab() {
        return inactiveSauceTab;
    }

    public WebElement getInactiveBunTab() {
        return inactiveBunTab;
    }

    public WebElement getInactiveIngredientsTab() {
        return inactiveIngredientsTab;
    }
}