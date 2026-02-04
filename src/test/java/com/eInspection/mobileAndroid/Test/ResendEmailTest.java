package com.eInspection.mobileAndroid.Test;

import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class ResendEmailTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    DefaultFormScreen defaultFormScreen;
    LogDescription.LoginTestLogs loginTestLogs;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;

    public ResendEmailTest() {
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
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC14:-Verify Resend Email Text.")
    public void verifyResendEmailTest() throws Exception {
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            //Login
            settingsStartScreen.appSetting();
            loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
            assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
            homeScreen.clickUnitSearch();
            waitFor(1000);
            searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
            searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
            equipmentDetailScreen.clickActionButton();
            actionScreen.clickCheckoutTab();
            waitFor(1000);
            checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckOutForm());
            checkoutSelectFormScreen.clickCheckoutDefaultForm();
            waitFor(1000);
            checkoutSelectFormScreen.clickStartNewDialog();
            defaultFormScreen.clickCameraIcon();
            attachMediaScreen.clickImageTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            attachMediaScreen.clickVideoTab();
            attachMediaScreen.clickGalleryIcon();
            attachMediaScreen.selectFile();
            attachMediaScreen.clickAddButton();
            waitFor(3000);
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);
            defaultFormScreen.clickSignatureTab();
            defaultFormScreen.performActivitySignature();
            waitFor(2000);
            defaultFormScreen.clickOkButton();
            waitFor(1000);
            equipmentHistoryScreen.clickFirstRecordMenu();
            waitFor(1000);
            equipmentHistoryScreen.clickResendEmailBtn();
            waitFor(30000);
            assertion(equipmentHistoryScreen.getResendEmailSuccessPopupText(), "Email has been sent successfully to member from the group.", "Resend Email test is Successful.", "Resend Email test is failed.");
        } else {
            addLog(Status.INFO, "Default form is not present");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
       quitDriver();
    }
}

