package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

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
    SearchResultScreen searchResultScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    RentalActivityMethods rentalActivityMethods;

    public ValidateShowRentalUnitDetailsFlagTest() {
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
        equipmentDetailScreen = new EquipmentDetailScreen();
        searchResultScreen = new SearchResultScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        rentalActivityMethods = new RentalActivityMethods();
    }

    @Test(description = "TC20:-Verify Show Rental Unit Details Test")
    public void verifyShowRentalUnitDetailsTest() throws Exception {
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getRentalUnitNumberShowRentalUnit());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getRentalUnitNumberShowRentalUnit());
        if (customerConfiguration.getShowRentalUnitDetailsStatus().equals("ON")) {
            addLog(Status.INFO, "Show rental unit is ON");
            softAssertion(String.valueOf(equipmentDetailScreen.isRentalContractDisplayed()), "true", "Rental Contract is displayed, Passed", "Rental Contract is not displayed, Fail", softAssert);
            softAssertion(String.valueOf(equipmentDetailScreen.isRentalLineStatusDisplayed()), "true", "Rental Line Status is displayed, Passed", "Rental Line Status is not displayed, Fail", softAssert);
        } else {
            addLog(Status.INFO, "Show rental unit is OFF");
            softAssertion(String.valueOf(equipmentDetailScreen.isRentalContractDisplayed()), "false", "Rental Contract is not displayed, Passed", "Rental Contract is displayed, Fail", softAssert);
            softAssertion(String.valueOf(equipmentDetailScreen.isRentalLineStatusDisplayed()), "false", "Rental Line Status is not displayed, Passed", "Rental Line Status is displayed, Fail", softAssert);
        }
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
      quitDriver();
        appiumService.stop();
    }
}
