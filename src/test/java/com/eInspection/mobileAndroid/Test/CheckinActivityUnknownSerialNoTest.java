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
public class CheckinActivityUnknownSerialNoTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    DefaultFormScreen defaultFormScreen;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.CheckInActivityUnknownSerialNo checkInActivityUnknownSerialNo;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    SearchResultScreen searchResultScreen;

    public CheckinActivityUnknownSerialNoTest() {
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
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        checkInActivityUnknownSerialNo = new LogDescription().new CheckInActivityUnknownSerialNo();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        searchResultScreen = new SearchResultScreen();
    }

    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC07:-Verify Checkin Activity with unknown serial number test")
    public void verifyCheckinActivityUnknownSerialNoTest() throws Exception {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        String randomSerialNo = getRandomString();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            //Login
            settingsStartScreen.appSetting();
            System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
            homeScreen.clickSerialSearch();
            searchResultScreen.enterSerialSearchText(randomSerialNo);
            searchResultScreen.selectCriteria();
            searchResultScreen.enterManufacturerName(customerConfiguration.getManufacturerName());
            searchResultScreen.selectFirstManufacturerEntry();
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            getDriver().hideKeyboard();
            checkinSelectFormScreen.clickStartNewDialog();
            checkinSelectFormScreen.clickHeaderTab();
//            Scroll to make and validate
//            scrollToTextPartialMatch("Make");
//            System.out.println("Make is :" + checkinSelectFormScreen.getMakeText());
//            softAssert.assertEquals(customerConfiguration.getManufacturerName(), checkinSelectFormScreen.getMakeText(), checkInActivityUnknownSerialNo.CHECKIN_ACTIVITY_MANUFACTURER_PASS);
////            Scroll to S/N and validate
//            scrollToTextPartialMatch("S/N");
//            System.out.println("Serial is :" + checkinSelectFormScreen.getSerialNoText());
//            assertion(checkinSelectFormScreen.getSerialNoText(), randomSerialNo, checkInActivityUnknownSerialNo.CHECKIN_ACTIVITY_UNKNOWN_SERIAL_NO_PASS, checkInActivityUnknownSerialNo.CHECKIN_ACTIVITY_UNKNOWN_SERIAL_NO_FAIL);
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
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
      quitDriver();

    }
}
