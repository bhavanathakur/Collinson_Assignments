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
public class ValidatePurposeDropdownAndManualRentReadyTest extends BaseScreen {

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

    public ValidatePurposeDropdownAndManualRentReadyTest() {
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


    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC21:-Verify Purpose dropdown for Random Unit and Check Manual ready Test")
    public void verifyPurposeDropdownAndManualRentReadyForRandomUnitTest() throws Exception {

        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);

        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        waitFor(6000);
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());

        equipmentDetailScreen.clickActionButton();

        //Check-in activity
        addLog(Status.INFO, "Starting Check-in activity");
        actionScreen.clickCheckinTab();
        waitFor(8000);
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        driver.hideKeyboard();
        waitFor(3000);
        checkinSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultFormScreen.clickHeaderTab();
        defaultFormScreen.clickPurposeDropdown();

        softAssertion(defaultFormScreen.getDemoRentalDropdownText(), prop.getProperty("demo_rental_dropdown"), "Passed, Demo/Rental dropdown text match", "Demo/Rental dropdown text mismatch.", softAssert);
        softAssertion(defaultFormScreen.getSoldDropdownText(), prop.getProperty("sold_dropdown"), "Passed, Sold dropdown text match", "Sold dropdown text mismatch.", softAssert);
        softAssertion(defaultFormScreen.getPurchaseTradeDropdownText(), prop.getProperty("purchase_dropdown"), "Passed, Purchase/Trade dropdown text match", "Purchase/Trade dropdown text mismatch.", softAssert);
        softAssertion(defaultFormScreen.getTransferDropdownText(), prop.getProperty("transfer_dropdown"), "Passed, Transfer dropdown text match", "Transfer dropdown text mismatch.", softAssert);
        softAssertion(defaultFormScreen.getOtherDropdownText(), prop.getProperty("other_dropdown"), "Passed, Other dropdown text match", "Other dropdown text mismatch.", softAssert);

        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(3000);

        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        waitFor(10000);

        defaultFormScreen.clickYesOnSOAlreadyGenerated();

        defaultFormScreen.clickOkButton();
        Thread.sleep(7000);
        equipmentHistoryScreen.clickBackBtn();
        waitFor(8000);

        if ((customerConfiguration.rentReadyToggle()).equals("ON")) {
            if (equipmentDetailScreen.checkRentReadyToggleIsEnabled()) {
                System.out.println("Rent ready toggle is enabled");
                softAssertion(String.valueOf(equipmentDetailScreen.checkRentReadyToggleIsEnabled()), "true", "Passed, Rent ready toggle is enabled", "Failed, Rent ready toggle is not Enabled", softAssert);
                addLog(Status.PASS, "Rent ready toggle is enabled");
                waitFor(3000);

                //Click toggle and verify ON
            }
        } else if ((customerConfiguration.rentReadyToggle()).equals("OFF")) {
            //rent ready toggle is not displayed
            addLog(Status.PASS, "Rent ready toggle is OFF");
            softAssertion(String.valueOf(!equipmentDetailScreen.isRentReadyToggleDisplayed()),"true","Rent Ready toggle is not displayed","Rent Ready toggle is displayed, Failed",softAssert);
        }else{
            addLog(Status.INFO,"Invalid option selected from sheet");
        }

        equipmentDetailScreen.clickActionButton();

        //      Check out activity
        addLog(Status.INFO, "Starting Check-out activity");
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            actionScreen.clickCheckoutTab();
            waitFor(2000);
            checkoutSelectFormScreen.searchCheckoutDefaultForm(prop.getProperty("checkout_form"));
            checkoutSelectFormScreen.clickCheckoutDefaultForm();
            checkoutSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            defaultFormScreen.clickHeaderTab();
            defaultFormScreen.clickPurposeDropdown();

