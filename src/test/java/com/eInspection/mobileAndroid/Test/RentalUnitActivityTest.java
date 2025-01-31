package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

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
        System.out.println("Rental line status : " + equipmentDetailScreen.getOwnershipStatus());
        scrollGesture("Model");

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
            waitFor(5000);
            defaultFormScreen.clickOkButton();
            Thread.sleep(5000);
            equipmentHistoryScreen.clickBackBtn();
            scrollToLastElement();
            assertion(equipmentDetailScreen.getOwnershipStatus(), "Delivered", "Status changed successfully from Linked to delivery to delivered", "Status not changed");
            System.out.println("Rental line status : " + equipmentDetailScreen.getOwnershipStatus());
            scrollGesture("Model");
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

            defaultFormScreen.clickCameraIcon();
            waitFor(2000);
            attachMediaScreen.clickImageTab();
            waitFor(2000);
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
            Thread.sleep(5000);
            equipmentHistoryScreen.clickBackBtn();
            scrollToLastElement();
            System.out.println("Rental line status : " + equipmentDetailScreen.getOwnershipStatus());
            assertion(equipmentDetailScreen.getOwnershipStatus(), "Own Stock", "Status changed successfully from delivered to on stock", "Status not changed");
            waitFor(4000);


        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
