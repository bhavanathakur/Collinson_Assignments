package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomeScreenSettings extends BaseScreen {
    CustomerConfiguration customerConfiguration;

    public HomeScreenSettings() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
        customerConfiguration = new CustomerConfiguration();
    }

    public void clickGeneralSettingsTab() throws Exception {
        WebElement generalSettingsTab = waitForElementWithXPATH(cust.getProperty("generalSettingsOption"), ElementsName.General_Settings_Tab);
        clickOn(generalSettingsTab, ElementsName.General_Settings_Tab);
        addLog(Status.INFO, "Clicked  General Settings Tab");
    }

    public void clickOnOfflineModeToggle() throws Exception {
        WebElement offlineModeToggle = waitForElementWithXPATH(cust.getProperty("offlineModeToggle"), ElementsName.Offline_Toggle);
        clickOn(offlineModeToggle, ElementsName.Offline_Toggle);
        addLog(Status.INFO, "Clicked on Offline Mode button");
    }

    public void clickBackBtnGeneralSettings() throws Exception {
        WebElement backBtnGeneralSettings = waitForElementWithXPATH(cust.getProperty("backBtnGeneralSettings"), ElementsName.Back_Btn_General_Settings);
        clickOn(backBtnGeneralSettings, ElementsName.Back_Btn_General_Settings);
        addLog(Status.INFO, "Clicked Back Button on general setting screen");
    }

    public void clickSaveBtn() throws Exception {
        WebElement saveBtn = waitForElementWithXPATH("//android.widget.Button[@text='Save']", ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Button");
    }

    public void clickDashboardBackButton() throws Exception {
        WebElement backButtonDashBoard = getDriver().findElement(By.xpath(cust.getProperty("backButtonDashBoard")));
        waitFor(2000);
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button");
    }

    public void clickSaveSettingsBtn() throws Exception {
        WebElement saveBtn = waitForElementWithXPATH("//android.widget.Button[@text='SAVE SETTINGS']", ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Settings Button");
    }

    public void clickResetApplicationSettingsBtn() throws Exception {
        WebElement saveBtn = waitForElementWithXPATH(cust.getProperty("resetApplication"), ElementsName.reset_Application_Settings_Btn);
        clickOn(saveBtn, ElementsName.reset_Application_Settings_Btn);
        addLog(Status.INFO, "Clicked Reset Application Settings Button");
    }

    public boolean isResetApplicationMessagePresent() {
        return isElementPresent("xpath", ElementsName.Reset_Application_Message, "resetAppPopupMessage");
    }

    public boolean isResetButtonPresent() {
        return isElementPresent("xpath", ElementsName.Reset_Button, "resetAppButton");
    }



    public void clickPopupYesBtn() throws Exception {
        try {
            WebElement popupYesBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/btnYes", ElementsName.Popup_Yes_Btn);
            clickOn(popupYesBtn, ElementsName.Popup_Yes_Btn);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }

    public void clickPopupNoBtn() throws Exception {
        WebElement popupNoBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/btnNo", ElementsName.Popup_No_Btn);
        clickOn(popupNoBtn, ElementsName.Popup_No_Btn);
        addLog(Status.INFO, "Clicked Popup No Button");
    }

    public void clickPopupYesBtnForOfflineMode() throws Exception {
        try {
            WebElement yesForOfflineMode = waitForElementWithXPATH(cust.getProperty("yesForOfflineMode"), ElementsName.Popup_Yes_Btn);
            clickOn(yesForOfflineMode, ElementsName.Popup_Yes_Btn);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }

    public String getOfflineSuccessMessage() throws Exception {
        WebElement offlineModeSuccessMessage = waitForElementWithXPATH(cust.getProperty("offlineModeSuccessMessage"), ElementsName.OfflineModeActivated);
        String successString = offlineModeSuccessMessage.getText();
        return successString;
    }

    public String getOfflineSyncSuccessMessage() throws Exception {
        WebElement OfflineDataSyncMessage = waitForElementWithXPATH(cust.getProperty("OfflineDataSyncMessage"), ElementsName.OfflineModeActivated);
        String successString = OfflineDataSyncMessage.getText();
        return successString;
    }



    public boolean isSyncLanguageButtonPresent() {
        return isElementPresent("xpath", ElementsName.Sync_Language_Button, "syncBtn");
    }

    public boolean isNotificationsButtonPresent() {
        return isElementPresent("xpath", ElementsName.Notifications_Button, "notificationToggle");
    }

    public boolean isLocationButtonPresent() {
        return isElementPresent("xpath", ElementsName.Location_Button, "locationToggle");
    }

    public boolean isOfflineModeButtonPresent() {
        return isElementPresent("xpath", ElementsName.Offline_Mode_Button, "offlineModeToggleSettings");
    }

    public boolean isDarkModeButtonPresent() {
        return isElementPresent("xpath", ElementsName.Dark_Mode_Button, "darkModeToggle");
    }

}



