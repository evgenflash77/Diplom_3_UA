package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver getDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "yandex":
                String yandexDriverPath = "C:/Users/Flash/Desktop/TESTIROVCHIK/Java/Diplom_UA/drivers/yandexdriver.exe";
                System.setProperty("webdriver.chrome.driver", yandexDriverPath);

                ChromeOptions yandexOptions = new ChromeOptions();
                yandexOptions.setBinary("C:/Program Files/Yandex/YandexBrowser/Application/browser.exe");
                return new ChromeDriver(yandexOptions);

            case "chrome":
                String chromeDriverPath = "C:/Users/Flash/Desktop/TESTIROVCHIK/Java/Diplom_UA/drivers/chromedriver.exe";
                System.setProperty("webdriver.chrome.driver", chromeDriverPath);
                return new ChromeDriver();

            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }
    }
}
