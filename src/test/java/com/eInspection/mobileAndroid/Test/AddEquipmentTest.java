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

import java.lang.reflect.Method;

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

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC02:-Verify Add new Equipment Test with barcode",enabled = false)
    public void verifyAddEquipmentTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        //Add equipment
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
        assertion(addEquipmentScreen.getBarcodeValue(), customerConfiguration.getBarcodeNumber(), "Barcode is displayed on equipment added popup.", "Barcode is not displayed on equipment added popup.");
        addLog(Status.INFO, "Bar code number is: " + customerConfiguration.getBarcodeNumber());
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 1, description = "TC03:-Verify add new equipment with random serial number test ",enabled = false)
    public void verifyAddEquipmentWithRandomSerialNumberTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_RANDOM_SERIAL_NUMBER_TEST_START);
        customerConfiguration.setRandomSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        //Add new equipment
        homeScreen.clickSerialSearch();
        searchResultScreen.enterSearchText();
        Assert.assertTrue(searchResultScreen.isSerialNumberUnavailable(), "The entered serial number is already registered");
        searchResultScreen.selectAddEquipmentRadioButton();
        addEquipmentScreen.enterCustomerName(customerConfiguration.getCustomerNameEquipment());
        addEquipmentScreen.enterModelName(customerConfiguration.getModelName(), customerConfiguration.getModelOption());
        addEquipmentScreen.enterCustomerUnit(customerConfiguration.getCustomerUnitNumber());
        addEquipmentScreen.selectLineOfBusiness(customerConfiguration.getLineOfBusiness());
        addEquipmentScreen.clickAddEquipmentButton();
        customerConfiguration.setUnitNumber(addEquipmentScreen.getUnitNumberText());
        assertion(addEquipmentScreen.getEquipmentAddedPopupText(), "Equipment Added", "Equipment Added successfully.", "Equipment Added Failed.");
        addLog(Status.INFO, "Unit number is: " + customerConfiguration.getUnitNumber());
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 2, description = "Verify the Mandatory validation for the customer and model in the Add Equipment screen.")
    public void verifyAddEquipmentMandatoryFieldsTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        //Add equipment
        homeScreen.clickSerialSearch();
        searchResultScreen.enterSearchText();
       // Assert.assertTrue(searchResultScreen.isSerialNumberUnavailable(), "The entered serial number is already registered");
        searchResultScreen.selectAddEquipmentRadioButton();
        scrollToLastElement();
        addEquipmentScreen.clickAddEquipmentButton();
        Assert.assertEquals(addEquipmentScreen.getCustomerWarningMessage(),"Please select a valid Customer");
        addEquipmentScreen.clickOkButton();
         scrollTillTopOfScreen();
        addEquipmentScreen.enterCustomerName(customerConfiguration.getCustomerNameEquipment());
        scrollTillEndOfScreen();
        addEquipmentScreen.clickAddEquipmentButton();
        Assert.assertEquals(addEquipmentScreen.getModelWarningMessage(),"Please select a valid Model");
        addEquipmentScreen.clickOkButton();
        scrollTillTopOfScreen();
        addEquipmentScreen.enterModelName(customerConfiguration.getModelName(), customerConfiguration.getModelOption());
        waitFor(4000);
        scrollTillEndOfScreen();
        addEquipmentScreen.clickAddEquipmentButton();
        waitFor(8000);

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
      quitDriver();
    }
}

