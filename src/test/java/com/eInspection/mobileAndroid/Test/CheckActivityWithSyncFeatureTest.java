package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

@Listeners(ExtentReportListener.class)
public class CheckActivityWithSyncFeatureTest extends BaseScreen {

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

    public CheckActivityWithSyncFeatureTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
        //setupCredentials();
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

    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "Validate the sync media before submitting the transaction")
    public void verifyCheckActivityWithSyncFeatureTest() throws Exception {

        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate the sync media before submitting the transaction");

        customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();
            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            // homeScreen.clickHamburgerMenu();
            waitFor(10000);
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            searchResultScreen.enterUnitSearchText("EQ0000065");
            searchResultScreen.clickSearchedUnitNumber("EQ0000065");
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            getDriver().hideKeyboard();
            checkinSelectFormScreen.clickStartNewDialog();
            defaultFormScreen.clickCameraIcon();
            attachMediaScreen.clickImageTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            waitFor(3000);
            attachMediaScreen.longPressSelectedFile();
            attachMediaScreen.syncButton();
            waitFor(10000);
        waitFor(6000);
        Assert.assertTrue(attachMediaScreen.verifySyncedIcon());
        waitFor(3000);

        }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");
    }


}
