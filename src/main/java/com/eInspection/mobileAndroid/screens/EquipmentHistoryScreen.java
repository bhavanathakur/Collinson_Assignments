package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class EquipmentHistoryScreen extends BaseScreen {
    public EquipmentHistoryScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickMenuOption() throws Exception {
        waitFor(5000);
        WebElement verticalMenuOption = driver.findElement(By.xpath(cust.getProperty("verticalMenuOption")));
        waitForElement(verticalMenuOption, ElementsName.verticalMenuOption);
        clickOn(verticalMenuOption, ElementsName.verticalMenuOption);
        addLog(Status.INFO, "Clicked on Vertical Menu Options of Equipment History");
        waitFor(5000);
    }

    public void clickRegenerateSOOption() throws Exception {
        waitFor(5000);
        WebElement regenerateSO = driver.findElement(By.xpath(cust.getProperty("regenerateSO")));
        waitForElement(regenerateSO, ElementsName.regenerateSO);
        clickOn(regenerateSO, ElementsName.regenerateSO);
        addLog(Status.INFO, "Clicked on regenerateSO option on Equipment History");
        waitFor(10000);
    }


    public String isRegenerateServiceOrderSuccessMessageDisplayed() throws Exception {
        waitFor(15000);
        WebElement successRegenerateOrderMessage = driver.findElement(By.xpath(cust.getProperty("successRegenerateOrderMessage")));
        waitForElement(successRegenerateOrderMessage, ElementsName.successRegenerateOrderMessage);
        String successString = successRegenerateOrderMessage.getText();
        addLog(Status.INFO, "Success Regenerate SO Order Popup is displayed");
        return successString;


    }

    public String getEquipmentHistoryTitle() throws Exception {
        WebElement equipmentHistory = driver.findElement(By.xpath(cust.getProperty("equipmentHistory")));
        waitForElement(equipmentHistory, ElementsName.equipmentHistory);
        waitFor(2000);
        return equipmentHistory.getText();
    }

    public void clickFirstRecordMenu() throws Exception {
        WebElement firstRecordMenu = driver.findElement(By.id(cust.getProperty("firstRecordMenu")));
        waitForElement(firstRecordMenu, ElementsName.First_Record_Menu);
        waitFor(2000);
        clickOn(firstRecordMenu, ElementsName.First_Record_Menu);
        addLog(Status.INFO, "Clicked on First Record Menu");
    }

    public void clickDownloadPdf() throws Exception {
        WebElement downloadPdf = driver.findElement(By.id(cust.getProperty("downloadPdf")));
        waitForElement(downloadPdf, ElementsName.Download_Pdf);
        waitFor(2000);
        clickOn(downloadPdf, ElementsName.Download_Pdf);
        addLog(Status.INFO, "Clicked on Download Pdf");
        waitFor(5000);
    }

    public Boolean getPdfDocTitle() throws Exception {
        WebElement pdfDocShareButton = driver.findElement(By.id(cust.getProperty("pdfDocShareButton")));
        waitForElement(pdfDocShareButton, ElementsName.Pdf_Doc_Share_Button);
        waitFor(2000);
        return pdfDocShareButton.isDisplayed();
    }


    public String getTransactionIdFromFirstRecord() throws Exception {
        WebElement transactionIdText = driver.findElement(By.xpath(cust.getProperty("transactionIdTextDate")));
        waitForElement(transactionIdText, ElementsName.Transaction_Id_Text);
        waitFor(2000);
        String transactionNumber = transactionIdText.getText();
        System.out.println("transactionNumber:" + transactionNumber);
        waitFor(2000);
        String transactionId = transactionNumber.split(" ")[0];
        waitFor(2000);
        System.out.println("transactionId:" + transactionId);
        return transactionId;
    }


    public void clickBackBtn() throws Exception {
        WebElement backBtn = driver.findElement(By.id(cust.getProperty("backBtn")));
        waitForElement(backBtn, ElementsName.Back_btn);
        clickOn(backBtn, ElementsName.Back_btn);
        addLog(Status.INFO, "Clicked Back button");
        waitFor(9000);
    }

    public void clickResendEmailBtn() throws Exception {
        WebElement resendEmailBtn = driver.findElement(By.id(cust.getProperty("resendEmailBtn")));
        waitForElement(resendEmailBtn, ElementsName.Resend_Email_Btn);
        waitFor(2000);
        clickOn(resendEmailBtn, ElementsName.Resend_Email_Btn);
        addLog(Status.INFO, "Clicked on Download Pdf");
        waitFor(5000);
    }

    public String getResendEmailSuccessPopupText() {
        WebElement resendEmailPopupText = driver.findElement(By.id(cust.getProperty("resendEmailPopupText")));
        waitForElement(resendEmailPopupText, ElementsName.Resend_Email_Popup_Text);
        return resendEmailPopupText.getText();

    }

}
