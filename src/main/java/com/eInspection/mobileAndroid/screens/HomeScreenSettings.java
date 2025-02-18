package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomeScreenSettings extends BaseScreen {

    CustomerConfiguration customerConfiguration;

    public HomeScreenSettings() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
        customerConfiguration = new CustomerConfiguration();
    }

    public void clickGeneralSettingsTab() throws Exception {
        WebElement generalSettingsTab = waitForElementWithID(cust.getProperty("generalSettings"), ElementsName.General_Settings_Tab);
//        waitForElement(generalSettingsTab, ElementsName.General_Settings_Tab);
        clickOn(generalSettingsTab, ElementsName.General_Settings_Tab);
        addLog(Status.INFO, "Clicked  General Settings Tab");
    }

    public void clickOnOfflineModeToggle() throws Exception {
//        waitFor(5000);
        WebElement offlineModeToggle = waitForElementWithXPATH(cust.getProperty("offlineModeToggle"), ElementsName.Offline_Toggle);
//        waitFor(5000);
//        clickOn(offlineModeToggle, ElementsName.Offline_Toggle);
        addLog(Status.INFO, "Clicked on Offline Mode button");

    }

    public void clickBackBtnGeneralSettings() throws Exception {
        WebElement backBtnGeneralSettings = waitForElementWithXPATH(cust.getProperty("backBtnGeneralSettings"), ElementsName.Back_Btn_General_Settings);
//        waitForElement(backBtnGeneralSettings, ElementsName.Back_Btn_General_Settings);
        clickOn(backBtnGeneralSettings, ElementsName.Back_Btn_General_Settings);
        addLog(Status.INFO, "Clicked Back Button on general setting screen");
    }

    public void clickSaveBtn() throws Exception {
        WebElement saveBtn = waitForElementWithXPATH("//android.widget.Button[@text='Save']", ElementsName.Save_Btn);
//        waitForElement(saveBtn, ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Button");
    }

    public void clickDashboardBackButton() throws Exception {
//        waitFor(3000);
        WebElement backButtonDashBoard = driver.findElement(By.xpath(cust.getProperty("backButtonDashBoard")));
        waitFor(2000);
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button");
    }

    public void clickSaveSettingsBtn() throws Exception {
        WebElement saveBtn = waitForElementWithXPATH("//android.widget.Button[@text='SAVE SETTINGS']", ElementsName.Save_Btn);
//        waitForElement(saveBtn, ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Settings Button");
    }


    public void clickPopupYesBtn() throws Exception {
        try {
            WebElement popupYesBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/btnYes", ElementsName.Popup_Yes_Btn);
//            waitForElement(popupYesBtn, ElementsName.Popup_Yes_Btn);
            clickOn(popupYesBtn, ElementsName.Popup_Yes_Btn);
//            waitFor(5000);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }

    public void clickPopupNoBtn() throws Exception {
        WebElement popupNoBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/btnNo", ElementsName.Popup_No_Btn);
//        waitForElement(popupNoBtn, ElementsName.Popup_No_Btn);
        clickOn(popupNoBtn, ElementsName.Popup_No_Btn);
        addLog(Status.INFO, "Clicked Popup No Button");
    }


    public void clickPopupYesBtnForOfflineMode() throws Exception {
        try {
            WebElement yesForOfflineMode = waitForElementWithXPATH(cust.getProperty("yesForOfflineMode"), ElementsName.Popup_Yes_Btn);
//            waitForElement(yesForOfflineMode, ElementsName.Popup_Yes_Btn);
            clickOn(yesForOfflineMode, ElementsName.Popup_Yes_Btn);
//            waitFor(5000);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }


    public String getOfflineSuccessMessage() throws Exception {
//        waitFor(10000);
        WebElement offlineModeSuccessMessage = waitForElementWithXPATH(cust.getProperty("offlineModeSuccessMessage"), ElementsName.OfflineModeActivated);
//        waitForElement(offlineModeSuccessMessage, ElementsName.OfflineModeActivated);
        String successString = offlineModeSuccessMessage.getText();
        return successString;
    }

    public String getOfflineSyncSuccessMessage() throws Exception {
//        waitFor(10000);
        WebElement OfflineDataSyncMessage = waitForElementWithXPATH(cust.getProperty("OfflineDataSyncMessage"), ElementsName.OfflineModeActivated);
//        waitForElement(OfflineDataSyncMessage, ElementsName.OfflineModeActivated);
        String successString = OfflineDataSyncMessage.getText();
        return successString;
    }

}



