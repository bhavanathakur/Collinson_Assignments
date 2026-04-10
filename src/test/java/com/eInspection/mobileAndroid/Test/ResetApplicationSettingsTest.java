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
public class ResetApplicationSettingsTest extends BaseScreen {


    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    HomeScreenSettings homeScreenSettings;

    public ResetApplicationSettingsTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
   //     setupCredentials();
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        softAssert = new SoftAssert();
        homeScreen = new HomeScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        homeScreenSettings = new HomeScreenSettings();
    }


    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "Validate the Reset Application settings")
    public void verifyResetApplicationSettingsTest() throws Exception {
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate the Reset Application settings");

        settingsStartScreen.appSetting();
//        loginScreen.performLogin(CredentialManager.USERNAME,CredentialManager.PASSWORD);
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());

        homeScreen.clickHamburgerMenu();
        settingsStartScreen.clickOnSettingsIcon();
        homeScreenSettings.clickResetApplicationSettingsBtn();
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(
                homeScreenSettings.isResetApplicationMessagePresent(),
                "Reset Application Message is not shown"
        );

        softAssert.assertTrue(
                homeScreenSettings.isResetButtonPresent(),
                "Reset Button is not shown"
        );

        softAssert.assertAll();

    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }



    }