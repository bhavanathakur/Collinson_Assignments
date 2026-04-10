package com.eInspection.mobileAndroid.Test;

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
public class MyTransactionsTest extends BaseScreen {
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
    LogDescription.CheckinActivityTestLogs checkinActivityTestLogs;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    MyTransactionsScreen myTransactionsScreen;

    public MyTransactionsTest() {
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
        hamburgerMenuScreen = new HamburgerMenuScreen();
        addEquipmentScreen = new AddEquipmentScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        addEquipmentTestLogs = new LogDescription().new AddEquipmentTestLogs();
        checkinActivityTestLogs = new LogDescription().new CheckinActivityTestLogs();
        loginTestLogs = new LogDescription().new LoginTestLogs();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
        searchResultScreen = new SearchResultScreen();
        myTransactionsScreen=  new MyTransactionsScreen();

    }

    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC:-Continue option for Draft activities- Verify continue option for Draft activities")
    public void verifyContinueForMyTransactionsSectionTest() throws Exception
    {
       // settingsStartScreen.appSetting();
        System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000065");
        searchResultScreen.clickSearchedUnitNumber("EQ0000065");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        waitFor(2000);
        getDriver().hideKeyboard();
        checkinSelectFormScreen.clickStartNewDialog();
        defaultFormScreen.clickCameraIcon();
        attachMediaScreen.uploadImageAndVideo();
        waitFor(3000);
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        homeScreen.clickHamburgerMenu();
        hamburgerMenuScreen.clickMyTransactionsTab();
        waitFor(4000);
        myTransactionsScreen.clickIdmFilter();
        myTransactionsScreen.clickActivityStatus();
        myTransactionsScreen.clickDraftStatus();
        myTransactionsScreen.clickApplyFilter();
        waitFor(5000);
        myTransactionsScreen.clickVerticalIcon();
         myTransactionsScreen.clickContinueBtn();
        defaultFormScreen.clickHeaderExpandButton();
        defaultFormScreen.clickTextBoxField();
        defaultFormScreen.clickAttachMediaButton();
        attachMediaScreen.uploadImageAndVideo();
        waitFor(3000);
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        waitFor(2000);
        assertion(defaultFormScreen.getActivitySuccessPopUp(), prop.getProperty("activity_form_submitted"), checkinActivityTestLogs.ACTIVITY_FORM_SUCCESSFUL, checkinActivityTestLogs.ACTIVITY_FORM_FAILED);

    }  @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "TC:-Verify Delete option for Failed activities for Delete option for Draft activities")
    public void verifyDeleteForMyTransactionsSectionTest() throws Exception {


        // settingsStartScreen.appSetting();
        System.out.println("Checkin form:" + customerConfiguration.getDefaultCheckInForm());
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000065");
        searchResultScreen.clickSearchedUnitNumber("EQ0000065");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        getDriver().hideKeyboard();
        checkinSelectFormScreen.clickStartNewDialog();
        defaultFormScreen.clickCameraIcon();
        attachMediaScreen.uploadImageAndVideo();
        waitFor(3000);
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        homeScreen.clickHamburgerMenu();
        hamburgerMenuScreen.clickMyTransactionsTab();
        waitFor(10000);
        String transactionId = myTransactionsScreen.getInprogressTractionId();
        myTransactionsScreen.clickVerticalIcon();
        myTransactionsScreen.clickDeleteBtn();
        waitFor(4000);
        Assert.assertFalse(
                myTransactionsScreen.isTransactionIdPresent(transactionId),
                "Transaction ID is still present after deletion: " + transactionId
        );



    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();

    }
}
