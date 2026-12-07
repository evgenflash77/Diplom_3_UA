package page_objects.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import page_objects.data.PageLocators;

public class PageProfile {
    private WebDriver driver;

    @FindBy(xpath = PageLocators.PROFILE_PAGE_ORDER_BUTTON)
    private WebElement orderButton;

    public PageProfile(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public WebElement getOrderButton() {
        return orderButton;
    }


    public boolean isOrderButtonVisible() {
        try {
            return orderButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}