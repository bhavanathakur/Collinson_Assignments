package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

@Listeners(ExtentReportListener.class)
public class GeneralSettingsTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    HomeScreenSettings homeScreenSettings;

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
       // setupCredentials();
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        softAssert = new SoftAssert();
        homeScreen = new HomeScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        homeScreenSettings = new HomeScreenSettings();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "Validate the General settings")
    public void verifyGeneralSettingsTest() throws Exception {
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate the General settings");

        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickHamburgerMenu();
        settingsStartScreen.clickOnSettingsIcon();
        homeScreenSettings.clickGeneralSettingsTab();
        waitFor(3000);
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(homeScreenSettings.isSyncLanguageButtonPresent(),
                "Sync Language button should be displayed");
        softAssert.assertTrue(homeScreenSettings.isNotificationsButtonPresent(),
                "Notifications button should be displayed");
        softAssert.assertTrue(homeScreenSettings.isLocationButtonPresent(),
                "Location button should be displayed");
        softAssert.assertTrue(homeScreenSettings.isOfflineModeButtonPresent(),
                "Offline Mode button should be displayed");
        softAssert.assertTrue(homeScreenSettings.isDarkModeButtonPresent(),
                "Dark Mode button should be displayed");
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");
    }
}