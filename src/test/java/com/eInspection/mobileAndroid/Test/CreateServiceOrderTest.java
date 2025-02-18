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
public class CreateServiceOrderTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;

    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    InspectionScreen inspectionScreen;
    LogDescription.CreateServiceOrderTestLogs createServiceOrderTestLogs;
    DefaultFormScreen defaultFormScreen;
    SearchResultScreen searchResultScreen;
    InspectionSelectFormScreen inspectionSelectFormScreen;

    public CreateServiceOrderTest() {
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
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        inspectionScreen = new InspectionScreen();
        createServiceOrderTestLogs = new LogDescription().new CreateServiceOrderTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();
        customerConfiguration = new CustomerConfiguration();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
    }


    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC06:-Verify Create Service order Test")
    public void verifyCreateServiceOrderTest() throws Exception {
        addLog(Status.INFO, createServiceOrderTestLogs.VERIFY_SERVICE_ORDER_TEST_START);
       
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickInspectionTab();
//            waitFor(3000);
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
//            waitFor(2000);
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionScreen.clickStartNewOption();
            inspectionScreen.clickCoolingSystemOption();
            inspectionScreen.clickServiceableRadioButtonOption();
            inspectionScreen.clickSubmitButton();
            inspectionScreen.clickOkButton();
//            waitFor(7000);
            defaultFormScreen.performActivitySignature();
//            Thread.sleep(10000);
            inspectionScreen.clickYesButtonForServiceOrder();
//            Thread.sleep(10000);
//            Assert.assertTrue(inspectionScreen.isServiceOrderSuccessMessageDisplayed(), "Success service order message is displayed");
            assertTrue(inspectionScreen.isServiceOrderSuccessMessageDisplayed(), "Success service order message is displayed", "Success service order message is not displayed");
            inspectionScreen.getServiceOrderNumber();
            customerConfiguration.setServiceOrder(inspectionScreen.getServiceOrderNumber());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}









