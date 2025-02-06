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

@Listeners(ExtentReportListener.class)
public class MeterUpdateWithoutSOTest extends BaseScreen {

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

    public MeterUpdateWithoutSOTest() {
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

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "Validate Meter update without service order test.")
    public void verifyMeterUpdateWoSOTest() throws Exception {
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

            if (customerConfiguration.meterUpdateToggle().equals("ON")) {
                addLog(Status.PASS, "Meter Update Toggle is On");
                inspectionScreen.clickMeterReadingOption();
                String meterReading = inspectionScreen.getCurrentMeterReading();
                inspectionScreen.enterCurrentMeterReading(meterReading);
                waitFor(5000);

                inspectionScreen.clickSubmitButton();
                waitFor(30000);
                defaultFormScreen.clickSignatureOkButton();
                waitFor(30000);
                defaultFormScreen.performActivitySignature();
                waitFor(30000);

                if (customerConfiguration.meterUpdateWithoutSOToggle().equals("ON")) {
                    System.out.println("Boolean value" + inspectionScreen.checkMeterReadingUpdateSuccessMsgDisplayed());
                    assertion(inspectionScreen.getMeterReadingUpdatedSuccessMessage(), "Meter reading updated successfully", "Meter reading updated successfully", "Meter reading failed to update");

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
        driver.quit();
        appiumService.stop();
    }


}
