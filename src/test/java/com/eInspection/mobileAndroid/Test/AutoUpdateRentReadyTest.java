package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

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
    public void setUp() {
        initialization();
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
    @Test(priority = 0, description = "TC08:-Verify Auto update rent ready Test")
    public void verifyAutoUpdateRentReadyTest() throws Exception {

        if (Boolean.parseBoolean(customerConfiguration.getIsRentReady())) {
            System.out.println(Boolean.parseBoolean(customerConfiguration.getIsRentReady()));
            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            waitFor(8000);
            homeScreen.clickUnitSearch();
            searchResultScreen.enterUnitSearchText(customerConfiguration.getRentalUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getRentalUnitNumber());

            if (equipmentDetailScreen.checkRentReadyToggle()) {
                System.out.println("Auto rent ready toggle is present");
                assertTrue(equipmentDetailScreen.checkRentReadyToggle(), autoUpdateRentReady.RENT_READY_TOGGLE_PRESENT_SUCCESS, autoUpdateRentReady.RENT_READY_TOGGLE_FAIL);
            }
        }

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }
}
