package com.qentelli.mavenDemo.base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qentelli.mavenDemo.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadConfig();

        String browser =
                ConfigReader.getProperty(
                        "browser");

        String url =
                ConfigReader.getProperty(
                        "url");

        int implicitWait =
                Integer.parseInt(
                        ConfigReader.getProperty(
                                "implicitwait"));

        if (browser.equalsIgnoreCase(
                "chrome")) {

            WebDriverManager
                    .chromedriver()
                    .setup();

            ChromeOptions options =
                    new ChromeOptions();

            // Disable browser notifications
            options.addArguments("--disable-notifications");

            // Disable popup blocking
            options.addArguments("--disable-popup-blocking");

            // Disable password save pop up
            Map<String, Object> prefs =
                    new HashMap<>();

            prefs.put(
                    "credentials_enable_service",
                    false);

            prefs.put(
                    "profile.password_manager_enabled",
                    false);

            // Disable notification popup
            prefs.put(
                    "profile.default_content_setting_values.notifications",
                    2);

            options.setExperimentalOption(
                    "prefs",
                    prefs);

            driver =
                    new ChromeDriver(options);
        }

        driver.manage()
              .window()
              .maximize();

        driver.manage()
              .timeouts()
              .implicitlyWait(
                      Duration.ofSeconds(
                              implicitWait));

        driver.get(url);

        System.out.println(
                "Browser launched successfully");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println(
                    "Browser closed");
        }
    }
}