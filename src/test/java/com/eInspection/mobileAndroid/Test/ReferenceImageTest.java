package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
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
public class ReferenceImageTest extends BaseScreen
{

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

    public ReferenceImageTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
//        setupCredentials();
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
    }

    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Validate the Reference Image")
    public void verifyReferenceImageTest() throws Exception
    {
        addLog(Status.INFO, checkinActivityTestLogs.VERIFY_CHECKIN_ACTIVITY_TEST_START);
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate the Reference Image");

        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            // homeScreen.clickHamburgerMenu();
            waitFor(10000);
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();
            waitFor(3000);
            checkinSelectFormScreen.searchCheckinDefaultForm("Trailer BIT & Federal Monthly Inspection_2 Column");
//            checkinSelectFormScreen.clickTrailerBIT();
//            waitFor(7000);
//            checkinSelectFormScreen.clickStartNewDialog();
//            waitFor(2000);
//            checkinSelectFormScreen.clickInspectionItem();
//            checkinSelectFormScreen.clickReferenceImage();
//            String value=checkinSelectFormScreen.getReferenceImageTitle();
//            System.out.println(value);
//            assertion("Reference Image","Reference Image","Pass! Reference Image is shown",
//                    "Failed to view image");
//            waitFor(6000);
//            defaultFormScreen.clickCloseButton();
//            defaultFormScreen.clickCameraIcon();
//            waitFor(6000);
//            attachMediaScreen.clickGalleryIcon();
//            waitFor(6000);
//            attachMediaScreen.clickAllowFullAccess();
//            attachMediaScreen.selectFirstImage();
//            attachMediaScreen.clickDoneButton();
//            attachMediaScreen.clickVideoTab();
//            attachMediaScreen.clickGalleryIcon();
//            attachMediaScreen.selectCamera();
//            attachMediaScreen.selectVideo();
//            attachMediaScreen.clickDoneButton();
//            attachMediaScreen.clickBackButton();
            defaultFormScreen.clickSubmitFormButton();
            waitFor(10000);
            defaultFormScreen.clickOkButton();

            Thread.sleep(40000);
            //    Assert.assertEquals(equipmentHistoryScreen.getEquipmentHistoryTitle(),prop.getProperty("equipment_history"));
            equipmentHistoryScreen.clickFirstRecordMenu();
            Thread.sleep(8000);
            equipmentHistoryScreen.clickDownloadPdf();
        //    assertTrue(equipmentHistoryScreen.clickPdfDocShareIcon(),"PDF is opened successfully","PDF is  failed to open");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");
    }

}