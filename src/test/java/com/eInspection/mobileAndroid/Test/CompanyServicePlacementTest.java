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
public class CompanyServicePlacementTest extends BaseScreen {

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
    // CheckinSelectFormScreen checkinSelectFormScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    LogDescription.CheckOutActivityTestLogs checkOutActivityTestLogs;

    public CompanyServicePlacementTest() {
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
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        checkOutActivityTestLogs = new LogDescription().new CheckOutActivityTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
    }
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Validate the company and service center placement")
    public void verifyCompanyServicePlacementTest() throws Exception{
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
         homeScreen.clickHamburgerMenu();
        waitFor(10000);
        String value=hamburgerMenuScreen.getCompanyAndServicePlacement();
        System.out.println("Value: "+ value);
        hamburgerMenuScreen.clickEditIcon();
        waitFor(5000);
        hamburgerMenuScreen.clickServiceCentre();
        waitFor(5000);
        hamburgerMenuScreen.enterServiceSearchText("BSER");
        hamburgerMenuScreen.clickServiceCentreSearch("(BSER)");
        waitFor(5000);
        homeScreen.clickHamburgerMenu();
  //      assertTrue(hamburgerMenuScreen.isServiceCenterUpdated(), "Pass! Successfully Updated!","Fail to update");

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");


    }


}
