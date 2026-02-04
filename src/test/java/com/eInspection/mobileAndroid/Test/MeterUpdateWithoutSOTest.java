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
public class MeterUpdateWithoutSOTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    InspectionScreen inspectionScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.VerifyMeterUpdateAndReplaceTestLogs meterUpdateAndReplaceTestLogs;
    DefaultFormScreen defaultFormScreen;
    SearchResultScreen searchResultScreen;
    InspectionSelectFormScreen inspectionSelectFormScreen;
    AttachMediaScreen attachMediaScreen;

    public MeterUpdateWithoutSOTest() {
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
        loginTestLogs = new LogDescription().new LoginTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
        attachMediaScreen=new AttachMediaScreen();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC18 :Validate Meter update without service order test(enabling/disabling).")
    public void verifyMeterUpdateWoSOTest() throws Exception {
        addLog(Status.INFO, meterUpdateAndReplaceTestLogs.VERIFY_METER_UPDATE_WO_SO_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0016322");
        searchResultScreen.clickSearchedUnitNumber("EQ0016322");
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickInspectionTab();
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionSelectFormScreen.clickStartNewDialog();
            if (customerConfiguration.meterUpdateToggle().equals("ON")) {
                addLog(Status.PASS, "Meter Update Toggle is On");
                inspectionScreen.clickMeterReadingOption();
                String meterReading = inspectionScreen.getCurrentMeterReading();
                inspectionScreen.enterCurrentMeterReading(meterReading);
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
                waitFor(20000);
                scrollBySmallAmount();
                if (customerConfiguration.meterUpdateWithoutSOToggle().equals("ON")) {
                    System.out.println("Boolean value" + inspectionScreen.checkMeterReadingUpdateSuccessMsgDisplayed());
//                    assertion(inspectionScreen.getMeterReadingUpdatedSuccessMessage(), "Meter reading updated successfully", "Meter reading updated successfully", "Meter reading failed to update");
                    scrollBySmallAmount();
                    Assert.assertEquals(inspectionScreen.getMeterReadingUpdatedSuccessMessage(), "Meter reading updated successfully");
                } else if (customerConfiguration.meterUpdateWithoutSOToggle().equals("OFF")) {
                    System.out.println("Boolean value" + inspectionScreen.checkMeterReadingUpdateSuccessMsgDisplayed());
                    Assert.assertFalse(inspectionScreen.checkMeterReadingUpdateSuccessMsgDisplayed());
//                    assertion(inspectionScreen.isMeterReadingUpdatedSuccessMessageDisplayed(), "", "Meter reading updated successfully", "Meter reading failed to update");
                }
            } else if (customerConfiguration.meterUpdateToggle().equals("OFF")) {
                addLog(Status.PASS, "Meter Update is OFF");
                assertion(String.valueOf(!inspectionScreen.checkMeterReadingIsDisplayed()), "true", "Passed, Meter reading is not displayed", "Failed, Meter reading is displayed");
            } else {
                addLog(Status.INFO, "No flag is provided from sheet");
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        appiumService.stop();
    }
}
