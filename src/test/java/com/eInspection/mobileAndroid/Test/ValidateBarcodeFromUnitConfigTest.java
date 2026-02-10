package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class ValidateBarcodeFromUnitConfigTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    DefaultFormScreen defaultFormScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.ValidateBarcodeFromUnitConfigTest validateBarcodeFromUnitConfigTest;
    SearchResultScreen searchResultScreen;
    ScanBarcodeScreen scanBarcodeScreen;

    public ValidateBarcodeFromUnitConfigTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method)
    {
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        homeScreen = new HomeScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        validateBarcodeFromUnitConfigTest = new LogDescription().new ValidateBarcodeFromUnitConfigTest();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        searchResultScreen = new SearchResultScreen();
        scanBarcodeScreen = new ScanBarcodeScreen();
    }

    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Verify Barcode from Unit configuration test.")
    public void verifyBarcodeFromUnitConfigTest() throws Exception {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            //Login
            settingsStartScreen.appSetting();
            System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText("EQ0000065");
            searchResultScreen.clickSearchedUnitNumber("EQ0000065");
            scrollToLastElement();
            equipmentDetailScreen.clickBarcodeScanButton();
            String barcodeValue=equipmentDetailScreen.getBarcodeValue();
            System.out.println("barcode: "+ barcodeValue);
            // scanBarcodeScreen.clickCloseBtn();
            String updatedBarcodeValue= scanBarcodeScreen.getNextBarcode(barcodeValue);
            System.out.println(updatedBarcodeValue);
            scanBarcodeScreen.enterUpdatedBarcodeNumber(updatedBarcodeValue);
            getDriver().hideKeyboard();
            scanBarcodeScreen.clickGoButton();
            scanBarcodeScreen.clickConfirmationPopupYesBtn();
            System.out.println("updatedBarcodeValue");
            String expectedMessage= "The Barcode # " + updatedBarcodeValue + " of the Unit # " + customerConfiguration.getUnitNumber() + " has been updated successfully.";
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();

    }
}
