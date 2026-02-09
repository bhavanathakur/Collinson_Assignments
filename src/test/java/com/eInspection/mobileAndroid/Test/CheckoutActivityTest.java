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

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class CheckoutActivityTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    DefaultFormScreen defaultFormScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.CheckOutActivityTestLogs checkOutActivityTestLogs;

    public CheckoutActivityTest() {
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
        addEquipmentScreen = new AddEquipmentScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        checkOutActivityTestLogs = new LogDescription().new CheckOutActivityTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC09:-Verify Checkout Activity Test")
    public void verifyCheckoutActivityTest() throws Exception {
        addLog(Status.INFO, checkOutActivityTestLogs.VERIFY_CHECKOUT_ACTIVITY_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckoutTab();
            checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckOutForm());
            checkoutSelectFormScreen.clickCheckoutDefaultForm();
            checkoutSelectFormScreen.clickStartNewDialog();
            defaultFormScreen.clickCameraIcon();
            attachMediaScreen.clickImageTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            waitFor(3000);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            waitFor(2000);
            assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            defaultFormScreen.clickOkButton();
            Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(), prop.getProperty("equipment_history"));
            equipmentHistoryScreen.clickFirstRecordMenu();
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(30000);
            equipmentHistoryScreen.clickFirstRecordMenu();
            Thread.sleep(30000);
            equipmentHistoryScreen.clickDownloadPdf();
            waitFor(7000);
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
            waitFor(4000);
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
       quitDriver();

    }
}

