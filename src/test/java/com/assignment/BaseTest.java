package com.assignment;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    public static AppiumDriver driver;
    private static final String APPIUM_SERVER = "http://localhost:4723";

    public static void initDriver() throws MalformedURLException {
        String platform = System.getProperty("platform", "ios").toLowerCase();
        DesiredCapabilities caps = new DesiredCapabilities();

        if (platform.equals("ios")) {
            // XCUITest automation for real iOS device or simulator
            caps.setCapability("platformName", "iOS");
            caps.setCapability("appium:automationName", "XCUITest");
            caps.setCapability("appium:deviceName", "iPhone 14");
            caps.setCapability("appium:platformVersion", "16.4");
            caps.setCapability("appium:bundleId", "com.example.activityapp");
            caps.setCapability("appium:noReset", false);
            // Auto-dismiss permission popups (location, notifications)
            caps.setCapability("appium:autoAcceptAlerts", true);
            driver = new IOSDriver(new URL(APPIUM_SERVER), caps);
        } else {
            // UIAutomator2 for Android
            caps.setCapability("platformName", "Android");
            caps.setCapability("appium:automationName", "UIAutomator2");
            caps.setCapability("appium:deviceName", "Pixel_6_API_33");
            caps.setCapability("appium:platformVersion", "13");
            caps.setCapability("appium:appPackage", "com.example.activityapp");
            caps.setCapability("appium:appActivity", ".MainActivity");
            caps.setCapability("appium:noReset", false);
            // Ensures we get fresh app state for each test
            caps.setCapability("appium:fullReset", false);
            driver = new AndroidDriver(new URL(APPIUM_SERVER), caps);
        }

        // Give the app enough time to launch before the first interaction
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
