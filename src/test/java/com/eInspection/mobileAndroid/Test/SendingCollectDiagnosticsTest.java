package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class SendingCollectDiagnosticsTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    TestNetworkSpeedScreen testNetworkSpeedScreen;
    LogDescription.TestNetworkSpeedLogs testNetworkSpeedLogs;

    public SendingCollectDiagnosticsTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method)
    {
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        testNetworkSpeedScreen = new TestNetworkSpeedScreen();
        homeScreen = new HomeScreen();
        hamburgerMenuScreen = new HamburgerMenuScreen();
        testNetworkSpeedLogs = new LogDescription().new TestNetworkSpeedLogs();
    }

    //    retryAnalyzer = RetryAnalyzer.class,
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC32:-Verify Sending Collect Diagnostics Test")
    public void verifySendingCollectDiagnosticsTest() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickHamburgerMenu();
        hamburgerMenuScreen.clickCollectDiagnosticsBtn();
        System.out.println(testNetworkSpeedScreen.getTestCompletedText());
        assertion(testNetworkSpeedScreen.getTestCompletedText(), "Test Completed!\nReport Generated.", testNetworkSpeedLogs.COLLECT_DIAGNOSTICS_SUCCESS_MESSAGE, testNetworkSpeedLogs.COLLECT_DIAGNOSTICS_FAIL_MESSAGE);
        testNetworkSpeedScreen.clickSendReportBtn();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();

    }
}
