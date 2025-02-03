package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.nio.channels.Channels;

@Listeners(ExtentReportListener.class)
public class LoginTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    LogDescription.LoginTestLogs loginTestLogs;

    public LoginTest() {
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
        loginTestLogs = new LogDescription().new LoginTestLogs();
    }


    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC01:-Verify user is logged in")
    public void verifyLoginTest() throws Exception {
        addLog(Status.INFO,loginTestLogs.VERIFY_LOGIN_TEST_START);
        settingsStartScreen.appSetting();
        Assert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());

        assertion(loginScreen.getAppVersion(), customerConfiguration.getVersion(),loginTestLogs.APP_VERSION_SUCCESS, loginTestLogs.APP_VERSION_FAILED);
        loginScreen.performLogin(customerConfiguration.getADLoginUsername(), customerConfiguration.getADLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        waitFor(2000);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }


}
