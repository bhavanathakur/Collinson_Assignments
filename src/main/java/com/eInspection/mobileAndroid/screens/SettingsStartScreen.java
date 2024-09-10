package com.eInspection.mobileAndroid.screens;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SettingsStartScreen extends BaseScreen {


    public SettingsStartScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickSettingsBtn() {
        WebElement settingsBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnYes"));
        waitForElement(settingsBtn);
        clickOn(settingsBtn);
    }

    public void clickSaveBtn() {
        WebElement saveBtn = driver.findElement(By.xpath("//android.widget.Button[@text='Save']"));
        waitForElement(saveBtn);
        clickOn(saveBtn);
    }

    public void clickTestConnectionsBtn() {
        WebElement testConnectionsBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnSubmit"));
        waitForElement(testConnectionsBtn);
        clickOn(testConnectionsBtn);
    }

    public void clickPopupYesBtn() {
        WebElement popupYesBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnYes"));
        waitForElement(popupYesBtn);
        clickOn(popupYesBtn);
    }

    public void clickPopupNoBtn() {
        WebElement popupNoBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/btnNo"));
        waitForElement(popupNoBtn);
        clickOn(popupNoBtn);
    }

    public void enterTenantCode(String tenant_code) {
        WebElement enterTenantCodeTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/etTenantCode"));
        waitForElement(enterTenantCodeTextBox);
        sendKeys(enterTenantCodeTextBox, tenant_code);
    }

    public void enterServiceURL(String service_url) {
        WebElement enterServiceURLTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/etServiceUrl"));
        waitForElement(enterServiceURLTextBox);
        sendKeys(enterServiceURLTextBox, service_url);
    }


}
