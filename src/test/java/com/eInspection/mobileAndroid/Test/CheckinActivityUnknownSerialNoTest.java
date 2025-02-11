package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(ExtentReportListener.class)
public class CheckinActivityUnknownSerialNoTest extends BaseScreen {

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
    LogDescription.CheckInActivityUnknownSerialNo checkInActivityUnknownSerialNo;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;


    public CheckinActivityUnknownSerialNoTest() {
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
        loginTestLogs = new LogDescription().new LoginTestLogs();
        checkInActivityUnknownSerialNo = new LogDescription().new CheckInActivityUnknownSerialNo();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
    }

    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC:-Verify Checkin Activity with unknown serial number test")
    public void verifyCheckinActivityUnknownSerialNoTest() throws Exception {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        String randomSerialNo = getRandomString();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(8000);

            homeScreen.clickSerialSearch();
            searchResultScreen.enterSerialSearchText(randomSerialNo);
            waitFor(3000);
            searchResultScreen.selectCriteria();
            waitFor(2000);
            searchResultScreen.enterManufacturerName(customerConfiguration.getManufacturerName());
            waitFor(5000);
            searchResultScreen.selectFirstManufacturerEntry();
            waitFor(5000);

            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            waitFor(3000);
            checkinSelectFormScreen.clickCheckinDefaultForm();
            driver.hideKeyboard();
            waitFor(3000);
            checkinSelectFormScreen.clickStartNewDialog();
            waitFor(5000);
//            Click header
            checkinSelectFormScreen.clickHeaderTab();
            waitFor(7000);

//            Scroll to make and check make
            scrollToTextPartialMatch("Make");
            System.out.println("Make is :" + checkinSelectFormScreen.getMakeText());
            softAssert.assertEquals(customerConfiguration.getManufacturerName(), checkinSelectFormScreen.getMakeText(), checkInActivityUnknownSerialNo.CHECKIN_ACTIVITY_MANUFACTURER_PASS);
//            Scroll to S/N and validate
            scrollToTextPartialMatch("S/N");
            System.out.println("Serial is :" + checkinSelectFormScreen.getSerialNoText());
            assertion(checkinSelectFormScreen.getSerialNoText(), randomSerialNo, checkInActivityUnknownSerialNo.CHECKIN_ACTIVITY_UNKNOWN_SERIAL_NO_PASS, checkInActivityUnknownSerialNo.CHECKIN_ACTIVITY_UNKNOWN_SERIAL_NO_FAIL);
            waitFor(3000);
            scrollToTextPartialMatch("Header");
            checkinSelectFormScreen.clickHeaderTab();
            waitFor(2000);

            waitFor(5000);
            defaultFormScreen.clickCameraIcon();
            waitFor(5000);
            attachMediaScreen.clickImageTab();
            waitFor(5000);
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickDoneButton();

            driver.pressKey(new KeyEvent(AndroidKey.BACK));

            waitFor(5000);
            defaultFormScreen.clickSignatureTab();
            waitFor(30000);
            defaultFormScreen.performActivitySignature();
            waitFor(30000);
            defaultFormScreen.clickOkButton();
            Thread.sleep(5000);


        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
