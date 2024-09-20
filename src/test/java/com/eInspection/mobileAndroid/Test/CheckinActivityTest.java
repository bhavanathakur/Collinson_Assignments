package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.BaseScreen;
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
import org.testng.asserts.SoftAssert;

import java.nio.channels.Channels;

@Listeners(ExtentReportListener.class)
public class CheckinActivityTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    DefaultCheckinFormScreen defaultCheckinFormScreen;
    LogDescription.AddEquipmentTestLogs addEquipmentTestLogs;
    LogDescription.LoginTestLogs loginTestLogs;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;

    public CheckinActivityTest() {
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
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultCheckinFormScreen = new DefaultCheckinFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
    }

    //retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC07:-Verify Checkin Activity Test")
    public void verifyCheckinActivityTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
       // softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);
       // softAssert.assertEquals(homeScreen.getScreenTitle(), prop.getProperty("verify_home"));
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);

        //CheckinActivity
        homeScreen.clickUnitSearch();
        homeScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        homeScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.clickCheckinTab();
        waitFor(2000);
        checkinSelectFormScreen.searchCheckinDefaultForm("Checkin_Default");
        checkinSelectFormScreen.clickCheckinDefaultForm();
        checkinSelectFormScreen.clickStartNewDialog();
        defaultCheckinFormScreen.clickCameraIcon();
        attachMediaScreen.clickImageTab();
        attachMediaScreen.clickGalleryIcon();
        attachMediaScreen.selectFile();
        attachMediaScreen.clickDoneButton();


        attachMediaScreen.clickVideoTab();
        attachMediaScreen.clickGalleryIcon();
        attachMediaScreen.selectFile();
        attachMediaScreen.clickDoneButton();
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(3000);
        defaultCheckinFormScreen.clickSignatureTab();

        defaultCheckinFormScreen.performSign();
        defaultCheckinFormScreen.enterDriverName("DriverName");
        defaultCheckinFormScreen.performSign();
        defaultCheckinFormScreen.clickCustomerName();
        defaultCheckinFormScreen.performSign();
        defaultCheckinFormScreen.enterCustomerName("CustomerName");
        defaultCheckinFormScreen.performSign();
        defaultCheckinFormScreen.clickYardName();
        defaultCheckinFormScreen.performSign();
        defaultCheckinFormScreen.enterYardName("YardName");
        defaultCheckinFormScreen.performSign();
        defaultCheckinFormScreen.clickSubmitSignatureButton();
        waitFor(5000);
        defaultCheckinFormScreen.clickSubmitFormButton();
        waitFor(5000);
        //assertion
        Assert.assertEquals(defaultCheckinFormScreen.getActivitySuccessPopUp(),"Activity form submitted!");
        defaultCheckinFormScreen.clickOkButton();
        //test











    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
