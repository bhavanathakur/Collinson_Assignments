package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(ExtentReportListener.class)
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
    public void setUp() {
        initialization();
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        testNetworkSpeedScreen = new TestNetworkSpeedScreen();

        homeScreen = new HomeScreen();
        hamburgerMenuScreen = new HamburgerMenuScreen();
        testNetworkSpeedLogs = new LogDescription().new TestNetworkSpeedLogs();

    }

    //    retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC07:-Verify Checkin Activity Test")
    public void verifySendingCollectDiagnosticsTest() throws Exception {


        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);

        homeScreen.clickHamburgerMenu();
        waitFor(5000);
        hamburgerMenuScreen.clickCollectDiagnosticsBtn();
        waitFor(35000);
        System.out.println(testNetworkSpeedScreen.getTestCompletedText());
        assertion(testNetworkSpeedScreen.getTestCompletedText(), "Test Completed!\nReport Generated.", testNetworkSpeedLogs.COLLECT_DIAGNOSTICS_SUCCESS_MESSAGE, testNetworkSpeedLogs.COLLECT_DIAGNOSTICS_FAIL_MESSAGE);
        testNetworkSpeedScreen.clickSendReportBtn();
        waitFor(3000);
//        assertTrue(testNetworkSpeedScreen.checkDiagnosticsZipAttachment(), "Attachments added success", "Attachment not available");
//        waitFor(5000);


    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
