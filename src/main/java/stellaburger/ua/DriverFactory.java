package stellaburger.ua;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver getDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "yandex":
                ChromeOptions yandexOptions = new ChromeOptions();


                String path1 = "C:/Program Files/Yandex/YandexBrowser/Application/browser.exe";

                String path2 = "C:/Program Files (x86)/Yandex/YandexBrowser/Application/browser.exe";

                yandexOptions.setBinary(path1);

                yandexOptions.addArguments("--disable-blink-features=AutomationControlled");
                yandexOptions.addArguments("--no-sandbox");
                yandexOptions.addArguments("--disable-dev-shm-usage");

                return new ChromeDriver(yandexOptions);

            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                return new ChromeDriver(chromeOptions);

            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }
    }
} 