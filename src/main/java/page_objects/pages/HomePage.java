package page_objects.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import page_objects.data.PageLocators;

public class HomePage {
    private WebDriver driver;


    @FindBy(xpath = PageLocators.MAIN_PAGE_LOGIN_ACCOUNT_BUTTON)
    private WebElement loginLink;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickLoginLink() {
        loginLink.click();
    }
}