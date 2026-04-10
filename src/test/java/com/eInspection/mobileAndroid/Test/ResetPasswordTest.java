package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.openqa.selenium.JavascriptExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

@Listeners(ExtentReportListener.class)
public class ResetPasswordTest extends BaseScreen {
    private static final Logger log = LoggerFactory.getLogger(LoginTest.class);
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    ResetPasswordScreen resetPasswordScreen;

    public ResetPasswordTest() {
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
        loginTestLogs = new LogDescription().new LoginTestLogs();
        resetPasswordScreen=new ResetPasswordScreen();
    }


    @Test(priority = 0, description = "Validate the Enhancement in Reset Password ")
    public void verifyResetPasswordTest() throws Exception {
        System.out.println("Running test on iOS");
        // ((JavascriptExecutor) getDriver()).executeScript("lambda-name=Verify Login test");
        ((JavascriptExecutor) getDriver()).executeScript("lambda-name= Validate the Enhancement in Reset Password");

        addLog(Status.INFO, loginTestLogs.VERIFY_LOGIN_TEST_START);
      //  settingsStartScreen.appSetting();

        loginScreen.clickForgotPasswordBtn();
        waitFor(2000);
        resetPasswordScreen.enterUsername(customerConfiguration.getLoginUsername());
        resetPasswordScreen.enterEmailId(customerConfiguration.getAzureUsername());
        resetPasswordScreen.clickResetPasswordButton();
        waitFor(2000);
        String expectedMessage = prop.getProperty("forgotPwdMsg");
        String actualMessage   = resetPasswordScreen.getForgotPasswordAlertText();

        Assert.assertEquals(
                actualMessage,
                expectedMessage
        );
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        quitDriver();
        System.out.println("driver is quit");
    }

}