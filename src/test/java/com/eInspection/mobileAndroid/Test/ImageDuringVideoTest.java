package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;

import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

@Listeners(ExtentReportListener.class)
public class ImageDuringVideoTest extends  BaseScreen {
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
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    DocumentManagementScreen documentManagementScreen;

    public ImageDuringVideoTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
      //  setupCredentials();
        initialization(method);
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
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        documentManagementScreen=new DocumentManagementScreen();
    }


    @Test(priority = 0, description = "Validate Image Capture During Video Recording")
    public void verifyImageDuringVideoRecording() throws Exception {
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate Image Capture During Video Recording");

        settingsStartScreen.appSetting();
     //   loginScreen.performLogin(CredentialManager.USERNAME,CredentialManager.PASSWORD);
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000065");
        searchResultScreen.clickSearchedUnitNumber("EQ0000065");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        getDriver().hideKeyboard();
        checkinSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        defaultFormScreen.clickCameraIcon();
        attachMediaScreen.clickVideoTab();
        waitFor(3000);
        attachMediaScreen.clickCameraOption();
       // settingsStartScreen.clickAllowNotification();
      //  settingsStartScreen.clickAllowNotification();
        waitFor(7000);
        attachMediaScreen.clickCaptureVideoIcon();
        attachMediaScreen.clickCaptureImageIcon();
        attachMediaScreen.clickCaptureVideoIcon();
        attachMediaScreen.clickImageTab();
        attachMediaScreen.clickFirstGeneralPhoto();
        assertTrue(documentManagementScreen.isPencilIconDisplayed(),"Captured Image Title is present!!",
                "Captured Image is failed to load");

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }

}
