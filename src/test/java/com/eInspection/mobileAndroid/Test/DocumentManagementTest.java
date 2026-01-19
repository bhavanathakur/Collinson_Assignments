package com.eInspection.mobileAndroid.Test;

import com.eInspection.mobileAndroid.screens.*;

import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.eInspection.mobileAndroid.utils.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

@Listeners(ExtentReportListener.class)
public class DocumentManagementTest extends BaseScreen{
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
    DocumentManagementScreen documentManagementScreen;

public DocumentManagementTest(){
super();}

@BeforeMethod
public void setUp(Method method) throws MalformedURLException {
    //setupCredentials();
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
    documentManagementScreen=new DocumentManagementScreen();
}
    ///retryAnalyzer = RetryAnalyzer.class,
    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Verify Document Management Test")
    public void verifyDocumentManagementTest() throws Exception {
        //Login
        settingsStartScreen.appSetting();
        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
        waitFor(8000);
        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
        // homeScreen.clickHamburgerMenu();
        waitFor(10000);
        homeScreen.clickUnitSearch();
        searchResultScreen.enterUnitSearchText("EQ0000045");
        searchResultScreen.clickSearchedUnitNumber("EQ0000045");
        equipmentDetailScreen.clickDocumentManagement();
        waitFor(6000);
        //   documentManagementScreen.clickIDMFilter();
        documentManagementScreen.selectFilter();
        //  documentManagementScreen.enterDocumentType("Sand Hills");
        waitFor(6000);
        documentManagementScreen.selectAll();
        //  documentManagementScreen.selectAll();
        documentManagementScreen.selectSales();
        documentManagementScreen.clickApplyButton();
                waitFor(6000);
        attachMediaScreen.clickGalleryIcon();
        waitFor(6000);
        attachMediaScreen.selectFile();
        attachMediaScreen.clickAddButton();
        waitFor(2000);
        attachMediaScreen.longPressSelectedFile();
        attachMediaScreen.syncButton();
        waitFor(6000);
        Assert.assertTrue(attachMediaScreen.verifySyncedIcon());
        waitFor(3000);
//            attachMediaScreen.clickAllowFullAccess();
//            attachMediaScreen.selectFirstImage();
//            attachMediaScreen.clickDoneButton();
//            documentManagementScreen.selectFilter();
//            documentManagementScreen.selectRadioButton();
//            documentManagementScreen.clickSyncButton();
//            waitFor(10000);
//            assertTrue(documentManagementScreen.isIconSynced(), "Sync successful","Sync Failed");
//            assertTrue(documentManagementScreen.isImageSynced(), "Sync successful","Sync Failed");
//            attachMediaScreen.clickVideoTab();
//            waitFor(6000);
//            attachMediaScreen.clickGalleryIcon();
//            attachMediaScreen.selectCamera();
//            attachMediaScreen.selectVideo();
//            attachMediaScreen.clickDoneButton();
//            waitFor(6000);
//            documentManagementScreen.selectFilter();
//            documentManagementScreen.applyAttributes();
//            waitFor(6000);
//            documentManagementScreen.clickApplyButton();
//            waitFor(3000);
//            documentManagementScreen.selectRadioButton();
//            documentManagementScreen.clickSyncButton();
//            waitFor(20000);
//            assertTrue(documentManagementScreen.isIconSynced(), "Sync successful","Sync Failed");
//            assertTrue(documentManagementScreen.isImageSynced(), "Sync successful","Sync Failed");
//        }
//
//    @Test(retryAnalyzer = RetryAnalyzer.class,priority = 0, description = "Verify ReSync Document Management Test")
//    public void verifyReSyncDocumentManagementTest() throws Exception {
//        //Login
//        settingsStartScreen.appSetting();
//        loginScreen.performLogin(customerConfiguration.getLoginUsername(), customerConfiguration.getLoginPassword());
//        waitFor(8000);
//
//        assertion(homeScreen.getScreenTitle(), prop.getProperty("verify_home"), loginTestLogs.LOGIN_SUCCESSFUL, loginTestLogs.LOGIN_FAILED);
//        // homeScreen.clickHamburgerMenu();
//        waitFor(10000);
//
//        homeScreen.clickUnitSearch();
//        searchResultScreen.enterUnitSearchText(customerConfiguration.getUnitNumber());
//        searchResultScreen.clickSearchedUnitNumber(customerConfiguration.getUnitNumber());
//        equipmentDetailScreen.clickDocumentManagement();
//        waitFor(6000);
//        documentManagementScreen.clickIDMFilter();
//        //  documentManagementScreen.enterDocumentType("Sand Hills");
//        waitFor(6000);
//        documentManagementScreen.selectAll();
//      //  documentManagementScreen.selectAll();
//         documentManagementScreen.selectSales();
//        documentManagementScreen.clickApplyButton();
//        waitFor(6000);
//        attachMediaScreen.clickGalleryIcon();
//        attachMediaScreen.selectFile();
//        attachMediaScreen.clickAddButton();
//        documentManagementScreen.selectFilter();
//        documentManagementScreen.selectRadioButton();
//        documentManagementScreen.clickSyncButton();
//        waitFor(10000);
//        assertTrue(documentManagementScreen.isIconSynced(), "Sync successful","Sync Failed");
//        assertTrue(documentManagementScreen.isImageSynced(), "Sync successful","Sync Failed");
//        waitFor(15000);
//        documentManagementScreen.retryUploadMedia();
//        documentManagementScreen.clickPencilIcon();
//        documentManagementScreen.performPencil();
//        documentManagementScreen.clickTickIcon();
//        waitFor(30000);
//       // assertTrue(documentManagementScreen.isIconSynced(), "Sync successful","Sync Failed");
//        assertTrue(documentManagementScreen.isImageSynced(), "Sync successful","Sync Failed");
//
//    }
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        quitDriver();
        System.out.println("driver is quit");
    }

}