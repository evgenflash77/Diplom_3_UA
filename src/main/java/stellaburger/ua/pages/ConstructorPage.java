package stellaburger.ua.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConstructorPage {
    private final WebDriver driver;

    // Все локаторы только через @FindBy
    @FindBy(css = "a[aria-current='page']")
    private WebElement constructorLink;

    @FindBy(xpath = "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Соусы']]")
    private WebElement inactiveSauceTab;

    @FindBy(xpath = "//div[contains(@class, 'tab_tab_type_current__') and .//span[text()='Соусы']]")
    private WebElement activeSauceTab;

    @FindBy(xpath = "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Булки']]")
    private WebElement inactiveBunTab;

    @FindBy(xpath = "//div[not(contains(@class, 'tab_tab_type_current__')) and .//span[text()='Начинки']]")
    private WebElement inactiveIngredientsTab;

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Переход в раздел Конструктор")
    public void navigateToConstructor() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();

        // Ждём, пока отрисуются вкладки конструктора
        wait.until(ExpectedConditions.visibilityOf(inactiveSauceTab));
    }

    @Step("Клик по вкладке «Соусы»")
    public void clickSauceTab() {
        clickTab(inactiveSauceTab, "Соусы");
    }

    @Step("Клик по вкладке «Булки»")
    public void clickBunTab() {
        clickTab(inactiveBunTab, "Булки");
    }

    @Step("Клик по вкладке «Начинки»")
    public void clickIngredientsTab() {
        clickTab(inactiveIngredientsTab, "Начинки");
    }

    @Step("Проверка активности вкладки «Соусы»")
    public void verifySauceTabIsActive() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(activeSauceTab));
        System.out.println("✅ Вкладка 'Соусы' успешно активирована.");
    }

    // Геттеры для доступа к элементам вкладок
    public WebElement getInactiveSauceTab() {
        return inactiveSauceTab;
    }

    public WebElement getInactiveBunTab() {
        return inactiveBunTab;
    }

    public WebElement getInactiveIngredientsTab() {
        return inactiveIngredientsTab;
    }

    private void clickTab(WebElement tabElement, String tabName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(tabElement));
        tabElement.click();
        System.out.println("Клик по вкладке: " + tabName);
    }
}