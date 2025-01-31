package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


@Listeners(ExtentReportListener.class)
public class ValidateUpdateRentalContractLineStatusTest extends BaseScreen {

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

    public ValidateUpdateRentalContractLineStatusTest() {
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
    }

    @Test(description = "TC22:-Verify Update Rental Line Status Test")
    public void verifyPurposeDropdownRentalUnitTest() throws Exception {

        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);

        homeScreen.clickUnitSearch();

        searchResultScreen.enterUnitSearchText(customerConfiguration.getRentalUnitNumberPurposeValue());
        waitFor(6000);
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getRentalUnitNumberPurposeValue());


        scrollToLastElement();
        String initialRentalLineStatus = equipmentDetailScreen.getOwnershipStatus();
        System.out.println("Rental line status : " + initialRentalLineStatus);
        scrollGesture("Model");



        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {

            if(initialRentalLineStatus.equals("Linked To Delivery")) {
                //      Check out activity
                addLog(Status.INFO, "Starting Check-out activity");
                equipmentDetailScreen.clickActionButton();
                actionScreen.clickCheckoutTab();
                waitFor(2000);
                checkoutSelectFormScreen.searchCheckoutDefaultForm(prop.getProperty("checkout_form"));
                checkoutSelectFormScreen.clickCheckoutDefaultForm();
                checkoutSelectFormScreen.clickStartNewDialog();

                waitFor(3000);
                defaultFormScreen.clickSignatureTab();
                defaultFormScreen.performActivitySignature();
                waitFor(10000);

                defaultFormScreen.clickYesOnSOAlreadyGenerated();
                defaultFormScreen.clickOkButton();
                Thread.sleep(7000);
                equipmentHistoryScreen.clickBackBtn();
                waitFor(8000);


                if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
                    scrollToLastElement();
                    softAssertion(equipmentDetailScreen.getOwnershipStatus(), initialRentalLineStatus, "Status is not updated, as expected", "Status is updated", softAssert);
                    System.out.println("Rental line status After Checkout : " + equipmentDetailScreen.getOwnershipStatus());
                    scrollGesture("Model");
                }
            }


            if(initialRentalLineStatus.equals("Delivery")) {
                //       Check-in activity
                addLog(Status.INFO, "Starting Check-in activity");
                equipmentDetailScreen.clickActionButton();
                actionScreen.clickCheckinTab();
                waitFor(3000);
                checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
                checkinSelectFormScreen.clickCheckinDefaultForm();
                driver.hideKeyboard();
                waitFor(3000);
                checkinSelectFormScreen.clickStartNewDialog();
                waitFor(2000);

                waitFor(5000);
                defaultFormScreen.clickSignatureTab();
                waitFor(2000);
                defaultFormScreen.performActivitySignature();
                waitFor(5000);
                defaultFormScreen.clickOkButton();
                Thread.sleep(15000);
                equipmentHistoryScreen.clickBackBtn();

                if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
                    scrollToLastElement();
                    softAssertion(equipmentDetailScreen.getOwnershipStatus(), initialRentalLineStatus, "Passed Rental Line Status is not updated, as expected", "Failed, Rental Line Status is updated", softAssert);
                    System.out.println("Rental line status After CheckIn : " + equipmentDetailScreen.getOwnershipStatus());
                    scrollGesture("Model");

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


