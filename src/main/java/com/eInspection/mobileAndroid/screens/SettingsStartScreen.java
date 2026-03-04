package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SettingsStartScreen extends BaseScreen {
    CustomerConfiguration customerConfiguration;

    public SettingsStartScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
        customerConfiguration = new CustomerConfiguration();
    }

    public void clickSettingsBtn() throws Exception {
        WebElement settingsBtn = waitForDisplayedElement(Constants.ById, ElementsName.Settings_Btn,"com.eemphasys.einspectionpluscontainerapp:id/btnYes");
        clickOn(settingsBtn, ElementsName.Settings_Btn);
        addLog(Status.INFO, "Clicked Settings Button");
    }

    public void clickSaveBtn() throws Exception {
        WebElement saveBtn = waitForElementWithXPATH("//android.widget.Button[@text='Save']", ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Button");
    }

    public void clickSaveSettingsBtn() throws Exception {
        WebElement saveBtn = waitForDisplayedElement(Constants.ByXpath, ElementsName.Save_Btn,"//android.widget.Button[@text=\"SAVE SETTINGS\"]");
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Settings Button");
    }

    public void clickTestConnectionsBtn() throws Exception {
        WebElement testConnectionsBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/btnSubmit", ElementsName.Test_Connections_Btn);
        clickOn(testConnectionsBtn, ElementsName.Test_Connections_Btn);
        addLog(Status.INFO, "Clicked Test Connections Button");
    }

    public void clickPopupYesBtn() throws Exception {
        try {
            WebElement popupYesBtn = waitForDisplayedElement(Constants.ById,ElementsName.Popup_Yes_Btn,"com.eemphasys.einspectionpluscontainerapp:id/btnYes");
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

    public void enterTenantCode(String tenant_code) throws Exception {
        WebElement enterTenantCodeTextBox = waitForDisplayedElement(Constants.ById,ElementsName.Enter_Tenant_Code_TextBox,"com.eemphasys.einspectionpluscontainerapp:id/etTenantCode");
        sendKeys(enterTenantCodeTextBox, tenant_code, ElementsName.Enter_Tenant_Code_TextBox);
        addLog(Status.INFO, "Entered Tenant code");
    }

    public void enterServiceURL(String service_url) throws Exception {
        WebElement enterServiceURLTextBox = waitForDisplayedElement(Constants.ById,ElementsName.Enter_Service_URL_TextBox,"com.eemphasys.einspectionpluscontainerapp:id/etServiceUrl");
        sendKeys(enterServiceURLTextBox, service_url, ElementsName.Enter_Service_URL_TextBox);
        addLog(Status.INFO, "Entered Service URL");
    }

    public void appSetting() throws Exception {
       try{
        clickSettingsBtn();
        enterServiceURL(customerConfiguration.getServiceURL());
        enterTenantCode(customerConfiguration.getTenant_code());
        clickSaveSettingsBtn();
        clickPopupYesBtn();}
       catch (Exception e){
           addLog(Status.INFO, "App is already configured with Service URL and Tenant Code");
       }
    }

    public void clickDiagnosticsBtn() throws Exception {
        WebElement diagnosticsBtn = waitForElementWithXPATH("diagnosticsBtn", ElementsName.Diagnostics_Btn);
        clickOn(diagnosticsBtn, ElementsName.Diagnostics_Btn);
        addLog(Status.INFO, "Clicked Diagnostics Button");
    }

    public void ClickOnOfflineModeToggle() throws Exception {
        WebElement offlineModeToggle = waitForElementWithXPATH(cust.getProperty("offlineModeToggle"), ElementsName.Offline_Toggle);
        clickOn(offlineModeToggle, ElementsName.Offline_Toggle);
        addLog(Status.INFO, "Clicked on Offline Mode button");
    }

    public void clickPopupYesBtnForOfflineMode() throws Exception {
        try {
            WebElement yesForOfflineMode = waitForElementWithXPATH(cust.getProperty("yesForOfflineMode"), ElementsName.Popup_Yes_Btn);
            clickOn(yesForOfflineMode, ElementsName.Popup_Yes_Btn);
            waitFor(5000);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }

    public void clickOnSettingsIconHamburger() throws Exception {
        WebElement settingsIcon = waitForElementWithXPATH(cust.getProperty("settingsIconHamburger"), ElementsName.Settings_Btn);
        clickOn(settingsIcon, ElementsName.Settings_Btn);
        addLog(Status.INFO, "Clicked on Settings Icon on Hamburger Menu");
    }

    public void clickOnSettingsIcon() throws Exception {
        WebElement settingsIcon = waitForElementWithXPATH(cust.getProperty("settingsIcon"), ElementsName.Settings_Btn);
        clickOn(settingsIcon, ElementsName.Settings_Btn);
        addLog(Status.INFO, "Clicked on Settings Icon on Hamburger Menu");
    }

    public String getOfflineSuccessMessage() throws Exception {
        WebElement offlineModeSuccessMessage = waitForElementWithXPATH(cust.getProperty("offlineModeSuccessMessage"), ElementsName.SuccessMessage_Download_Offline);
        return offlineModeSuccessMessage.getText();
    }

    public String getOfflineSyncSuccessMessage() throws Exception {
        WebElement OfflineDataSyncMessage = waitForElementWithXPATH(cust.getProperty("OfflineDataSyncMessage"), ElementsName.OfflineModeActivated);
        return OfflineDataSyncMessage.getText();
    }
}



