package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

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

    LogDescription.LoginTestLogs loginTestLogs;

    LogDescription.CycleCountScreenLogs cycleCountScreenLogs;

    public CycleCountTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization();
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
        loginTestLogs = new LogDescription().new LoginTestLogs();

    }

    //    retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC08:-Verify cycle count single scan test")
    public void verifySingleCycleCount() throws Exception {

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(7000);
        homeScreen.clickHamburgerMenu();
        waitFor(4000);
        hamburgerMenuScreen.clickCycleCountTab();
        waitFor(2000);

        cycleCountScreen.clickSingleScanTab();
        waitFor(2000);
        cycleCountScreen.enterSerialNumber("1234");
        waitFor(2000);
        cycleCountScreen.clickGoBtn();
        waitFor(6000);
        cycleCountDetailsScreen.clickFirstRecord();
        waitFor(1000);
        assertion(cycleCountScreen.getToastSuccessMessage(), "Item counted successfully!", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE);

    }

    @Test(priority = 0, description = "TC09:-Verify cycle count multiple scan test")
    public void verifyMultipleCycleCount() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(7000);
        homeScreen.clickHamburgerMenu();
        waitFor(4000);
        hamburgerMenuScreen.clickCycleCountTab();
        waitFor(2000);
        cycleCountScreen.clickMultipleScanTab();
        waitFor(4000);
        cycleCountScreen.enterSerialNoMultiTextbox("1234");
        waitFor(2000);
        cycleCountScreen.clickGoBtn();
        waitFor(6000);
        cycleCountDetailsScreen.clickFirstRecord();
//        waitFor(2000);
        assertion(cycleCountScreen.getToastSuccessMessage(), "Item counted successfully!", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE);
        waitFor(2000);
        cycleCountScreen.enterSerialNoMultiTextbox("1505");
        waitFor(2000);
        cycleCountScreen.clickGoBtn();
        waitFor(6000);
        cycleCountDetailsScreen.clickFirstRecord();
//        waitFor(1000);
        assertion(cycleCountScreen.getToastSuccessMessage(), "Item counted successfully!", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE);
        waitFor(2000);
        cycleCountScreen.clickFinishScanBtn();
        waitFor(4000);
        scanSummaryScreen.clickSubmitScanBtn();
        waitFor(2000);
        assertion(scanSummaryScreen.getToastSuccessMessage(), "2 Items submitted successfully.", cycleCountScreenLogs.CYCLE_COUNT_SUCCESS_MESSAGE_MULTI, cycleCountScreenLogs.CYCLE_COUNT_FAIL_MESSAGE_MULTI);
        waitFor(5000);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}

