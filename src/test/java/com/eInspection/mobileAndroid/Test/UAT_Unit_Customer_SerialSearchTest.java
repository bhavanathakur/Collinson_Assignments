package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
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
public class UAT_Unit_Customer_SerialSearchTest extends BaseScreen
{
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    public UAT_Unit_Customer_SerialSearchTest() {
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
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Validate the Unit#, Serial, Customer search criteria")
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
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(1500);
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));

        homeScreen.clickSerialSearch();
        getDriver().hideKeyboard();
        waitFor(5000);
        List<String> records = searchResultScreen.getRecordsMatchesSimple("CAT0");
        System.out.println("Visible Records: " + records);

        System.out.println("serial no: "+customerConfiguration.getSerialNumber());
        if (records.contains(customerConfiguration.getSerialNumber())) {
            searchResultScreen.clickOnMatchedRecord(customerConfiguration.getSerialNumber());
        } else {
            addLog(Status.INFO, "not found in list: " + records);
        }
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(1500);
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));

        homeScreen.clickCustomerSearch();
        List<String> customers = searchResultScreen.getRecordsMatchesSimple("C0000000");
        System.out.println("Visible units: " + units);

        if (units.contains("C00000002")) {
            searchResultScreen.clickOnMatchedRecord("C00000002");
        } else {
            addLog(Status.INFO, "❌ Record not found in list: " + units);
        }
        waitFor(5000);

}
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }
}