package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.eInspection.mobileAndroid.screens.BaseScreen;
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
public class MeterUpdateAndReplaceTest extends BaseScreen {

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
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;

    LogDescription.CreateServiceOrderTestLogs createServiceOrderTestLogs;

    LogDescription.VerifyMeterUpdateAndReplaceTestLogs meterUpdateAndReplaceTestLogs;
    DefaultFormScreen defaultFormScreen;
    SearchResultScreen searchResultScreen;

    InspectionSelectFormScreen inspectionSelectFormScreen;

    public MeterUpdateAndReplaceTest() {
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
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        meterUpdateAndReplaceTestLogs = new LogDescription().new VerifyMeterUpdateAndReplaceTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC14:-Validate Meter update test")
    public void verifyMeterUpdateTest() throws Exception {
        addLog(Status.INFO, meterUpdateAndReplaceTestLogs.VERIFY_METER_UPDATE_REPLACE_TEST_START);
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
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickInspectionTab();
            waitFor(2000);
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            waitFor(2000);
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            inspectionScreen.clickMeterReadingOption();

//            clickOnMeterReading();

            String meterReading = inspectionScreen.getCurrentMeterReading();
            inspectionScreen.enterCurrentMeterReading(meterReading);
            waitFor(5000);
            inspectionScreen.clickSubmitButton();
            waitFor(10000);
            defaultFormScreen.clickSignatureOkButton();
            waitFor(5000);
            defaultFormScreen.performActivitySignature();
            waitFor(30000);
            //assertion(inspectionScreen.getCurrentMeterReading(),customerConfiguration.getCurrentMeterReadingValue(),meterUpdateAndReplaceTestLogs.METER_UPDATE_SUCCESSFUL,
            //     meterUpdateAndReplaceTestLogs.METER_UPDATE_Failed);


            Assert.assertEquals(inspectionScreen.isMeterReadingUpdatedSuccessMessageDisplayed(),
                    meterUpdateAndReplaceTestLogs.METER_UPDATE_SUCCESSFUL);
        }
    }

    public void clickOnMeterReading() throws Exception {
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
        equipmentDetailScreen.clickActionButton();
        inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
        actionScreen.clickInspectionTab();
        inspectionScreen.clickInspectionDefaultOption();
        inspectionScreen.clickStartNewOption();
        waitFor(5000);
        inspectionScreen.clickMeterReadingOption();

    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC15:-Validate Meter Replace Test")
    public void verifyMeterReplaceTest() throws Exception {
        addLog(Status.INFO, meterUpdateAndReplaceTestLogs.VERIFY_METER_UPDATE_REPLACE_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        waitFor(7000);
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        waitFor(10000);
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickInspectionTab();
            waitFor(2000);
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            waitFor(2000);
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            inspectionScreen.clickMeterReadingOption();
//            clickOnMeterReading();
            waitFor(2000);
            System.out.println("last meter value: " + inspectionScreen.getLastMeterReadingValue());
            inspectionScreen.clickYesForMeterReadingOption(inspectionScreen.getLastMeterReadingValue());
            String meterReading = inspectionScreen.getLastMeterReading();
            inspectionScreen.enterLastMeterReading(meterReading, inspectionScreen.getLastMeterReadingValue());
            waitFor(5000);
            System.out.println("meter sequence is:  " + inspectionScreen.getMeterSequence());
            int meterSequence = inspectionScreen.getMeterSequence();
            inspectionScreen.clickSubmitButton();
            waitFor(10000);
            defaultFormScreen.clickSignatureOkButton();
            waitFor(5000);
            defaultFormScreen.performActivitySignature();
            waitFor(30000);
//            Assert.assertEquals(inspectionScreen.isMeterReadingUpdatedSuccessMessageDisplayed(), meterUpdateAndReplaceTestLogs.METER_UPDATE_SUCCESSFUL);
            softAssert.assertEquals(inspectionScreen.isMeterReadingUpdatedSuccessMessageDisplayed(), meterUpdateAndReplaceTestLogs.METER_UPDATE_SUCCESSFUL);
            inspectionScreen.clickOkButtonForNoActivity();
            waitFor(10000);
            // inspectionScreen.clickOnBackButton();
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(5000);

            equipmentDetailScreen.clickActionButton();
            actionScreen.clickInspectionTab();
            waitFor(2000);
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            waitFor(2000);
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionScreen.clickStartNewOption();
            waitFor(6000);
            inspectionScreen.clickMeterReadingOption();

//            clickOnMeterReading();
            waitFor(5000);
            inspectionScreen.scrollToMeterReading();
            waitFor(5000);
            int newMeterReadingSequence = inspectionScreen.getMeterSequence();
            assertTrue(newMeterReadingSequence > meterSequence,
                    meterUpdateAndReplaceTestLogs.METER_REPLACE_SUCCESSFUL, meterUpdateAndReplaceTestLogs.METER_REPLACE_FAILED);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }


}
