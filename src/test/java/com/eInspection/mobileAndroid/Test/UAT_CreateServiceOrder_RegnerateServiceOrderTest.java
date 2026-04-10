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
public class UAT_CreateServiceOrder_RegnerateServiceOrderTest extends BaseScreen
{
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
    EquipmentHistoryScreen equipmentHistoryScreen;


    public UAT_CreateServiceOrder_RegnerateServiceOrderTest(){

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
            equipmentHistoryScreen = new EquipmentHistoryScreen();
    }

    @Test(priority = 0, description = "Verify Create Service order and Regenerate Service Order Test")
    public void verifyCreateAndRegenerateServiceOrderTest() throws Exception {
        addLog(Status.INFO, createServiceOrderTestLogs.VERIFY_SERVICE_ORDER_TEST_START);
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumberForSO());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumberForSO());
        equipmentDetailScreen.clickActionButton();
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
            SoftAssert softAssert = new SoftAssert();
            softAssert.assertTrue(inspectionScreen.isServiceOrderSuccessMessageDisplayed(),"Service order created successfully: " + customerConfiguration.getServiceOrder());
           // inspectionScreen.getServiceOrderNumber();
         //   customerConfiguration.setServiceOrder(inspectionScreen.getServiceOrderNumber());
            inspectionScreen.clickOkButton();
            waitFor(30000);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            //Regenerate Service Order
            addLog(Status.INFO, "Verify Regenerate Service Order Test Started");
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickInspectionTab();
            inspectionSelectFormScreen.searchInspectionDefaultForm(customerConfiguration.getDefaultInspectionForm());
            inspectionSelectFormScreen.clickInspectionDefaultForm();
            inspectionScreen.clickStartNewOption();
             inspectionScreen.clickCoolingSystemOption();
            inspectionScreen.clickServiceableRadioButtonOption();
            inspectionScreen.clickSubmitButton();
            inspectionScreen.clickOkBtn();
            defaultFormScreen.performActivitySignature();
            Thread.sleep(10000);
            inspectionScreen.clickNoButtonForServiceOrder();
            Thread.sleep(10000);
            inspectionScreen.clickOkButtonForNoActivity();
            waitFor(5000);
            equipmentHistoryScreen.clickMenuOption();
            waitFor(30000);
            equipmentHistoryScreen.clickRegenerateSOOption();
            waitFor(60000);
            softAssertion(equipmentHistoryScreen.isRegenerateServiceOrderSuccessMessageDisplayed(),
                    "Service order created successfully: " + customerConfiguration.getServiceOrder(),"Success Regenerate service order message is displayed", "Success Regenerate service order message is not displayed",softAssert);
            softAssert.assertAll();


}}
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
    }}