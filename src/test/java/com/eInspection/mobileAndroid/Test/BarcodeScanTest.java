package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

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
    public void setUp(Method method)
    {
        initialization(method);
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
    @Test(priority = 0, description = "TC06:-Verify barcode scan test")
    public void verifyBarcodeScanTest() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        homeScreen.clickBarcodeScan();
        scanBarcodeScreen.enterBarcodeNumber(customerConfiguration.getBarcodeNumber());
        scanBarcodeScreen.clickGoBtn();
        waitFor(1000);
//        assertion(searchResultScreen.getBarcodeNumber(customerConfiguration.getBarcodeNumber()), customerConfiguration.getBarcodeNumber(), barcodeScanLogs.BARCODE_SCAN_SUCCESS_MESSAGE, barcodeScanLogs.BARCODE_SCAN_FAIL_MESSAGE);
        Assert.assertEquals(searchResultScreen.getBarcodeNumber(customerConfiguration.getBarcodeNumber()), customerConfiguration.getBarcodeNumber());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        appiumService.stop();
    }
}

