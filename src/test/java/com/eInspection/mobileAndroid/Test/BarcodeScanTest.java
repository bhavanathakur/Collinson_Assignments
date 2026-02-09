package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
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
    EquipmentDetailScreen equipmentDetailScreen;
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
        equipmentDetailScreen=new EquipmentDetailScreen();
    }

    //    retryAnalyzer = RetryAnalyzer.class,
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC06:-Verify barcode scan test")
    public void verifyBarcodeScanTest() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickBarcodeScan();
        scanBarcodeScreen.enterBarcodeNumber(customerConfiguration.getBarcodeNumber());
        getDriver().hideKeyboard();
        scanBarcodeScreen.clickGoBtn();
        waitFor(1000);
//        assertion(searchResultScreen.getBarcodeNumber(customerConfiguration.getBarcodeNumber()), customerConfiguration.getBarcodeNumber(), barcodeScanLogs.BARCODE_SCAN_SUCCESS_MESSAGE, barcodeScanLogs.BARCODE_SCAN_FAIL_MESSAGE);
        Assert.assertEquals(searchResultScreen.getBarcodeNumber(customerConfiguration.getBarcodeNumber()), customerConfiguration.getBarcodeNumber());
    }


    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 1, description = "Validate the Barcode update for Equipment",enabled = false)

    public void verifyBarcodeUpdateForEquipment() throws Exception
    {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000065");
        searchResultScreen.clickSearchedUnitNumber("EQ0000065");
        waitFor(8000);
        String barcodeValue=equipmentDetailScreen.getBarcodeValue();
        System.out.println("barcode: "+ barcodeValue);
        equipmentDetailScreen.clickBarcodeScanButton();
//        commonElements.clickBluetoothAllowBtn();
//        commonElements.clickCameraAccessAllowBtn();
        // scanBarcodeScreen.clickCloseBtn();
        String updatedBarcodeValue= scanBarcodeScreen.getNextBarcode(barcodeValue);
        System.out.println(updatedBarcodeValue);
        scanBarcodeScreen.enterBarcodeNumber(updatedBarcodeValue);
        scanBarcodeScreen.clickGoBtn();
        scanBarcodeScreen.clickConfirmationPopupYesBtn();
        System.out.println("updatedBarcodeValue");
        String expectedMessage= "The Barcode # " + updatedBarcodeValue + " of the Unit # " + customerConfiguration.getUnitNumber() + " has been updated successfully.";
        System.out.println(expectedMessage);
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();

    }
}

