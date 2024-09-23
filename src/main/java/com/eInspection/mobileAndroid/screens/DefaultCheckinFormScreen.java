package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.bouncycastle.pqc.crypto.newhope.NHSecretKeyProcessor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class DefaultCheckinFormScreen extends BaseScreen{
    public DefaultCheckinFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickCameraIcon() throws Exception{
        WebElement cameraIcon = driver.findElement(By.id(cust.getProperty("cameraIcon")));
        waitForElement(cameraIcon);
        clickOn(cameraIcon,ElementsName.Camera_Icon_Checkin_Form);
        addLog(Status.INFO,"Clicked on Camera icon");
        waitFor(3000);
    }


    public void clickSubmitFormButton() throws Exception{
        WebElement submitFormButton = driver.findElement(By.id(cust.getProperty("submitFormButton")));
        waitForElement(submitFormButton);
        clickOn(submitFormButton,ElementsName.Submit_Form_Button);
        waitFor(2000);
        addLog(Status.INFO,"Clicked on Submit button");
    }

    public void clickSignatureTab() throws Exception{
        WebElement signatureTab = driver.findElement(By.xpath(cust.getProperty("signature")));
        waitForElement(signatureTab);
        clickOn(signatureTab,ElementsName.Signature_Tab);
        waitFor(2000);
        addLog(Status.INFO,"Clicked on Signature Tab");
    }

    public void enterDriverName(String driverName) throws Exception {
        waitFor(2000);
        WebElement NameSign= driver.findElement(By.xpath(cust.getProperty("NameSign")));
        waitForElement(NameSign);
        waitFor(2000);
        sendKeys(NameSign,driverName, ElementsName.deviceName);
        addLog(Status.INFO,"Entered Driver Name on Sign Form");
        waitFor(2000);
    }

    public void clickCustomerName() throws Exception {
        waitFor(2000);
        WebElement customerOption_Sign= driver.findElement(By.xpath(cust.getProperty("customerOption_Sign")));
        waitForElement(customerOption_Sign);
        clickOn(customerOption_Sign,ElementsName.deviceName);
        waitFor(2000);
        addLog(Status.INFO,"Clicked Customer Name on Sign Form");

    }

    public void enterCustomerName(String customerName) throws Exception {
        waitFor(2000);
        WebElement NameSign= driver.findElement(By.xpath(cust.getProperty("NameSign")));
        waitForElement(NameSign);
        waitFor(2000);
        sendKeys(NameSign,customerName, ElementsName.deviceName);
        addLog(Status.INFO,"Entered Customer Name on Sign Form");
        waitFor(2000);
    }

    public void clickYardName() throws Exception {
        waitFor(2000);
        WebElement YardOption= driver.findElement(By.xpath(cust.getProperty("yardOption")));
        waitForElement(YardOption);
        waitFor(2000);
        clickOn(YardOption,ElementsName.deviceName);
        addLog(Status.INFO,"Clicked Yard Name on Sign Form");

    }
    public void enterYardName(String yardName) throws Exception {
        waitFor(2000);
        WebElement NameSign= driver.findElement(By.xpath(cust.getProperty("NameSign")));
        waitForElement(NameSign);
        waitFor(2000);
        sendKeys(NameSign,yardName, ElementsName.deviceName);
        addLog(Status.INFO,"Entered Yard Name on Sign Form");
        waitFor(2000);
    }

    public void performSign() throws Exception {
        WebElement signaturePad= driver.findElement(By.xpath(cust.getProperty("signaturePad")));
        waitForElement(signaturePad);
        dragAndDrop(signaturePad, -300, 0, 300, 0);
    }

    public void clickSubmitSignatureButton() throws Exception {
        waitFor(5000);
        WebElement signatureSubmitButton= driver.findElement(By.xpath(cust.getProperty("signatureSubmitButton")));
        waitForElement(signatureSubmitButton);
        clickOn(signatureSubmitButton,ElementsName.deviceName);
        addLog(Status.INFO,"Clicked on Signature Submit button");
        waitFor(10000);
    }

    public void clickYesButtonForServiceOrder() throws Exception {
        waitFor(5000);
        WebElement yesButtonOfServiceOrder= driver.findElement(By.xpath(cust.getProperty("yesButtonOfServiceOrder")));
        waitForElement(yesButtonOfServiceOrder);
        clickOn(yesButtonOfServiceOrder,ElementsName.deviceName);
        addLog(Status.INFO,"Clicked on yes Button of ServiceOrder");
        waitFor(10000);
    }


    public String getActivitySuccessPopUp() throws Exception{
        WebElement activitySuccessPopup = driver.findElement(By.id(cust.getProperty("activitySuccessPopup")));
        waitForElement(activitySuccessPopup);
        waitFor(2000);
        return activitySuccessPopup.getText();
    }

    public void clickOkButton() throws Exception{
        waitFor(3000);
        WebElement activityOkButton = driver.findElement(By.id(cust.getProperty("activityOkButton")));
        waitForElement(activityOkButton);
        waitFor(3000);
        clickOn(activityOkButton, ElementsName.deviceName);
        waitFor(8000);
        addLog(Status.INFO,"Clicked on Activity Okay button");
    }

}
