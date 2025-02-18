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

import com.eInspection.mobileAndroid.screens.BaseScreen;

@Listeners(ExtentReportListener.class)
public class InprogressActivityTest extends BaseScreen {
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
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.InprogressActivityTestLogs inprogressActivityTestLogs;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    InprogressActivitiesScreen inprogressActivitiesScreen;

    public InprogressActivityTest() {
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
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        inprogressActivitiesScreen = new InprogressActivitiesScreen();
        inprogressActivityTestLogs = new LogDescription().new InprogressActivityTestLogs();
    }


    @Test(priority = 0, description = "TC11:-Verify Continue Inprogress Activity Test")
    public void verifyContinueInprogressActivityTest() throws Exception {
        addLog(Status.INFO, inprogressActivityTestLogs.VERIFY_INPROGRESS_ACTIVITY_CONTINUE_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();

            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            checkinSelectFormScreen.clickStartNewDialog();
            defaultFormScreen.clickCameraIcon();
            attachMediaScreen.clickImageTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();

            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            homeScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(2000);
            //save transaction id
            customerConfiguration.setInprogressTransactionId(inprogressActivitiesScreen.getInprogressTractionId());
            inprogressActivitiesScreen.clickThreeDotMenu();
            inprogressActivitiesScreen.clickContinueOption();
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            waitFor(2000);
            assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            defaultFormScreen.clickOkButton();
            addLog(Status.INFO, "Inprogress activity continued successfully");
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @Test(priority = 1, description = "TC12:-Verify Submit Inprogress Activity Test")
    public void verifySubmitInprogressActivityTest() throws Exception {
        addLog(Status.INFO, inprogressActivityTestLogs.VERIFY_INPROGRESS_ACTIVITY_SUBMIT_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());

            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();


            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            checkinSelectFormScreen.clickStartNewDialog();
            defaultFormScreen.clickCameraIcon();
            attachMediaScreen.clickImageTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();

            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();
            driver.pressKey(new KeyEvent(AndroidKey.BACK));

            homeScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(2000);
            customerConfiguration.setInprogressTransactionId(inprogressActivitiesScreen.getInprogressTractionId());

            inprogressActivitiesScreen.clickThreeDotMenu();
            inprogressActivitiesScreen.clickSubmitOption();
            defaultFormScreen.clickSignatureOkButton();
            defaultFormScreen.performActivitySignature();
            assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            defaultFormScreen.clickOkButton();
//            assertion(equipmentHistoryScreen.getTransactionIdFromFirstRecord(), customerConfiguration.getInprogressTransactionId(), "Transaction successfully matched", "Failed to create transaction");
            addLog(Status.INFO, "Inprogress submitted deleted successfully");
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }


    @Test(priority = 3, description = "TC13:-Verify Delete Inprogress Activity Test")
    public void verifyDeleteInprogressActivityTest() throws Exception {
        addLog(Status.INFO, inprogressActivityTestLogs.VERIFY_INPROGRESS_ACTIVITY_DELETE_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());

            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();

            waitFor(2000);
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            checkinSelectFormScreen.clickStartNewDialog();
            defaultFormScreen.clickCameraIcon();
            attachMediaScreen.clickImageTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();

            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();
            driver.pressKey(new KeyEvent(AndroidKey.BACK));

            homeScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickInProgressTab();
            customerConfiguration.setInprogressTransactionId(inprogressActivitiesScreen.getInprogressTractionId());
            inprogressActivitiesScreen.clickThreeDotMenu();
            inprogressActivitiesScreen.clickDeleteOption();
            waitFor(5000);

            addLog(Status.INFO, "Inprogress activity deleted successfully");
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
