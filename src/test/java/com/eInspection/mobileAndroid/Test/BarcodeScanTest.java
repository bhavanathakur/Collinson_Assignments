package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(ExtentReportListener.class)
public class BarcodeScanTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    ScanBarcodeScreen scanBarcodeScreen;
    SearchResultScreen searchResultScreen;

    LogDescription.LoginTestLogs loginTestLogs;

    LogDescription.CycleCountScreenLogs cycleCountScreenLogs;
    LogDescription.BarcodeScanLogs barcodeScanLogs;

    public BarcodeScanTest() {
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
        scanBarcodeScreen = new ScanBarcodeScreen();
        searchResultScreen = new SearchResultScreen();

        cycleCountScreenLogs = new LogDescription().new CycleCountScreenLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        barcodeScanLogs = new LogDescription().new BarcodeScanLogs();

    }

    //    retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC10:-Verify barcode scan test")
    public void verifyBarcodeScanTest() throws Exception {

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(7000);

        homeScreen.clickBarcodeScan();
        waitFor(4000);
        scanBarcodeScreen.enterBarcodeNumber(customerConfiguration.getBarcodeNumber());
        waitFor(4000);
        scanBarcodeScreen.clickGoBtn();
        waitFor(8000);
        System.out.println(searchResultScreen.getBarcodeNumber(customerConfiguration.getBarcodeNumber()));
        assertion(searchResultScreen.getBarcodeNumber(customerConfiguration.getBarcodeNumber()), " BR001", barcodeScanLogs.BARCODE_SCAN_SUCCESS_MESSAGE, barcodeScanLogs.BARCODE_SCAN_FAIL_MESSAGE);

    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}

