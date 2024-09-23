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
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;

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
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
    }

//retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC07:-Verify Checkin Activity Test")
    public void verifyCheckinActivityTest() throws Exception {
        addLog(Status.INFO, addEquipmentTestLogs.VERIFY_ADD_EQUIPMENT_TEST_START);
        customerConfiguration.setSerialNumber();
        customerConfiguration.setCustomerUnitNumber();

        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);
        //assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);

        //CheckinActivity
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.clickCheckinTab();
        waitFor(2000);
        checkinSelectFormScreen.searchCheckinDefaultForm("Checkin_Default");
        checkinSelectFormScreen.clickCheckinDefaultForm();
        checkinSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultCheckinFormScreen.clickCameraIcon();
        waitFor(2000);
        attachMediaScreen.clickImageTab();
        waitFor(2000);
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
        waitFor(8000);
        Assert.assertEquals(defaultCheckinFormScreen.getActivitySuccessPopUp(),"Activity form submitted!");
        waitFor(8000);
        defaultCheckinFormScreen.clickOkButton();
        Thread.sleep(7000);
        Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(),"Equipment History");
        equipmentHistoryScreen.clickFirstRecordMenu();
        Thread.sleep(40000);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(15000);
        equipmentHistoryScreen.clickFirstRecordMenu();
        Thread.sleep(20000);
        equipmentHistoryScreen.clickDownloadPdf();
        waitFor(7000);
        Assert.assertTrue(equipmentHistoryScreen.getPdfDocTitle(),"Pdf Document is opened");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
