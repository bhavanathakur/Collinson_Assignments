package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Listeners(ExtentReportListener.class)
public class InprogressPushNotificationActivityTest extends BaseScreen {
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
    LogDescription.InprogressActivityTestLogs inprogressActivityTestLogs;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    InprogressActivitiesScreen inprogressActivitiesScreen;

    public InprogressPushNotificationActivityTest() {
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
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        inprogressActivitiesScreen = new InprogressActivitiesScreen();
        inprogressActivityTestLogs = new LogDescription().new InprogressActivityTestLogs();
    }


    @Test(priority = 0, description = "TC:-Verify In progress Push Notifications Activity Test")
    public void verifyInprogressPushNotificationsActivityTest() throws Exception {
        addLog(Status.INFO, inprogressActivityTestLogs.VERIFY_INPROGRESS_ACTIVITY_CONTINUE_TEST_START);
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();
            String initialActivity;
            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(10000);
            homeScreen.clickHamburgerMenu();
            waitFor(5000);
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(6000);
            homeScreen.clickHamburgerMenu();
            try {
                initialActivity = hamburgerMenuScreen.getInprogressActivityCounter();
                System.out.println("initial activity:" + initialActivity);
            } catch (NoSuchElementException e) {
                initialActivity = "0";
                System.out.println("initial activity:" + initialActivity);
            }
            waitFor(5000);
            hamburgerMenuScreen.clickHomeTab();
            waitFor(5000);
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckinTab();
            waitFor(2000);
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
            attachMediaScreen.clickDoneButton();
            waitFor(3000);
            addLog(Status.INFO, "Image uploaded from gallery");
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);
            homeScreen.clickHamburgerMenu();
            waitFor(5000);
            hamburgerMenuScreen.clickInProgressTab();
            waitFor(8000);
            String transactionCount = String.valueOf(inprogressActivitiesScreen.getInProgressActivitiesCount());
            System.out.println("activities count" + transactionCount);
            addLog(Status.INFO, "Activities count got from in-progress activity screen : " + transactionCount);
            waitFor(2000);
            homeScreen.clickHamburgerMenu();
            String lastActivityCount = hamburgerMenuScreen.getInprogressActivityCounter();
            System.out.println("Count from dashboard " + lastActivityCount);
            addLog(Status.INFO, "Counter got from hamburger menu screen : " + transactionCount);

            assertion(transactionCount, lastActivityCount, "Transaction count matches with Activity count on inprogress activity screen", "Transaction count does not matches with Activity count on inprogress activity screen");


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
