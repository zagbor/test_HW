package ru.zagbor.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import java.time.Duration;

/**
 * Фабрика для создания драйверов веб и мобильных тестов
 */
public class WebDriverFactory {

    // Константы для настройки
    private static final int DEFAULT_TIMEOUT_SECONDS = 5;
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    /**
     * Создает и настраивает Chrome WebDriver для веб-тестов
     */
    public static WebDriver createDriver() {
        ChromeOptions chromeOptions = configureChromeOptions();
        WebDriver webDriver = new ChromeDriver(chromeOptions);

        // Настройка таймаутов
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));

        return webDriver;
    }

    /**
     * Настройка опций Chrome браузера
     */
    private static ChromeOptions configureChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        // Максимизация окна при запуске
        options.addArguments("--start-maximized");

        // Отключение уведомлений браузера
        options.addArguments("--disable-notifications");

        // Разрешение удаленных подключений
        options.addArguments("--remote-allow-origins=*");

        return options;
    }

    /**
     * Создает AndroidDriver для мобильных тестов Wikipedia
     */
    public static AndroidDriver createAndroidDriver() throws Exception {
        DesiredCapabilities capabilities = configureAndroidCapabilities();
        return new AndroidDriver(new URL(APPIUM_SERVER_URL), capabilities);
    }

    /**
     * Настройка capabilities для Android тестирования
     */
    private static DesiredCapabilities configureAndroidCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();

        // Основные настройки платформы
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "Android Emulator");
        caps.setCapability("automationName", "UiAutomator2");

        // Настройки приложения Wikipedia
        caps.setCapability("appPackage", "org.wikipedia.alpha");
        caps.setCapability("appActivity", "org.wikipedia.main.MainActivity");

        // Путь к APK файлу в корне проекта
        String apkPath = System.getProperty("user.dir") + "\\app-alpha-universal-release.apk";
        caps.setCapability("app", apkPath);

        // Сброс состояния приложения перед каждым тестом
        caps.setCapability("noReset", false);

        return caps;
    }
}