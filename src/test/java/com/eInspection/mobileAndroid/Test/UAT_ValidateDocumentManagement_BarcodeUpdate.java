package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class UAT_ValidateDocumentManagement_BarcodeUpdate extends BaseScreen {


    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    DefaultFormScreen defaultFormScreen;
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.CheckOutActivityTestLogs checkOutActivityTestLogs;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    RentalActivityMethods rentalActivityMethods;
    SoftAssert softAssert;
        DocumentManagementScreen documentManagementScreen;
        ScanBarcodeScreen scanBarcodeScreen;


    public UAT_ValidateDocumentManagement_BarcodeUpdate() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) {
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        homeScreen = new HomeScreen();
        hamburgerMenuScreen = new HamburgerMenuScreen();
        addEquipmentScreen = new AddEquipmentScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        checkOutActivityTestLogs = new LogDescription().new CheckOutActivityTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        rentalActivityMethods = new RentalActivityMethods();
        softAssert = new SoftAssert();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        documentManagementScreen=new DocumentManagementScreen();
        scanBarcodeScreen = new ScanBarcodeScreen();
    }

    //    retryAnalyzer = RetryAnalyzer.class
    @Test(priority = 0, description = "TC26:-Verify Document Management-Barcode Update Test")
    public void verifyDocumentManagement_BarcodeUpdate() throws Exception {
      //  settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        // homeScreen.clickHamburgerMenu();
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickDocumentManagement();
        waitFor(6000);
        //   documentManagementScreen.clickIDMFilter();
        documentManagementScreen.selectFilter();
        //  documentManagementScreen.enterDocumentType("Sand Hills");
        waitFor(6000);
        documentManagementScreen.selectAll();
        //  documentManagementScreen.selectAll();
        documentManagementScreen.selectSales();
        documentManagementScreen.clickApplyButton();
        waitFor(6000);
        attachMediaScreen.clickGalleryIcon();
        waitFor(6000);
        attachMediaScreen.verifyDismissButton();
        waitFor(2000);
        attachMediaScreen.selectFile();
        attachMediaScreen.clickAddButton();
        waitFor(2000);
        attachMediaScreen.longPressSelectedFile();
        attachMediaScreen.syncButton();
        waitFor(6000);
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(attachMediaScreen.verifySyncedIcon());
        waitFor(8000);

        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));

        String barcodeValue=equipmentDetailScreen.getBarcodeValue();
        System.out.println("barcode: "+ barcodeValue);
        equipmentDetailScreen.clickBarcodeScanButton();
//        commonElements.clickBluetoothAllowBtn();
//        commonElements.clickCameraAccessAllowBtn();
        // scanBarcodeScreen.clickCloseBtn();
        String updatedBarcodeValue= scanBarcodeScreen.getNextBarcode(barcodeValue);
        System.out.println(updatedBarcodeValue);
        scanBarcodeScreen.enterBarcodeNumber(updatedBarcodeValue);
        getDriver().hideKeyboard();
        waitFor(2000);
        scanBarcodeScreen.clickGoBtn();
        scanBarcodeScreen.clickConfirmationPopupYesBtn();
        System.out.println("updatedBarcodeValue");
        String expectedMessage= "The Barcode # " + updatedBarcodeValue + " of the Unit # " + customerConfiguration.getUnitNumber() + " has been updated successfully.";
        System.out.println(expectedMessage);
    }




}