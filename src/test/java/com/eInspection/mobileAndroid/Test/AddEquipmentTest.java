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
public class AddEquipmentTest extends BaseScreen {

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


    public AddEquipmentTest() {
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
        searchResultScreen = new SearchResultScreen();
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();

    }


    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC02:-Verify Add new Equipment Test with barcode")
    public void verifyAddEquipmentTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);


        //Add equipment
        hamburgerMenuScreen.clickHamburgerMenu();
        waitFor(3000);
        hamburgerMenuScreen.clickAddEquipmentTab();
        waitFor(2000);
        addEquipmentScreen.enterCustomerName(customerConfiguration.getCustomerNameEquipment());
        addEquipmentScreen.enterModelName(customerConfiguration.getModelName(), customerConfiguration.getModelOption());
        addEquipmentScreen.enterSerial(customerConfiguration.getSerialNumber());
        addEquipmentScreen.enterCustomerUnit(customerConfiguration.getCustomerUnitNumber());
        addEquipmentScreen.enterBarcodeNumber(customerConfiguration.getBarcodeNumber());
        addEquipmentScreen.selectLineOfBusiness(customerConfiguration.getLineOfBusiness());
        addEquipmentScreen.clickAddEquipmentButton();
        waitFor(30000);
        assertion(addEquipmentScreen.getBarcodeValue(), customerConfiguration.getBarcodeNumber(), "Barcode is displayed on equipment added popup.", "Barcode is not displayed on equipment added popup.");
        waitFor(4000);
        addLog(Status.INFO, "Bar code number is: " + customerConfiguration.getBarcodeNumber());

        waitFor(2000);
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC03:-Verify add new equipment with random serial number test ")
    public void verifyAddEquipmentWithRandomSerialNumberTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_RANDOM_SERIAL_NUMBER_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        waitFor(2000);
        //Login
        settingsStartScreen.appSetting();
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(6000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);

        //Add new equipment
        homeScreen.clickSerialSearch();
        searchResultScreen.enterSearchText(customerConfiguration.getSerialNumber());
        Assert.assertTrue(searchResultScreen.isSerialNumberUnavailable(), "The entered serial number is already registered");
        waitFor(6000);
        searchResultScreen.selectAddEquipmentRadioButton();
        waitFor(2000);
        addEquipmentScreen.enterCustomerName(customerConfiguration.getCustomerNameEquipment());
        addEquipmentScreen.enterModelName(customerConfiguration.getModelName(), customerConfiguration.getModelOption());
        addEquipmentScreen.enterCustomerUnit(customerConfiguration.getCustomerUnitNumber());
        addEquipmentScreen.selectLineOfBusiness(customerConfiguration.getLineOfBusiness());
        addEquipmentScreen.clickAddEquipmentButton();
        waitFor(30000);
        customerConfiguration.setUnitNumber(addEquipmentScreen.getUnitNumberText());
        waitFor(4000);
        assertion(addEquipmentScreen.getEquipmentAddedPopupText(), "Equipment Added", "Equipment Added successfully.", "Equipment Added Failed.");
        addLog(Status.INFO, "Unit number is: " + customerConfiguration.getUnitNumber());
        waitFor(2000);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}

