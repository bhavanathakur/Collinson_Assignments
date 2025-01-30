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


    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC21:-Verify Purpose dropdown for Random Unit Test")
    public void verifyPurposeDropdownRandomUnitTest() throws Exception {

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

            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);

            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(5000);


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

            softAssert.assertAll();
        }

    }

    @Test(priority = 1, description = "TC22:-Verify Purpose dropdown for Rental Unit, Check Manual ready and Update Rental Line Status Test")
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


        if ((customerConfiguration.rentReadyToggle()).equals("ON")) {

            if (equipmentDetailScreen.checkRentReadyToggle()) {
                System.out.println("Rent ready toggle is present");
                softAssertion(String.valueOf(equipmentDetailScreen.checkAutoRentReadyToggle()), "true", "Rent ready toggle is present", "Rent ready toggle is not present", softAssert);
            }
        } else {
            addLog(Status.INFO, "Auto rent ready toggle is OFF");
        }

        scrollToLastElement();
        String initialRentalLineStatus = equipmentDetailScreen.getOwnershipStatus();
        System.out.println("Rental line status : " + initialRentalLineStatus);
        scrollGesture("Model");
        equipmentDetailScreen.clickActionButton();

//      Check out activity

        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            addLog(Status.INFO, "Starting Check-out activity");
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

            defaultFormScreen.clickCameraIcon();
            waitFor(2000);
            attachMediaScreen.clickImageTab();
            waitFor(2000);
            attachMediaScreen.clickGalleryIcon();
            waitFor(5000);
            attachMediaScreen.selectFile();
            waitFor(2000);
            attachMediaScreen.clickDoneButton();
            waitFor(2000);
            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            waitFor(5000);
            attachMediaScreen.selectFile();
            waitFor(2000);
            attachMediaScreen.clickDoneButton();
            waitFor(2000);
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
            }

            if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
                scrollToLastElement();
                softAssertion(equipmentDetailScreen.getOwnershipStatus(), initialRentalLineStatus, "Status is not updated, as expected", "Status is updated", softAssert);
                System.out.println("Rental line status After Checkout : " + equipmentDetailScreen.getOwnershipStatus());
                scrollGesture("Model");
            }

            equipmentDetailScreen.clickActionButton();

            //       Check-in activity
            addLog(Status.INFO, "Starting Check-in activity");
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

            defaultFormScreen.clickCameraIcon();
            waitFor(3000);
            attachMediaScreen.clickImageTab();
            waitFor(4000);
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            waitFor(2000);
            attachMediaScreen.clickDoneButton();
            waitFor(2000);
            attachMediaScreen.clickVideoTab();
            waitFor(2000);
            attachMediaScreen.clickGalleryIcon();
            waitFor(2000);
            attachMediaScreen.selectFile();
            waitFor(2000);
            attachMediaScreen.clickDoneButton();
            waitFor(2000);
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);
            defaultFormScreen.clickSignatureTab();
            waitFor(2000);
            defaultFormScreen.performActivitySignature();
            waitFor(5000);
            defaultFormScreen.clickOkButton();
            Thread.sleep(15000);
            equipmentHistoryScreen.clickBackBtn();
            if ((customerConfiguration.rentReadyToggle()).equals("ON")) {
                if (equipmentDetailScreen.checkRentReadyToggleIsEnabled()) {
                    System.out.println("Rent ready toggle is enabled");
                    softAssertion(String.valueOf(equipmentDetailScreen.checkRentReadyToggleIsEnabled()), "true", "Passed, Rent ready toggle is enabled", "Failed, Rent ready toggle is not Enabled", softAssert);
                    addLog(Status.PASS, "Rent ready toggle is enabled");
                }
            }

            if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
                scrollToLastElement();
                softAssertion(equipmentDetailScreen.getOwnershipStatus(), initialRentalLineStatus, "Passed Rental Line Status is not updated, as expected", "Failed, Rental Line Status is updated", softAssert);
                System.out.println("Rental line status After CheckIn : " + equipmentDetailScreen.getOwnershipStatus());
                scrollGesture("Model");

            }
            softAssert.assertAll();
        }

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
//        driver.quit();
//        appiumService.stop();
    }
}


