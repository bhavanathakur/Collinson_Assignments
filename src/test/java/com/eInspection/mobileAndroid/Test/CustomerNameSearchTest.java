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
public class CustomerNameSearchTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.LoginTestLogs loginTestLogs;

    ScanBarcodeScreen scanBarcodeScreen;

    public CustomerNameSearchTest() {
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
      //  commonElements=new CommonElements();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        scanBarcodeScreen=new ScanBarcodeScreen();
    }
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "validate the Customer search criteria")
    public void verifyCustomerNameSearchTest() throws Exception {
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= validate the Customer search criteria");

      //  settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickCustomerSearch();

        List<String> units = searchResultScreen.getRecordsMatchesSimple("C0000000");
        System.out.println("Visible units: " + units);

        if (units.contains("C00000002")) {
            searchResultScreen.clickOnMatchedRecord("C00000002");
        } else {
            addLog(Status.INFO, "❌ Record not found in list: " + units);
        }
        waitFor(5000);
//        searchResultScreen.clickBackButton();
//        commonElements.clickDoneBtn();
//        scanBarcodeScreen.clickCloseBtn();
//
//        List<String> records = searchResultScreen.getRecordsMatchesSimple(customerConfiguration.getCustomerNameSearch());
//        System.out.println("Visible units: " + units);
//
//        if (records.contains(customerConfiguration.getCustomerNameSearch())) {
//            searchResultScreen.clickOnMatchedRecord(customerConfiguration.getCustomerNameSearch());
//        } else {
//            addLog(Status.INFO, "❌ Record not found in list: " + units);
//        }
        waitFor(10000);
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }







}
