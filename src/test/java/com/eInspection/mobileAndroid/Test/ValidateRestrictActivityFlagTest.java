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
public class ValidateRestrictActivityFlagTest extends BaseScreen {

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
    RestrictActivityMethods restrictActivityMethods;

    public ValidateRestrictActivityFlagTest() {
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
        restrictActivityMethods = new RestrictActivityMethods();
    }


    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC21:-Verify Restrict Activity Flag Test")
    public void verifyRestrictActivityTest() throws Exception {

        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(10000);

        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getLinkedIdUnitNumber());
        waitFor(6000);
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getLinkedIdUnitNumber());
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {


            if (customerConfiguration.getRestrictActivityStatus().equals("Both")) {

                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();

                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);

                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();

            } else if (customerConfiguration.getRestrictActivityStatus().equals("Checkin")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);

                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(),"Select All","Pass","Fail",softAssert);

            } else if (customerConfiguration.getRestrictActivityStatus().equals("Checkout")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(),"Select All","Pass","Fail",softAssert);
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);

                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();

            } else if (customerConfiguration.getRestrictActivityStatus().equals("None")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(),"Select All","Pass","Fail",softAssert);
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                driver.pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(3000);
                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(),"Select All","Pass","Fail",softAssert);

            } else {
                System.out.println("Invalid value from dropdown");
            }


            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);

        }
        softAssert.assertAll();

    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }


}
