package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
@Listeners(ExtentReportListener.class)
public class ValidateShowRentalUnitDetailsFlagTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    DefaultFormScreen defaultFormScreen;
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.CheckOutActivityTestLogs checkOutActivityTestLogs;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    RentalActivityMethods rentalActivityMethods;

    public ValidateShowRentalUnitDetailsFlagTest() {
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
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        checkOutActivityTestLogs = new LogDescription().new CheckOutActivityTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        rentalActivityMethods = new RentalActivityMethods();
    }

    @Test(description = "TC22:-Verify Show Rental Unit Details Test")
    public void verifyShowRentalUnitDetailsTest() throws Exception {

        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);

        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getRentalUnitNumberShowRentalUnit());
        waitFor(6000);
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getRentalUnitNumberShowRentalUnit());

        if(customerConfiguration.getShowRentalUnitDetailsStatus().equals("ON")){
            addLog(Status.INFO,"Show rental unit is ON");
        softAssertion(String.valueOf(equipmentDetailScreen.isRentalContractDisplayed()),"true","Rental Contract is displayed, Passed","Rental Contract is not displayed, Fail",softAssert);
        softAssertion(String.valueOf(equipmentDetailScreen.isRentalLineStatusDisplayed()),"true","Rental Line Status is displayed, Passed","Rental Line Status is not displayed, Fail",softAssert);
        }else{
            addLog(Status.INFO,"Show rental unit is OFF");
            softAssertion(String.valueOf(equipmentDetailScreen.isRentalContractDisplayed()),"false","Rental Contract is not displayed, Passed","Rental Contract is displayed, Fail",softAssert);
            softAssertion(String.valueOf(equipmentDetailScreen.isRentalLineStatusDisplayed()),"false","Rental Line Status is not displayed, Passed","Rental Line Status is displayed, Fail",softAssert);
        }

        softAssert.assertAll();

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }














}
