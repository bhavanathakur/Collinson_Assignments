package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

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
        createServiceOrderTestLogs = new LogDescription().new CreateServiceOrderTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();
        customerConfiguration = new CustomerConfiguration();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
    }

    @Test(priority = 0, description = "TC12:-Verify Create Service order Test")
    public void verifyCreateServiceOrderTest() throws Exception {
        addLog(Status.INFO, createServiceOrderTestLogs.VERIFY_SERVICE_ORDER_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000065");
        searchResultScreen.clickSearchedUnitNumber("EQ0000065");
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickInspectionTab();
//            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getServiceOrderForm());
//            inspectionSelectFormScreen.clickInspectionDefaultForm(customerConfiguration.getServiceOrderForm());
            inspectionScreen.clickStartNewOption();
          //  inspectionScreen.clickCoolingSystemOption();
            getDriver().hideKeyboard();
            inspectionScreen.clickCoolingSystemOption();
            inspectionScreen.clickServiceableRadioButtonOption();
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            inspectionScreen.clickSubmitButton();
            inspectionScreen.clickYesButtonForServiceOrder();
//            Assert.assertTrue(inspectionScreen.isServiceOrderSuccessMessageDisplayed(), "Success service order message is displayed");
            assertTrue(inspectionScreen.isServiceOrderSuccessMessageDisplayed(), "Success service order message is displayed", "Success service order message is not displayed");
            inspectionScreen.getServiceOrderNumber();
            customerConfiguration.setServiceOrder(inspectionScreen.getServiceOrderNumber());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
      quitDriver();
    }
}









