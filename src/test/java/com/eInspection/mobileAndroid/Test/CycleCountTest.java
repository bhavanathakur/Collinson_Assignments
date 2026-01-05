package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class CycleCountTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    CycleCountScreen cycleCountScreen;
    CycleCountDetailsScreen cycleCountDetailsScreen;
    ScanSummaryScreen scanSummaryScreen;
    LogDescription.CycleCountScreenLogs cycleCountScreenLogs;

    public CycleCountTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method)
    {
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        softAssert = new SoftAssert();
        homeScreen = new HomeScreen();
        hamburgerMenuScreen = new HamburgerMenuScreen();
        cycleCountScreen = new CycleCountScreen();
        cycleCountDetailsScreen = new CycleCountDetailsScreen();
        scanSummaryScreen = new ScanSummaryScreen();
        cycleCountScreenLogs = new LogDescription().new CycleCountScreenLogs();
    }

    //    retryAnalyzer = RetryAnalyzer.class,
    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC03:-Verify cycle count single scan test")
    public void verifySingleCycleCount() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        homeScreen.clickHamburgerMenu();
        hamburgerMenuScreen.clickCycleCountTab();
        cycleCountScreen.clickSingleScanTab();
        cycleCountScreen.enterSerialNumber(customerConfiguration.getSerialNumber());
        cycleCountScreen.clickGoBtn();
        waitFor(7000);
        scanSummaryScreen.clickSubmitScanBtn();
        waitFor(1000);
        assertion(cycleCountScreen.getToastSuccessMessage(), "Item counted successfully!", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE);
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC04:-Verify cycle count multiple scan test")
    public void verifyMultipleCycleCount() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        homeScreen.clickHamburgerMenu();
        hamburgerMenuScreen.clickCycleCountTab();
        cycleCountScreen.clickMultipleScanTab();
        cycleCountScreen.enterSerialNoMultiTextbox(customerConfiguration.getRandomSerialNumber());
//        cycleCountScreen.enterSerialNoMultiTextbox("1234");
        cycleCountScreen.clickGoBtn();
        waitFor(2000);
        cycleCountDetailsScreen.clickFirstRecord();
        softAssertion(cycleCountScreen.getToastSuccessMessage(), "Items counted successfully!", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE, softAssert);
        cycleCountScreen.enterSerialNoMultiTextbox(customerConfiguration.getSerialNumber());
//        cycleCountScreen.enterSerialNoMultiTextbox("1505");
        waitFor(2000);
        cycleCountScreen.clickGoBtn();
        waitFor(1000);
        cycleCountDetailsScreen.clickFirstRecord();
        softAssertion(cycleCountScreen.getToastSuccessMessage(), "Items counted successfully!", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE, softAssert);
        cycleCountScreen.clickFinishScanBtn();
        waitFor(7000);
        scanSummaryScreen.clickSubmitScanBtn();
        waitFor(1000);
//        Assert.assertEquals(cycleCountScreen.getToastSuccessMessage(), "2 Items submitted successfully.");
        assertion(cycleCountScreen.getToastSuccessMessage(), "2 Items submitted successfully.", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE_MULTI, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE_MULTI);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        appiumService.stop();
    }
}