            softAssertion(defaultFormScreen.getDemoRentalDropdownText(), prop.getProperty("demo_rental_dropdown"), "Passed, Demo/Rental dropdown text match", "Demo/Rental dropdown text mismatch.", softAssert);
            softAssertion(defaultFormScreen.getSoldDropdownText(), prop.getProperty("sold_dropdown"), "Passed, Sold dropdown text match", "Sold dropdown text mismatch.", softAssert);
            softAssertion(defaultFormScreen.getPurchaseTradeDropdownText(), prop.getProperty("purchase_dropdown"), "Passed, Purchase/Trade dropdown text match", "Purchase/Trade dropdown text mismatch.", softAssert);
            softAssertion(defaultFormScreen.getTransferDropdownText(), prop.getProperty("transfer_dropdown"), "Passed, Transfer dropdown text match", "Transfer dropdown text mismatch.", softAssert);
            softAssertion(defaultFormScreen.getOtherDropdownText(), prop.getProperty("other_dropdown"), "Passed, Other dropdown text match", "Other dropdown text mismatch.", softAssert);

            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);

            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            waitFor(10000);

            defaultFormScreen.clickYesOnSOAlreadyGenerated();

            defaultFormScreen.clickOkButton();
            Thread.sleep(7000);
            equipmentHistoryScreen.clickBackBtn();
            waitFor(8000);

            if ((customerConfiguration.rentReadyToggle()).equals("ON")) {
                if (equipmentDetailScreen.checkRentReadyToggleIsDisabled()) {
                    System.out.println("Rent ready toggle is disabled");
                    softAssertion(String.valueOf(equipmentDetailScreen.checkRentReadyToggleIsDisabled()), "true", "Rent ready toggle is disabled, as expected", "Failed Toggle is not Disabled, after Checkout", softAssert);
                    addLog(Status.PASS, "Rent ready toggle is disabled");
                }
            } else if ((customerConfiguration.rentReadyToggle()).equals("OFF")) {
                //rent ready toggle is not displayed
                addLog(Status.PASS, "Rent ready toggle is OFF");
                softAssertion(String.valueOf(!equipmentDetailScreen.isRentReadyToggleDisplayed()),"true","Rent Ready toggle is not displayed","Rent Ready toggle is displayed, Failed",softAssert);
            }else{
                addLog(Status.INFO,"Invalid option selected from sheet");
            }

        }
        softAssert.assertAll();

    }

    @Test(priority = 1, description = "TC22:-Verify Purpose dropdown for Rental Unit")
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

//      Check out activity

        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            if (initialRentalLineStatus.equals("Linked To Delivery")) {
                addLog(Status.INFO, "Starting Check-out activity");
                equipmentDetailScreen.clickActionButton();
                actionScreen.clickCheckoutTab();
                waitFor(2000);
                checkoutSelectFormScreen.searchCheckoutDefaultForm(prop.getProperty("checkout_form"));
                checkoutSelectFormScreen.clickCheckoutDefaultForm();
                checkoutSelectFormScreen.clickStartNewDialog();
                waitFor(2000);

                defaultFormScreen.clickHeaderTab();
                waitFor(2000);
                softAssertion(defaultFormScreen.getPurposeDropdownRentalValue(), prop.getProperty("demo_rental_dropdown"), "Purpose value is matched as expected", "Failed to match purpose value for rental", softAssert);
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

            } else {
                addLog(Status.INFO, "Checkout activity is not performed");
            }

            scrollToLastElement();
            String updatedRentalLineStatus = equipmentDetailScreen.getOwnershipStatus();
            System.out.println("Rental line status : " + updatedRentalLineStatus);
            scrollGesture("Model");

            if (updatedRentalLineStatus.equals("Delivery")) {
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

                defaultFormScreen.clickHeaderTab();
                softAssertion(defaultFormScreen.getPurposeDropdownRentalValue(), prop.getProperty("demo_rental_dropdown"), "Purpose value is matched as expected", "Failed to match purpose value for rental", softAssert);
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
            } else {
                addLog(Status.INFO, "CheckIn activity is not performed");
            }

            softAssert.assertAll();
        }

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}


