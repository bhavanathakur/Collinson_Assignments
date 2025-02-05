package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(ExtentReportListener.class)
public class ValidateShowExpiredUnitTest extends BaseScreen {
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


    public ValidateShowExpiredUnitTest() {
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
    }

    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(priority = 0, description = "TC0:-Verify Show Expired Unit Test")
    public void verifyShowExpiredUnitTest() throws Exception {
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            customerConfiguration.setSerialNumber();
            customerConfiguration.setCustomerUnitNumber();

            //Login
            settingsStartScreen.appSetting();
            System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
            loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
            waitFor(8000);
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            waitFor(10000);


            homeScreen.clickUnitSearch();
            if(customerConfiguration.getExpiredUnitStatus().equals("ON")) {
                searchResultScreen.enterUnitSearchText(customerConfiguration.getExpiredUnitNumber());
                softAssertion(String.valueOf(searchResultScreen.isSearchedUnitNumberDisplayed(customerConfiguration.getExpiredUnitNumber())),"true","Searched Expired unit is displayed","Failed to search expired unit",softAssert);
                searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getExpiredUnitNumber());
                softAssertion(searchResultScreen.isExpiredStatusDisplayed(),"Expired","Passed, Expired Status is displayed","Failed, to display expired status",softAssert);
            } else if (customerConfiguration.getExpiredUnitStatus().equals("OFF")) {

                searchResultScreen.enterUnitSearchText(customerConfiguration.getExpiredUnitNumber());
                softAssertion(String.valueOf(!searchResultScreen.isSearchedUnitNumberDisplayed(customerConfiguration.getExpiredUnitNumber())),"true","Searched Expired unit is not displayed","Failed, Searched expired unit is displayed",softAssert);
            }else{
                addLog(Status.INFO,"Invalid option selected from sheet.");
            }

        }
    }

        @AfterMethod(alwaysRun = true)
        public void tearDown () {
            driver.quit();
            appiumService.stop();
        }


    }