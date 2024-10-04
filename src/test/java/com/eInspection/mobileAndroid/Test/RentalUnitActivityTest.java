package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(ExtentReportListener.class)
public class RentalUnitActivityTest extends BaseScreen {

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

    public RentalUnitActivityTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization();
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
    }


    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC07:-Verify Checkin Activity Test")
    public void verifyRentalUnitActivityTest() throws Exception {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);

        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000660");
        searchResultScreen.clickSearchedUnitNumber("EQ0000660");
        equipmentDetailScreen.getOwnershipStatus();
        equipmentDetailScreen.clickActionButton();


//       Check-in activity

        actionScreen.clickCheckinTab();
        waitFor(2000);
        checkinSelectFormScreen.searchCheckinDefaultForm(prop.getProperty("checkin_form"));
        checkinSelectFormScreen.clickCheckinDefaultForm();
        checkinSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
        waitFor(8000);
        defaultFormScreen.clickOkButton();


//      Check out activity
        actionScreen.clickCheckoutTab();
        waitFor(2000);
        checkoutSelectFormScreen.searchCheckoutDefaultForm(prop.getProperty("checkout_form"));
        checkoutSelectFormScreen.clickCheckoutDefaultForm();
        checkoutSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
//        assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"));
        waitFor(8000);
        defaultFormScreen.clickOkButton();


//++++++++++++++++++++++++++++++++++++++++++++++++
        checkinSelectFormScreen.searchCheckinDefaultForm(prop.getProperty("checkin_form"));
        checkinSelectFormScreen.clickCheckinDefaultForm();
        checkinSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultFormScreen.clickCameraIcon();
        waitFor(2000);
        attachMediaScreen.clickImageTab();
        waitFor(2000);
        attachMediaScreen.clickGalleryIcon();
        attachMediaScreen.selectFile();
        attachMediaScreen.clickDoneButton();

        attachMediaScreen.clickVideoTab();
        attachMediaScreen.clickGalleryIcon();
        attachMediaScreen.selectFile();
        attachMediaScreen.clickDoneButton();
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(3000);
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
        waitFor(8000);
        defaultFormScreen.clickOkButton();
        Thread.sleep(8000);
        Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(), prop.getProperty("equipment_history"));
        equipmentHistoryScreen.clickFirstRecordMenu();
        Thread.sleep(40000);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(15000);
        equipmentHistoryScreen.clickFirstRecordMenu();
        Thread.sleep(20000);
        equipmentHistoryScreen.clickDownloadPdf();
        waitFor(7000);
        assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
