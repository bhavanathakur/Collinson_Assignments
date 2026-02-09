package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class AutoUpdateRentReadyTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    LogDescription.AutoUpdateRentReady autoUpdateRentReady;
    SearchResultScreen searchResultScreen;

    public AutoUpdateRentReadyTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method)
    {
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        loginScreen = new LoginScreen();
        settingsStartScreen = new SettingsStartScreen();
        homeScreen = new HomeScreen();
        searchResultScreen = new SearchResultScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        autoUpdateRentReady = new LogDescription().new AutoUpdateRentReady();
        loginTestLogs = new LogDescription().new LoginTestLogs();
    }

    //    retryAnalyzer = RetryAnalyzer.class
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC08:-Verify Auto update rent ready Test")
    public void verifyAutoUpdateRentReadyTest() throws Exception {
        if ((customerConfiguration.autoRentReadyToggle()).equals("OFF")) {
            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
//            waitFor(8000);
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getRentalUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getRentalUnitNumber());
            if (equipmentDetailScreen.checkAutoRentReadyToggle()) {
                System.out.println("Auto rent ready toggle is present");
                assertTrue(equipmentDetailScreen.checkAutoRentReadyToggle(), autoUpdateRentReady.RENT_READY_TOGGLE_PRESENT_SUCCESS, autoUpdateRentReady.RENT_READY_TOGGLE_FAIL);
            } else {
                addLog(Status.INFO, "Auto rent ready toggle is not present.");
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
    }
}
