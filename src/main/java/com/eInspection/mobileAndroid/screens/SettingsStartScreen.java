package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SettingsStartScreen extends BaseScreen {

    CustomerConfiguration customerConfiguration;

    public SettingsStartScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
        customerConfiguration = new CustomerConfiguration();
    }

    public void clickSettingsBtn() throws Exception {
        WebElement settingsBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnYes"));
//        waitForElement(settingsBtn, ElementsName.Settings_Btn);
        clickOn(settingsBtn, ElementsName.Settings_Btn);
        addLog(Status.INFO, "Clicked Settings Button");
    }

    public void clickSaveBtn() throws Exception {
        WebElement saveBtn = driver.findElement(By.xpath("//android.widget.Button[@text='Save']"));
        waitForElement(saveBtn, ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Button");
    }

    public void clickSaveSettingsBtn() throws Exception {
        WebElement saveBtn = driver.findElement(By.xpath("//android.widget.Button[@text='SAVE SETTINGS']"));
//        waitForElement(saveBtn, ElementsName.Save_Btn);
        clickOn(saveBtn, ElementsName.Save_Btn);
        addLog(Status.INFO, "Clicked Save Settings Button");
    }


    public void clickTestConnectionsBtn() throws Exception {
        WebElement testConnectionsBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnSubmit"));
        waitForElement(testConnectionsBtn, ElementsName.Test_Connections_Btn);
        clickOn(testConnectionsBtn, ElementsName.Test_Connections_Btn);
        addLog(Status.INFO, "Clicked Test Connections Button");
    }

    public void clickPopupYesBtn() throws Exception {
        try {
            WebElement popupYesBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnYes"));
            waitForElement(popupYesBtn, ElementsName.Popup_Yes_Btn);
            clickOn(popupYesBtn, ElementsName.Popup_Yes_Btn);
            waitFor(5000);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }

    public void clickPopupNoBtn() throws Exception {
        WebElement popupNoBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnNo"));
        waitForElement(popupNoBtn, ElementsName.Popup_No_Btn);
        clickOn(popupNoBtn, ElementsName.Popup_No_Btn);
        addLog(Status.INFO, "Clicked Popup No Button");
    }

    public void enterTenantCode(String tenant_code) throws Exception {
        WebElement enterTenantCodeTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/etTenantCode"));
//        waitForElement(enterTenantCodeTextBox, ElementsName.Enter_Tenant_Code_TextBox);
        sendKeys(enterTenantCodeTextBox, tenant_code, ElementsName.Enter_Tenant_Code_TextBox);
        addLog(Status.INFO, "Entered Tenant code");
    }

    public void enterServiceURL(String service_url) throws Exception {
        WebElement enterServiceURLTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/etServiceUrl"));
//        waitForElement(enterServiceURLTextBox, ElementsName.Enter_Service_URL_TextBox);
        sendKeys(enterServiceURLTextBox, service_url, ElementsName.Enter_Service_URL_TextBox);
        addLog(Status.INFO, "Entered Service URL");

    }


    public void appSetting() throws Exception {
        clickSettingsBtn();
        waitFor(3000);
        enterServiceURL(customerConfiguration.getServiceURL());
        waitFor(3000);
        enterTenantCode(customerConfiguration.getTenant_code());
        waitFor(4000);
//        clickSaveBtn();
        clickSaveSettingsBtn();
        waitFor(10000);
        clickPopupYesBtn();
        waitFor(10000);
    }

    public void clickDiagnosticsBtn() throws Exception {
        WebElement diagnosticsBtn = driver.findElement(By.id("diagnosticsBtn"));
//        WebElement diagnosticsBtn = driver.findElement(By.xpath("diagnosticsBtn"));
        waitForElement(diagnosticsBtn, ElementsName.Diagnostics_Btn);
        clickOn(diagnosticsBtn, ElementsName.Diagnostics_Btn);
        addLog(Status.INFO, "Clicked Diagnostics Button");
    }

    public void ClickOnOfflineModeToggle() throws Exception {
        waitFor(5000);
        WebElement offlineModeToggle = driver.findElement(By.xpath(cust.getProperty("offlineModeToggle")));
        waitFor(5000);
        clickOn(offlineModeToggle, ElementsName.Offline_Toggle);
        addLog(Status.INFO, "Clicked on Offline Mode button");

    }

    public void clickPopupYesBtnForOfflineMode() throws Exception {
        try {
            WebElement yesForOfflineMode = driver.findElement(By.xpath(cust.getProperty("yesForOfflineMode")));
            waitForElement(yesForOfflineMode, ElementsName.Popup_Yes_Btn);
            clickOn(yesForOfflineMode, ElementsName.Popup_Yes_Btn);
            waitFor(5000);
            addLog(Status.INFO, "Clicked Popup Yes Button");
        } catch (Exception e) {
            addLog(Status.INFO, "Popup Yes Button is not displayed");
        }
    }


    public void clickOnSettingsIconHamburger() throws Exception {
        waitFor(5000);
        WebElement settingsIcon = driver.findElement(By.xpath(cust.getProperty("settingsIconHamburger")));
        waitFor(5000);
        clickOn(settingsIcon, ElementsName.Settings_Btn);
        addLog(Status.INFO, "Clicked on Settings Icon on Hamburger Menu");


    }

    public void clickOnSettingsIcon() throws Exception {
        waitFor(5000);
        WebElement settingsIcon = driver.findElement(By.xpath(cust.getProperty("settingsIcon")));
        waitFor(5000);
        clickOn(settingsIcon, ElementsName.Settings_Btn);
        addLog(Status.INFO, "Clicked on Settings Icon on Hamburger Menu");


    }

    public String getOfflineSuccessMessage() throws Exception {
        waitFor(10000);
        WebElement offlineModeSuccessMessage = driver.findElement(By.xpath(cust.getProperty("offlineModeSuccessMessage")));
        waitForElement(offlineModeSuccessMessage, ElementsName.OfflineModeActivated);
        String successString = offlineModeSuccessMessage.getText();
        return successString;
    }

    public String getOfflineSyncSuccessMessage() throws Exception {
        waitFor(10000);
        WebElement OfflineDataSyncMessage = driver.findElement(By.xpath(cust.getProperty("OfflineDataSyncMessage")));
        waitForElement(OfflineDataSyncMessage, ElementsName.OfflineModeActivated);
        String successString = OfflineDataSyncMessage.getText();
        return successString;
    }

}



