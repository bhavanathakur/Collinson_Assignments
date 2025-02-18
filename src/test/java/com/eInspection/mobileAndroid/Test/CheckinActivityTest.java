package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.BaseScreen;
import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(ExtentReportListener.class)
public class CheckinActivityTest extends BaseScreen {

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
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;


    public CheckinActivityTest() {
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
    }

    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC07:-Verify Checkin Activity Test")
    public void verifyCheckinActivityTest() throws Exception {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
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
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            waitFor(2000);
            assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);
            defaultFormScreen.clickOkButton();
            Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(), prop.getProperty("equipment_history"));
            equipmentHistoryScreen.clickFirstRecordMenu();
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(30000);
            equipmentHistoryScreen.clickFirstRecordMenu();
            Thread.sleep(30000);
            equipmentHistoryScreen.clickDownloadPdf();
            waitFor(5000);
//            try {
//                if (equipmentHistoryScreen.checkOkBtnDisplayed()) {
//                    equipmentHistoryScreen.clickOk();
//                    waitFor(15000);
//                    equipmentHistoryScreen.clickFirstRecordMenu();
//                    Thread.sleep(20000);
//                    equipmentHistoryScreen.clickDownloadPdf();
//                    waitFor(5000);
//                }
//
//            } catch (NoSuchElementException e) {
//                System.out.println("Element not found");
//            }
            assertTrue(equipmentHistoryScreen.getPdfDocTitle(), checkinActivityTestLogs.ACTIVITY_DOCUMENT_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_DOCUMENT_FAILED);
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
