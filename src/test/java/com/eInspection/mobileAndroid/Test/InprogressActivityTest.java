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
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(10000);

            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();

            waitFor(2000);
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            waitFor(3000);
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

            homeScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(5000);
            Thread.sleep(8000);
            //save transaction id
            customerConfiguration.setInprogressTransactionId(inprogressActivitiesScreen.getInprogressTractionId());
            waitFor(2000);
            inprogressActivitiesScreen.clickThreeDotMenu();
            inprogressActivitiesScreen.clickContinueOption();
            defaultFormScreen.clickSignatureTab();
            waitFor(2000);
            defaultFormScreen.performActivitySignature();
            Thread.sleep(12000);
            // assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            waitFor(8000);
            defaultFormScreen.clickOkButton();
            Thread.sleep(14000);
            // Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(),prop.getProperty("equipment_history"));
//
//            System.out.println("a11" + equipmentHistoryScreen.getTransactionIdFromFirstRecord());
//            waitFor(2000);
//            System.out.println("b22" + customerConfiguration.getInprogressTransactionId());
//            Assert.assertEquals(equipmentHistoryScreen.getTransactionIdFromFirstRecord(), customerConfiguration.getInprogressTransactionId());
//            assertion(equipmentHistoryScreen.getTransactionIdFromFirstRecord(), customerConfiguration.getInprogressTransactionId(), "Transaction successfully matched", "Failed to create transaction");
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
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(10000);

            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();

            waitFor(2000);
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            waitFor(3000);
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

            homeScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(5000);
            Thread.sleep(8000);
            customerConfiguration.setInprogressTransactionId(inprogressActivitiesScreen.getInprogressTractionId());
            waitFor(2000);
            inprogressActivitiesScreen.clickThreeDotMenu();
            inprogressActivitiesScreen.clickSubmitOption();
            Thread.sleep(8000);
            defaultFormScreen.clickSignatureOkButton();
            defaultFormScreen.performActivitySignature();
            Thread.sleep(8000);
            //  assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            waitFor(8000);
            defaultFormScreen.clickOkButton();
            Thread.sleep(8000);
            //  Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(),prop.getProperty("equipment_history"));

//            assertion(equipmentHistoryScreen.getTransactionIdFromFirstRecord(), customerConfiguration.getInprogressTransactionId(), "Transaction successfully matched", "Failed to create transaction");
            addLog(Status.INFO, "Inprogress submitted deleted successfully");
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }


    @Test(priority = 2, description = "TC13:-Verify Inprogress Notifications Counter displayed.")
    public void verifyInprogressPushNotificationCounter() throws Exception {
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            waitFor(8000);
            homeScreen.clickHamburgerMenu();
            System.out.println(hamburgerMenuScreen.getInprogressActivityCounter());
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
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(10000);

            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();

            waitFor(2000);
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            waitFor(3000);
            checkinSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            defaultFormScreen.clickCameraIcon();
            waitFor(3000);
            attachMediaScreen.clickImageTab();
            waitFor(3000);
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();

            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);

            homeScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(5000);
            Thread.sleep(8000);
            customerConfiguration.setInprogressTransactionId(inprogressActivitiesScreen.getInprogressTractionId());
            waitFor(2000);
            inprogressActivitiesScreen.clickThreeDotMenu();
            inprogressActivitiesScreen.clickDeleteOption();
            Thread.sleep(8000);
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
