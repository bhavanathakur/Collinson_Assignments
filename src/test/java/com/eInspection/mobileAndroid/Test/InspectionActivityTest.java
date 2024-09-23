package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class InspectionActivityTest extends BaseScreen {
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
    InspectionSelectFormScreen inspectionSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;

    public InspectionActivityTest() {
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
        defaultFormScreen = new DefaultFormScreen();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
    }

    //retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC10:-Verify Inspection Activity Test")
    public void verifyInspectionActivityTest() throws Exception {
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
        actionScreen.clickInspectionTab();
      //  inspectionSelectFormScreen.clickInspectionTab();
        waitFor(2000);
        inspectionSelectFormScreen.searchInspectionDefaultForm("Inspection_Default");
        inspectionSelectFormScreen.clickInspectionDefaultForm();
        inspectionSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultFormScreen.clickCameraIcon();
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
        waitFor(4000);
        defaultFormScreen.clickSignatureTab();

        defaultFormScreen.performSign();
        defaultFormScreen.enterDriverName("DriverName");
        defaultFormScreen.performSign();
        defaultFormScreen.clickCustomerName();
        defaultFormScreen.performSign();
        defaultFormScreen.enterCustomerName("CustomerName");
        defaultFormScreen.performSign();
        defaultFormScreen.clickYardName();
        defaultFormScreen.performSign();
        defaultFormScreen.enterYardName("YardName");
        defaultFormScreen.performSign();
        defaultFormScreen.clickSubmitSignatureButton();
        waitFor(8000);
        Assert.assertEquals(defaultFormScreen.getActivitySuccessPopUp(),"Activity form submitted!");
        waitFor(8000);
        defaultFormScreen.clickOkButton();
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
