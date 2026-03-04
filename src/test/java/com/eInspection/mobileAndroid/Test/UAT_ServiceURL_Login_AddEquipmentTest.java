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
public class UAT_ServiceURL_Login_AddEquipmentTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;
    LogDescription.LoginTestLogs loginTestLogs;


    public UAT_ServiceURL_Login_AddEquipmentTest() {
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
        hamburgerMenuScreen = new HamburgerMenuScreen();
        addEquipmentScreen = new AddEquipmentScreen();
        searchResultScreen = new SearchResultScreen();
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Verify Service URL and Tenant Code Verification")

    public void verifyServiceURLLoginAndAddEquipmentTest() throws Exception {
        addLog(Status.INFO, "Verify Service URL and Tenant Code Verification Started");
        settingsStartScreen.appSetting();
        waitFor(2000);
        if (customerConfiguration.getAuth_type().equalsIgnoreCase("Login")) {
            String versionText = loginScreen.getAppVersion();
            String versionNumber = loginScreen.getVersionPart(versionText, 1);
            SoftAssert softAssert = new SoftAssert();
            softAssertion(versionNumber, customerConfiguration.getVersion(), loginTestLogs.APP_VERSION_SUCCESS, loginTestLogs.APP_VERSION_FAILED, softAssert);

            addLog(Status.INFO, "Verify Login test started");
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
            softAssertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED, softAssert);

            addLog(Status.INFO, "Verify Add Equipment test started");
            hamburgerMenuScreen.clickHamburgerMenu();
            hamburgerMenuScreen.clickAddEquipmentTab();
            addEquipmentScreen.enterCustomerName(customerConfiguration.getCustomerNameEquipment());
            addEquipmentScreen.enterModelName(customerConfiguration.getModelName(), customerConfiguration.getModelOption());
            addEquipmentScreen.enterSerial(customerConfiguration.getSerialNumber());
            addEquipmentScreen.enterCustomerUnit(customerConfiguration.getCustomerUnitNumber());
            String barcode = getRandomNumberString();
            addEquipmentScreen.enterBarcodeNumber(barcode);
            customerConfiguration.setBarcodeNumber(barcode);
            addEquipmentScreen.selectLineOfBusiness(customerConfiguration.getLineOfBusiness());
            addEquipmentScreen.clickAddEquipmentButton();
            softAssertion(addEquipmentScreen.getEquipmentAddedPopupText(), "Equipment Added", "Equipment Added successfully.", "Equipment Added Failed.",softAssert);
            softAssert.assertAll();

        }
    }



    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
    }



}
