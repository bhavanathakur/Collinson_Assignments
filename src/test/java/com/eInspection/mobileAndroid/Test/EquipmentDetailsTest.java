package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;

import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

@Listeners(ExtentReportListener.class)
public class EquipmentDetailsTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    DefaultFormScreen defaultFormScreen;
    EquipmentDetailScreen equipmentDetailScreen;

    public EquipmentDetailsTest() {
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
        searchResultScreen = new SearchResultScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen=new DefaultFormScreen();
        equipmentDetailScreen=new EquipmentDetailScreen();

    }

//    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Validate the line of Business on unit configuration screen")
//    public void verifyLineOfBusinessOptionTest() throws Exception {
//        settingsStartScreen.appSetting();
//        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
//        homeScreen.clickUnitSearch();
//        searchResultScreen.enterUnitSearchText("EQ0000047");
//        searchResultScreen.clickSearchedUnitNumber("EQ0000047");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(equipmentDetailScreen.isLineOfBusinessOptionPresent(),"Line of Business value is present!!");
//        softAssert.assertAll();
//    }
//

    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Verify the Set and Position number display on Unit configuration screen of Rental unit")
    public void verifySetAndPositionTest() throws Exception {
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("MD0001044");
        searchResultScreen.clickSearchedUnitNumber("MD0001044");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(equipmentDetailScreen.isSetNumberPresent(),"Set Number is present!!");
        softAssert.assertTrue(equipmentDetailScreen.isPositionNumberPresent(),"Position Number is present!!");
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");
    }


}