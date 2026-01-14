package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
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
import java.util.List;

@Listeners(ExtentReportListener.class)
public class SerialNumberSearchTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    HamburgerMenuScreen hamburgerMenuScreen;
    AddEquipmentScreen addEquipmentScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.LoginTestLogs loginTestLogs;

    public SerialNumberSearchTest() {
        super();
    }

    @BeforeMethod
    public void setUp(Method method) throws MalformedURLException {
       // setupCredentials();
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
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "validate the Serial# search criteria")
    public void verifySerialNumberSearchTest() throws Exception {
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(10000);
        homeScreen.clickSerialSearch();
        getDriver().hideKeyboard();
        waitFor(5000);
        List<String> records = searchResultScreen.getRecordsMatchesSimple("CAT0");
        System.out.println("Visible Records: " + records);

        System.out.println("serial no: "+customerConfiguration.getSerialNumber());
        if (records.contains("CAT0012")) {
            searchResultScreen.clickOnMatchedRecord("CAT0012");
        } else {
            addLog(Status.INFO, "not found in list: " + records);
        }

    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }

}
