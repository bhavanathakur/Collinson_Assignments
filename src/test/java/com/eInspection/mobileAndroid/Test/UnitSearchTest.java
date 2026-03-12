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
import java.util.List;

@Listeners(ExtentReportListener.class)
public class UnitSearchTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.LoginTestLogs loginTestLogs;

    public UnitSearchTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
    //    setupCredentials();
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
    }

    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Validate the Unit# search criteria")
    public void verifyUnitSearchTest() throws Exception {
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate the Unit# search criteria");

      //  settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();

        List<String> units = searchResultScreen.getRecordsMatchesSimple("E0000");
        System.out.println("Visible units: " + units);

        if (units.contains("E00000202")) {
            searchResultScreen.clickOnMatchedRecord("E00000202");
            waitFor(5000);
        } else {
            addLog(Status.INFO, "❌ E00000202 not found in list: " + units);
        }

        }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }
}
