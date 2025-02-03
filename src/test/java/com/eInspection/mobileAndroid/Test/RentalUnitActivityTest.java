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

@Listeners(ExtentReportListener.class)
public class RentalUnitActivityTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;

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
    SoftAssert softAssert;

    public RentalUnitActivityTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization();
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();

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
        softAssert = new SoftAssert();
    }

    //    retryAnalyzer = RetryAnalyzer.class
    @Test(priority = 0, description = "TC19:-Verify Rental Unit Activity Test")
    public void verifyRentalUnitActivityTest() throws Exception {

        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);

        homeScreen.clickUnitSearch();


        searchResultScreen.enterUnitSearchText(customerConfiguration.getRentalUnitNumber());
        waitFor(6000);
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getRentalUnitNumber());


        scrollToLastElement();
        String initialRentalLineStatus = equipmentDetailScreen.getOwnershipStatus();
        System.out.println("Rental line status : " + initialRentalLineStatus);
        scrollGesture("Model");


        //      Check out activity

        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            if (initialRentalLineStatus.equals("Linked To Delivery")) {
                addLog(Status.INFO, "Starting Check-out activity");
                rentalActivityMethods.rentalCheckoutActivity();

                if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
                    scrollToLastElement();
                    softAssertion(equipmentDetailScreen.getOwnershipStatus(), "Linked To Delivery", "Rental Line Status is not updated, as expected", "Failed, Rental Line status is updated", softAssert);
                    System.out.println("Rental line status After Checkout : " + equipmentDetailScreen.getOwnershipStatus());
                    scrollGesture("Model");
                } else if ((customerConfiguration.updateRentContractLineToggle()).equals("ON")) {
                    scrollToLastElement();
                    softAssertion(equipmentDetailScreen.getOwnershipStatus(), "Delivered", "Status changed successfully from Linked to delivery to delivered", "Status not changed", softAssert);
                    System.out.println("Rental line status for Checkout when updateRentContractLineToggle is ON: " + equipmentDetailScreen.getOwnershipStatus());
                } else {
                    System.out.println("Invalid flag provided from sheet");
                }

            }


            //       Check-in activity
            scrollToLastElement();
            String updatedRentalLineStatus = equipmentDetailScreen.getOwnershipStatus();
            System.out.println("Rental line status : " + updatedRentalLineStatus);
            scrollGesture("Model");

            if (updatedRentalLineStatus.equals("Delivery")) {
                addLog(Status.INFO, "Starting Check-in activity");
                rentalActivityMethods.rentalCheckinActivity();
                if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
                    scrollToLastElement();
                    softAssertion(equipmentDetailScreen.getOwnershipStatus(), "Delivery", "Rental Line Status is not updated, as expected", "Failed, Rental Line status is updated", softAssert);
                    System.out.println("Rental line status After Checkout : " + equipmentDetailScreen.getOwnershipStatus());
                    scrollGesture("Model");
                } else if ((customerConfiguration.updateRentContractLineToggle()).equals("ON")) {
                    scrollToLastElement();
                    softAssertion(equipmentDetailScreen.getOwnershipStatus(), "Own Stock", "Status changed successfully from Linked to delivery to delivered", "Status not changed", softAssert);
                    System.out.println("Rental line status for Checkin when updateRentContractLineToggle is ON: " + equipmentDetailScreen.getOwnershipStatus());
                } else {
                    System.out.println("Invalid flag provided from sheet");
                }
            }
        }
        softAssert.assertAll();

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
