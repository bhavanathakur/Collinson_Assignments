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
public class OfflineCheckInInspectionCheckOutTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;

    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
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
    public void setUp() {
        initialization();
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        softAssert = new SoftAssert();
        homeScreen = new HomeScreen();
        hamburgerMenuScreen = new HamburgerMenuScreen();
        addEquipmentScreen = new AddEquipmentScreen();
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

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC16:-Validate offline Check-in submitting activity")
    public void verifyOfflineCheckInTest() throws Exception {
        addLog(Status.INFO, OfflineCheckInInspectionCheckOutTestLogs.VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        waitFor(7000);
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        waitFor(10000);
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(17000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        //equipmentDetailScreen.clickDownloadOfflineButton();
        waitFor(5000);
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

//        homeScreenSettings.clickBackBtnGeneralSettings();
//        waitFor(1000);
//        homeScreenSettings.clickDashboardBackButton();
//        waitFor(10000);
//        equipmentDetailScreen.clickOnBackButton();
//        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
//        equipmentDetailScreen.clickActionButton();

        homeScreenSettings.clickBackBtnGeneralSettings();
        waitFor(1000);
        homeScreenSettings.clickDashboardBackButton();
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();

        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickCheckinTab();
            waitFor(2000);
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            checkinSelectFormScreen.clickStartNewDialog();
            waitFor(3000);
            driver.hideKeyboard();
            waitFor(2000);
            defaultFormScreen.clickCameraIcon();
            waitFor(5000);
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
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);

            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(2000);
            hamburgerMenuScreen.clickHamburgerMenu();
            waitFor(2000);
            settingsStartScreen.clickOnSettingsIconHamburger();
            homeScreenSettings.clickGeneralSettingsTab();
            settingsStartScreen.ClickOnOfflineModeToggle();
            waitFor(40000);

            assertion(settingsStartScreen.getOfflineSyncSuccessMessage(), ElementsName.OfflineSyncMessage, OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode,
                    OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
            waitFor(5000);
//        settingsStartScreen.clickSaveBtn();
//        waitFor(5000);
//        settingsStartScreen.clickPopupYesBtnForOfflineMode();
//        waitFor(10000);
//        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"),
//                OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode, OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC17:-Validate offline submitting activity Inspection")
    public void verifyOfflineInspectionTest() throws Exception {
        addLog(Status.INFO, OfflineCheckInInspectionCheckOutTestLogs.VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        waitFor(7000);
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        waitFor(10000);
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(17000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        //equipmentDetailScreen.clickDownloadOfflineButton();
        waitFor(5000);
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
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();

        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickInspectionTab();
            waitFor(2000);
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            driver.hideKeyboard();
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
            waitFor(4000);
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            waitFor(8000);
            defaultFormScreen.clickOkButton();
            Thread.sleep(7000);
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);

            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(2000);
            hamburgerMenuScreen.clickHamburgerMenu();
            waitFor(2000);
            settingsStartScreen.clickOnSettingsIconHamburger();
            homeScreenSettings.clickGeneralSettingsTab();
            settingsStartScreen.ClickOnOfflineModeToggle();
            waitFor(40000);


            assertion(settingsStartScreen.getOfflineSyncSuccessMessage(), ElementsName.OfflineSyncMessage, OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode,
                    OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
            waitFor(5000);
//        settingsStartScreen.clickSaveBtn();
//        waitFor(5000);
//        settingsStartScreen.clickPopupYesBtnForOfflineMode();
//        waitFor(10000);
//        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"),
//                OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode, OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 2, description = "TC18:-Validate offline submitting  activity Checkout")
    public void verifyOfflineCheckOutTest() throws Exception {

        addLog(Status.INFO, OfflineCheckInInspectionCheckOutTestLogs.VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        waitFor(7000);
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        waitFor(10000);
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(17000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        //equipmentDetailScreen.clickDownloadOfflineButton();
        waitFor(5000);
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
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickCheckoutTab();
            waitFor(2000);
            checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckOutForm());
            checkoutSelectFormScreen.clickCheckoutDefaultForm();
            checkoutSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            driver.hideKeyboard();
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
            Thread.sleep(7000);
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(2000);
            hamburgerMenuScreen.clickHamburgerMenu();
            settingsStartScreen.clickOnSettingsIconHamburger();
            homeScreenSettings.clickGeneralSettingsTab();
            homeScreenSettings.clickOnOfflineModeToggle();
            waitFor(40000);
            assertion(settingsStartScreen.getOfflineSyncSuccessMessage(), ElementsName.OfflineSyncMessage, OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode,
                    OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);
            waitFor(5000);
//        try{
//        settingsStartScreen.clickSaveBtn();
//        waitFor(5000);}
//        catch (Exception e){
//            addLog(Status.INFO,"Skipped Save button");
//        }
//        try{
//        settingsStartScreen.clickPopupYesBtnForOfflineMode();}
//          catch (Exception e){
//            addLog(Status.INFO,"Skipped clickPopupYesBtnForOfflineMode button");
//            waitFor(10000);
//        }
//
//        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"),
//                OfflineCheckInInspectionCheckOutTestLogs.SUCCESS_ONLINE_Mode, OfflineCheckInInspectionCheckOutTestLogs.Failed_ONLINE_Mode);

        }
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
