package stellaburger.ua;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver getDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "yandex":
                ChromeOptions yandexOptions = new ChromeOptions();
                // Указываем путь к исполняемому файлу Яндекс Браузера
                yandexOptions.setBinary("C:/Program Files/Yandex/YandexBrowser/Application/browser.exe");
                // КРИТИЧЕСКИ ВАЖНО: скрывает факт автоматизации, иначе сайт закроет окно
                yandexOptions.addArguments("--disable-blink-features=AutomationControlled");
                return new ChromeDriver(yandexOptions);

            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                // Тоже скрываем автоматизацию для Chrome
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                return new ChromeDriver(chromeOptions);

            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }
    }
}