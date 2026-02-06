package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

@Listeners(ExtentReportListener.class)
public class ValidateRestrictActivityFlagTest extends BaseScreen {
    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    DefaultFormScreen defaultFormScreen;
    SearchResultScreen searchResultScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    RestrictActivityMethods restrictActivityMethods;

    public ValidateRestrictActivityFlagTest() {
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
        defaultFormScreen = new DefaultFormScreen();
        searchResultScreen = new SearchResultScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        restrictActivityMethods = new RestrictActivityMethods();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, priority = 0, description = "TC30:-Verify Restrict Activity Flag Test")
    public void verifyRestrictActivityTest() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000019");
        searchResultScreen.clickSearchedUnitNumber("EQ0000019");
        equipmentDetailScreen.clickActionButton();
        if (Boolean.parseBoolean(customerConfiguration.getDefaultFormPresentStatus())) {
            System.out.println(customerConfiguration.getRestrictActivityStatus());
            if (customerConfiguration.getRestrictActivityStatus().equals("Both")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(7000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(4000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                equipmentDetailScreen.clickActionButton();
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();
            } else if (customerConfiguration.getRestrictActivityStatus().equals("Checkin")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(2000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(), "Select All", "Pass", "Fail", softAssert);
            } else if (customerConfiguration.getRestrictActivityStatus().equals("Checkout")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(), "Select All", "Pass", "Fail", softAssert);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(2000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(String.valueOf(defaultFormScreen.isRestrictDialogDisplayed()), "true", "Pass", "Failed", softAssert);
                defaultFormScreen.clickOk();
            } else if (customerConfiguration.getRestrictActivityStatus().equals("None")) {
                //perform checkin
                restrictActivityMethods.restrictCheckinActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(), "Select All", "Pass", "Fail", softAssert);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                waitFor(2000);
                getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
                //perform checkout
                restrictActivityMethods.restrictCheckoutActivity();
                softAssertion(defaultFormScreen.getRestrictToggleText(), "Select All", "Pass", "Fail", softAssert);
            } else {
                System.out.println("Invalid value from dropdown");
            }
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
            waitFor(3000);
        }
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
       quitDriver();

    }
}
