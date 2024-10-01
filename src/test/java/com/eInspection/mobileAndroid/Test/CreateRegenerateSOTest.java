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
public class CreateRegenerateSOTest extends BaseScreen {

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

    EquipmentHistoryScreen equipmentHistoryScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;

    LogDescription.CreateRegenerateServiceOrderTestLogs createRegenerateServiceOrderTestLogs;
    SearchResultScreen searchResultScreen;
    DefaultFormScreen defaultFormScreen;

    public CreateRegenerateSOTest(){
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
        inspectionScreen=new InspectionScreen();
        equipmentHistoryScreen=new EquipmentHistoryScreen();
    //    addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        createRegenerateServiceOrderTestLogs=new LogDescription().new CreateRegenerateServiceOrderTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        searchResultScreen = new SearchResultScreen();
        defaultFormScreen = new DefaultFormScreen();

    }

    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC11:-Verify Create Regenerate Service order Test")
    public void verifyCreateRegenerateServiceOrderTest() throws Exception {
        addLog(Status.INFO, createRegenerateServiceOrderTestLogs.VERIFY_REGENERATE_SERVICE_ORDER_TEST_START);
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

        //CheckinActivity
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("VM0002433");
        searchResultScreen.clickSearchedUnitNumber("VM0002433");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickInspectionTab();
        inspectionScreen.clickInspectionDefaultOption();
        inspectionScreen.clickStartNewOption();
        inspectionScreen.clickCoolingSystemOption();
        inspectionScreen.clickServiceableRadioButtonOption();
        inspectionScreen.clickSubmitButton();
        inspectionScreen.clickOkButton();
        waitFor(5000);
        defaultFormScreen.performActivitySignature();
//        inspectionScreen.performSign();
//        inspectionScreen.enterDriverName(customerConfiguration.getDriverName());
//        inspectionScreen.performSign();
//        inspectionScreen.clickCustomerName();
//        inspectionScreen.performSign();
//        inspectionScreen.enterCustomerName(customerConfiguration.getCustomerName());
//        inspectionScreen.performSign();
//        inspectionScreen.clickYardName();
//        inspectionScreen.performSign();
//        inspectionScreen.enterYardName(customerConfiguration.getYardName());
//        inspectionScreen.performSign();
//        waitFor(5000);
//        inspectionScreen.clickSubmitSignatureButton();
        waitFor(5000);
        inspectionScreen.clickNoButtonForServiceOrder();
        waitFor(5000);
        inspectionScreen.clickOkButtonForNoActivity();
        waitFor(5000);
        equipmentHistoryScreen.clickMenuOption();
        waitFor(30000);
        equipmentHistoryScreen.clickRegenerateSOOption();
        waitFor(30000);
     //   Assert.assertTrue(equipmentHistoryScreen.isRegenerateServiceOrderSuccessMessageDisplayed(),"Success Regenerate service order message is displayed");

    Assert.assertEquals(equipmentHistoryScreen.isRegenerateServiceOrderSuccessMessageDisplayed(),"Service order created successfully");
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
