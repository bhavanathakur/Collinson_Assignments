package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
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
public class ManualRentReadyTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.AutoUpdateRentReady autoUpdateRentReady;
    SearchResultScreen searchResultScreen;
    ActionScreen actionScreen;
    CheckinSelectFormScreen checkinSelectFormScreen;
    DefaultFormScreen defaultFormScreen;
    AttachMediaScreen attachMediaScreen;
    InspectionSelectFormScreen inspectionSelectFormScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;

    public ManualRentReadyTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
     //   setupCredentials();
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        loginScreen = new LoginScreen();
        settingsStartScreen = new SettingsStartScreen();
        homeScreen = new HomeScreen();
        searchResultScreen = new SearchResultScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        defaultFormScreen = new DefaultFormScreen();
        inspectionSelectFormScreen = new InspectionSelectFormScreen();
        autoUpdateRentReady = new LogDescription().new AutoUpdateRentReady();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        equipmentHistoryScreen=new EquipmentHistoryScreen();
        checkoutSelectFormScreen=new CheckoutSelectFormScreen();

    }


    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Validate Manual Rent ready ")
    public void verifyManualRentReadyTest() throws Exception {
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate Manual Rent ready");

        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
        if (equipmentDetailScreen.checkAutoRentReadyToggle()) {
            System.out.println("rent ready toggle is present");
            SoftAssert softAssert=new SoftAssert();
            softAssert.assertTrue(equipmentDetailScreen.checkAutoRentReadyToggle(), autoUpdateRentReady.RENT_READY_TOGGLE_PRESENT_SUCCESS);
            System.out.println("Performing Checkin activity");
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();
            waitFor(3000);
            checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
            checkinSelectFormScreen.clickCheckinDefaultForm();
            waitFor(7000);
            checkinSelectFormScreen.clickStartNewDialog();
            waitFor(2000);
            defaultFormScreen.clickCameraIcon();
            waitFor(6000);
            attachMediaScreen.uploadImageAndVideo();
            waitFor(3000);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(2000);
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            Thread.sleep(40000);
            defaultFormScreen.clickOkButton();
            waitFor(10000);
            equipmentHistoryScreen.clickBackBtn();
            waitFor(3000);
            System.out.println( "value:" + equipmentDetailScreen.getRentReadyValue());
            if(equipmentDetailScreen.getRentReadyValue().equals("Off"))
            {
                equipmentDetailScreen.switchRentReady();
                waitFor(8000);
//                System.out.println("value of: "+equipmentDetailScreen.getRentReadyStatus());
//                Assert.assertEquals(equipmentDetailScreen.getRentReadyStatus(), "On", "Rent Ready toggle should be ON");
//                equipmentDetailScreen.clickActionButton();
//                actionScreen.clickCheckoutTab();
//                waitFor(2000);
//                checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckoutFormName());
//                checkoutSelectFormScreen.clickCheckoutDefaultProximaForm();
//                checkinSelectFormScreen.clickStartNewDialog();
//                waitFor(8000);
//                defaultFormScreen.clickCameraIcon();
//                waitFor(6000);
//                attachMediaScreen.clickGalleryIcon();
//                waitFor(6000);
//                attachMediaScreen.clickAllowFullAccess();
//                attachMediaScreen.selectFirstImage();
//                attachMediaScreen.clickDoneButton();
//                attachMediaScreen.clickVideoTab();
//                attachMediaScreen.clickGalleryIcon();
//                attachMediaScreen.selectCamera();
//                attachMediaScreen.selectVideo();
//                attachMediaScreen.clickDoneButton();
//                attachMediaScreen.clickBackButton();
//                waitFor(3000);
//                checkoutSelectFormScreen.clickSignature();
                waitFor(40000);
                defaultFormScreen.performActivitySignature();
                defaultFormScreen.clickOkButton();
                waitFor(10000);
                equipmentHistoryScreen.clickBackBtn();
                waitFor(3000);
//               assertFalse(equipmentDetailScreen.isRentReadyOn(),"Rent ready toggle should be automatically false",
//                        "Rent ready toggle is not automatically off");
            }
            else{
                System.out.println("toggle is on");
            }
        } else {
            System.out.println("Rent ready toggle is not present!");
            addLog(Status.INFO, "rent ready toggle is not present.");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");
    }

}
