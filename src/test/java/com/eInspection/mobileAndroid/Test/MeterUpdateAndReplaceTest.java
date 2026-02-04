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
public class MeterUpdateAndReplaceTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    InspectionScreen inspectionScreen;
    LogDescription.VerifyMeterUpdateAndReplaceTestLogs meterUpdateAndReplaceTestLogs;
    DefaultFormScreen defaultFormScreen;
    SearchResultScreen searchResultScreen;
    InspectionSelectFormScreen inspectionSelectFormScreen;
    CheckinSelectFormScreen checkinSelectFormScreen;
    CheckinScreen checkinScreen;
    AttachMediaScreen attachMediaScreen;

    public MeterUpdateAndReplaceTest() {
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
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        inspectionScreen = new InspectionScreen();
        meterUpdateAndReplaceTestLogs = new LogDescription().new VerifyMeterUpdateAndReplaceTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        checkinScreen = new CheckinScreen();
        attachMediaScreen=new AttachMediaScreen();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC21:-Validate Meter Flag, update and replace meter value test",enabled = false)
    public void verifyMeterUpdateTest() throws Exception {
        addLog(Status.INFO, meterUpdateAndReplaceTestLogs.VERIFY_METER_UPDATE_REPLACE_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0016322");
        searchResultScreen.clickSearchedUnitNumber("EQ0016322");
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            checkinSelectFormScreen.clickStartNewDialog();
            if (customerConfiguration.meterUpdateToggle().equals("ON")) {
                addLog(Status.PASS, "Meter Update Toggle is On");
                checkinScreen.clickMeterReadingOption();
                String meterReading = checkinScreen.getCurrentMeterReading();
                checkinScreen.enterCurrentMeterReading(meterReading);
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
                waitFor(7000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                defaultFormScreen.clickSignatureTab();
                defaultFormScreen.performActivitySignature();
                waitFor(2000);
                assertion(checkinScreen.getMeterReadingUpdatedSuccessMessage(), "Meter reading updated successfully", "Meter reading updated successfully", "Meter reading failed to update");
            } else if (customerConfiguration.meterUpdateToggle().equals("OFF")) {
                addLog(Status.PASS, "Meter Update is OFF");
                softAssertion(String.valueOf(!checkinScreen.checkMeterReadingIsDisplayed()), "true", "Passed, Meter reading is not displayed", "Failed, Meter reading is displayed", softAssert);
            } else {
                addLog(Status.INFO, "No flag is provided from sheet");
            }
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC22:-Validate Meter Replace Test")
    public void verifyMeterReplaceTest() throws Exception {
        addLog(Status.INFO, meterUpdateAndReplaceTestLogs.VERIFY_METER_UPDATE_REPLACE_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0016322");
        searchResultScreen.clickSearchedUnitNumber("EQ0016322");
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            checkinSelectFormScreen.clickStartNewDialog();
            if (customerConfiguration.meterUpdateToggle().equals("ON")) {
                checkinScreen.clickMeterReadingOption();
                System.out.println("last meter value: " + inspectionScreen.getLastMeterReadingValue());
                checkinScreen.clickYesForMeterReadingOption(inspectionScreen.getLastMeterReadingValue());
                String meterReading = checkinScreen.getLastMeterReading();
                checkinScreen.enterLastMeterReading(meterReading, checkinScreen.getLastMeterReadingValue());
                scrollUpAfterExitFromField();
                System.out.println("meter sequence is:  " + checkinScreen.getMeterSequence());
                int meterSequence = checkinScreen.getMeterSequence();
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
                waitFor(7000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                defaultFormScreen.clickSignatureTab();
                defaultFormScreen.performActivitySignature();
                waitFor(2000);
                softAssertion(checkinScreen.getMeterReadingUpdatedSuccessMessage(), "Meter reading updated successfully", "Meter reading updated successfully", "Meter reading failed to update", softAssert);
                checkinScreen.clickOkButtonForNoActivity();
                waitFor(10000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                equipmentDetailScreen.clickActionButton();
                actionScreen.clickCheckinTab();
                checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
                checkinSelectFormScreen.clickCheckinDefaultForm();
                checkinScreen.clickStartNewOption();
                checkinScreen.clickMeterReadingOption();
                checkinScreen.scrollToMeterReading();
                int newMeterReadingSequence = checkinScreen.getMeterSequence();
                assertTrue(newMeterReadingSequence > meterSequence,
                        meterUpdateAndReplaceTestLogs.METER_REPLACE_SUCCESSFUL, meterUpdateAndReplaceTestLogs.METER_REPLACE_FAILED);
            } else if (customerConfiguration.meterUpdateToggle().equals("OFF")) {
                addLog(Status.PASS, "Meter Update is OFF");
                softAssertion(String.valueOf(!checkinScreen.checkMeterReadingIsDisplayed()), "true", "Passed, Meter reading is not displayed", "Failed, Meter reading is displayed", softAssert);
            } else {
                addLog(Status.INFO, "No flag is provided from sheet");
            }
        }
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
       quitDriver();

    }
}
