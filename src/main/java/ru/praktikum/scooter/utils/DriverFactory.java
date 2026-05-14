package ru.praktikum.scooter.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver(String browser) {
        if ("firefox".equalsIgnoreCase(browser)) {
            return new FirefoxDriver(new FirefoxOptions());
        }

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");

        if ("yandex".equalsIgnoreCase(browser)) {
            chromeOptions.setBinary(resolveYandexBrowserBinary());
        }

        return new ChromeDriver(chromeOptions);
    }

    private static String resolveYandexBrowserBinary() {
        String configuredPath = System.getProperty("yandex.browser.path");
        if (configuredPath != null && !configuredPath.isBlank()) {
            return configuredPath;
        }

        String userHome = System.getProperty("user.home");
        List<Path> candidatePaths = List.of(
                Path.of(userHome, "AppData", "Local", "Yandex", "YandexBrowser", "Application", "browser.exe"),
                Path.of("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe"),
                Path.of("C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe")
        );

        return candidatePaths.stream()
                .filter(Files::exists)
                .findFirst()
                .map(Path::toString)
                .orElseThrow(() -> new IllegalStateException(
                        "Yandex Browser was not found. Use -Dyandex.browser.path=<path-to-browser.exe>."
                ));
    }
}
