package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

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
    public void setUp() {
        initialization();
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
    @Test(priority = 0, description = "TC:-Verify Barcode from Unit configuration test.")
    public void verifyBarcodeFromUnitConfigTest() throws Exception {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(10000);


            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            scrollToLastElement();
            equipmentDetailScreen.clickBarcodeScanButton();

            scanBarcodeScreen.enterBarcodeScanNumber(customerConfiguration.getEditedBarcode());
            scanBarcodeScreen.clickGoBtnScanBarcode();
            waitFor(2000);
            scanBarcodeScreen.clickConfirmationPopupYesBtn();
            waitFor(5000);
            assertion(equipmentDetailScreen.getBarcodeNumberUpdateMsg(), "The Barcode # " + customerConfiguration.getEditedBarcode() + " of the Unit # " + customerConfiguration.getUnitNumber() + " has been updated successfully.", validateBarcodeFromUnitConfigTest.BARCODE_UPDATE_FAIL_MSG, validateBarcodeFromUnitConfigTest.BARCODE_UPDATE_SUCCESS_MSG);
            equipmentDetailScreen.clickBarcodeUpdatePopupOkButton();
            waitFor(5000);


        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
