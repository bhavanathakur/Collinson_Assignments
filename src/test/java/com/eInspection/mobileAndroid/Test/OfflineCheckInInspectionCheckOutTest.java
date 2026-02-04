package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class OfflineCheckInInspectionCheckOutTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    InspectionScreen inspectionScreen;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    InspectionSelectFormScreen inspectionSelectFormScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.VerifyOfflineCheckInInspectionCheckOutTestLogs OfflineCheckInInspectionCheckOutTestLogs;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    DefaultFormScreen defaultFormScreen;
    HomeScreenSettings homeScreenSettings;

    public OfflineCheckInInspectionCheckOutTest() {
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
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        inspectionScreen = new InspectionScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();
        OfflineCheckInInspectionCheckOutTestLogs = new LogDescription().new VerifyOfflineCheckInInspectionCheckOutTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        homeScreenSettings = new HomeScreenSettings();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC23:-Validate offline Check-in submitting activity",enabled = false)
    public void verifyOfflineCheckInTest() throws Exception {
        addLog(Status.INFO, OfflineCheckInInspectionCheckOutTestLogs.VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START);
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
       // equipmentDetailScreen.clickDownloadOfflineButton();
        waitFor(5000);
        equipmentDetailScreen.clickButtonAndWaitForLoadingIcon();
        softAssertion(equipmentDetailScreen.getDownloadSuccessMessage(), OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_DOWNLOAD_OFFLINE,
                ElementsName.SuccessMessage_Download_Offline, ElementsName.FailureMessage_Download_Offline, softAssert);
        equipmentDetailScreen.clickOkButton();
        equipmentDetailScreen.clickOnBackButton();
        hamburgerMenuScreen.clickHamburgerMenu();
        settingsStartScreen.clickOnSettingsIcon();
//        Adding changes for setting screen added
        homeScreenSettings.clickGeneralSettingsTab();
        waitFor(1000);
        homeScreenSettings.clickOnOfflineModeToggle();
        waitFor(1000);
        homeScreenSettings.clickPopupYesBtnForOfflineMode();
        waitFor(1000);
        softAssertion(settingsStartScreen.getOfflineSuccessMessage(), OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_OFFLINE_Mode,
                ElementsName.OfflineModeActivated, ElementsName.OfflineFailedModeActivated, softAssert);
        homeScreenSettings.clickBackBtnGeneralSettings();
        waitFor(1000);
        homeScreenSettings.clickDashboardBackButton();
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickCheckinTab();
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            checkinSelectFormScreen.clickStartNewDialog();
            getDriver().hideKeyboard();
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
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            hamburgerMenuScreen.clickHamburgerMenu();
            settingsStartScreen.clickOnSettingsIconHamburger();
            homeScreenSettings.clickGeneralSettingsTab();
            settingsStartScreen.ClickOnOfflineModeToggle();
            softAssertion(settingsStartScreen.getOfflineSyncSuccessMessage(), ElementsName.OfflineSyncMessage, OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode,
                    OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode, softAssert);
            waitFor(5000);
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC24:-Validate offline submitting activity Inspection",enabled = false)
    public void verifyOfflineInspectionTest() throws Exception {
        addLog(Status.INFO, OfflineCheckInInspectionCheckOutTestLogs.VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickButtonAndWaitForLoadingIcon();
        assertion(equipmentDetailScreen.getDownloadSuccessMessage(), OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_DOWNLOAD_OFFLINE,
                ElementsName.SuccessMessage_Download_Offline, ElementsName.FailureMessage_Download_Offline);
        equipmentDetailScreen.clickOkButton();
        equipmentDetailScreen.clickOnBackButton();
        hamburgerMenuScreen.clickHamburgerMenu();
        settingsStartScreen.clickOnSettingsIcon();
        homeScreenSettings.clickGeneralSettingsTab();
        waitFor(1000);
        homeScreenSettings.clickOnOfflineModeToggle();
        waitFor(1000);
        homeScreenSettings.clickPopupYesBtnForOfflineMode();
        waitFor(1000);
        assertion(settingsStartScreen.getOfflineSuccessMessage(), OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_OFFLINE_Mode,
                ElementsName.OfflineModeActivated, ElementsName.OfflineFailedModeActivated);
        homeScreenSettings.clickBackBtnGeneralSettings();
        waitFor(1000);
        homeScreenSettings.clickDashboardBackButton();
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickInspectionTab();
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionSelectFormScreen.clickStartNewDialog();
            getDriver().hideKeyboard();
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
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            hamburgerMenuScreen.clickHamburgerMenu();
            settingsStartScreen.clickOnSettingsIconHamburger();
            homeScreenSettings.clickGeneralSettingsTab();
            settingsStartScreen.ClickOnOfflineModeToggle();
            waitFor(40000);
            assertion(settingsStartScreen.getOfflineSyncSuccessMessage(), ElementsName.OfflineSyncMessage, OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode,
                    OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
            waitFor(5000);
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 2, description = "TC25:-Validate offline submitting  activity Checkout")
    public void verifyOfflineCheckOutTest() throws Exception {
        addLog(Status.INFO, OfflineCheckInInspectionCheckOutTestLogs.VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickButtonAndWaitForLoadingIcon();
        assertion(equipmentDetailScreen.getDownloadSuccessMessage(), OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_DOWNLOAD_OFFLINE,
                ElementsName.SuccessMessage_Download_Offline, ElementsName.FailureMessage_Download_Offline);
        equipmentDetailScreen.clickOkButton();
        equipmentDetailScreen.clickOnBackButton();
        hamburgerMenuScreen.clickHamburgerMenu();
        settingsStartScreen.clickOnSettingsIcon();
//        Adding changes for setting screen added
        homeScreenSettings.clickGeneralSettingsTab();
        waitFor(1000);
        homeScreenSettings.clickOnOfflineModeToggle();
        waitFor(1000);
        homeScreenSettings.clickPopupYesBtnForOfflineMode();
        waitFor(1000);
        assertion(settingsStartScreen.getOfflineSuccessMessage(), OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_OFFLINE_Mode,
                ElementsName.OfflineModeActivated, ElementsName.OfflineFailedModeActivated);
        homeScreenSettings.clickBackBtnGeneralSettings();
        waitFor(1000);
        homeScreenSettings.clickDashboardBackButton();
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickCheckoutTab();
            checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckOutForm());
            checkoutSelectFormScreen.clickCheckoutDefaultForm();
            checkoutSelectFormScreen.clickStartNewDialog();
            getDriver().hideKeyboard();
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
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            hamburgerMenuScreen.clickHamburgerMenu();
            settingsStartScreen.clickOnSettingsIconHamburger();
            homeScreenSettings.clickGeneralSettingsTab();
            homeScreenSettings.clickOnOfflineModeToggle();
            waitFor(40000);
            assertion(settingsStartScreen.getOfflineSyncSuccessMessage(), ElementsName.OfflineSyncMessage, OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode,
                    OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
            waitFor(5000);
        }
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
       quitDriver();
    }
}
