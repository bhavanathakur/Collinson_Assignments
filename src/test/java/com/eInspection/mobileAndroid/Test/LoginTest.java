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
    public void setUp(Method method)
    {
        initialization(method);
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        softAssert = new SoftAssert();
        homeScreen = new HomeScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC01:-Verify user is logged in")
    public void verifyLoginTest() throws Exception {
        addLog(Status.INFO, loginTestLogs.VERIFY_LOGIN_TEST_START);
        settingsStartScreen.appSetting();
        waitFor(2000);
        System.out.println("auth_type"+customerConfiguration.getAuth_type());
        if (customerConfiguration.getAuth_type().equalsIgnoreCase("Login")) {
        String versionText = loginScreen.getAppVersion();
        String versionNumber = loginScreen.getVersionPart(versionText, 0);
        assertion(versionNumber, customerConfiguration.getVersion(), loginTestLogs.APP_VERSION_SUCCESS, loginTestLogs.APP_VERSION_FAILED);
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());

        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
    }

        else if(customerConfiguration.getAuth_type().equalsIgnoreCase("AD"))
    {

        String versionText = loginScreen.getAppVersion();
        String versionNumber = loginScreen.getVersionPart(versionText, 0);
        assertion(versionNumber, customerConfiguration.getVersion(), loginTestLogs.APP_VERSION_SUCCESS, loginTestLogs.APP_VERSION_FAILED);
        loginScreen.enterADUsername(customerConfiguration.getADLoginUsername());
        System.out.println(customerConfiguration.getADLoginUsername());
        System.out.println(customerConfiguration.getADLoginPassword());
        getDriver().hideKeyboard();
        loginScreen.enterADPassword(customerConfiguration.getADLoginPassword());
        getDriver().hideKeyboard();
        loginScreen.clickADSignInBtn();
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);

    }
        else if(customerConfiguration.getAuth_type().equalsIgnoreCase("AZURE"))
        {
            String versionText = loginScreen.getAppVersion();
            String versionNumber = loginScreen.getVersionPart(versionText, 0);
            assertion(versionNumber, customerConfiguration.getVersion(), loginTestLogs.APP_VERSION_SUCCESS, loginTestLogs.APP_VERSION_FAILED);
            loginScreen.clickSignInBtn();
            loginScreen.enterAzureUsername(customerConfiguration.getAzureUsername());
            loginScreen.clickNextBtn();
            System.out.println(customerConfiguration.getAzurePassword());
            loginScreen.enterAzurePassword(customerConfiguration.getAzurePassword());
            getDriver().hideKeyboard();
            loginScreen.clickAzureSignInBtn();
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);

        }
        else{

            addLog(Status.INFO, "Invalid input from sheet");
            System.out.println("Invalid input from sheet");

        }
        }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
       quitDriver();
//        appiumService.stop();
    }
}
