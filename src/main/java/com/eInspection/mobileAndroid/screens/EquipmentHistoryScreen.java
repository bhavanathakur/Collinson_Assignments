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

        WebElement verticalMenuOption = waitForElementWithXPATH(cust.getProperty("verticalMenuOption"), ElementsName.verticalMenuOption);
        clickOn(verticalMenuOption, ElementsName.verticalMenuOption);
        addLog(Status.INFO, "Clicked on Vertical Menu Options of Equipment History");

    }

    public void clickRegenerateSOOption() throws Exception {

        WebElement regenerateSO = waitForElementWithXPATH(cust.getProperty("regenerateSO"), ElementsName.regenerateSO);
        clickOn(regenerateSO, ElementsName.regenerateSO);
        addLog(Status.INFO, "Clicked on regenerateSO option on Equipment History");

    }


    public String isRegenerateServiceOrderSuccessMessageDisplayed() throws Exception {

        WebElement successRegenerateOrderMessage = waitForElementWithXPATH(cust.getProperty("successRegenerateOrderMessage"), ElementsName.successRegenerateOrderMessage);
        String successString = successRegenerateOrderMessage.getText();
        addLog(Status.INFO, "Success Regenerate SO Order Popup is displayed");
        return successString;


    }

    public String getEquipmentHistoryTitle() throws Exception {
        WebElement equipmentHistory = waitForElementWithXPATH(cust.getProperty("equipmentHistory"), ElementsName.equipmentHistory);
        return equipmentHistory.getText();
    }

    public void clickFirstRecordMenu() throws Exception {
        WebElement firstRecordMenu = waitForElementWithID(cust.getProperty("firstRecordMenu"), ElementsName.First_Record_Menu);
        clickOn(firstRecordMenu, ElementsName.First_Record_Menu);
        addLog(Status.INFO, "Clicked on First Record Menu");
    }

    public void clickDownloadPdf() throws Exception {
        WebElement downloadPdf = waitForElementWithID(cust.getProperty("downloadPdf"), ElementsName.Download_Pdf);
        clickOn(downloadPdf, ElementsName.Download_Pdf);
        addLog(Status.INFO, "Clicked on Download Pdf");

    }

    public Boolean getPdfDocTitle() throws Exception {
        WebElement pdfDocShareButton = waitForElementWithID(cust.getProperty("pdfDocShareButton"), ElementsName.Pdf_Doc_Share_Button);
        return pdfDocShareButton.isDisplayed();
    }


    public String getTransactionIdFromFirstRecord() throws Exception {
        WebElement transactionIdText = waitForElementWithXPATH(cust.getProperty("transactionIdTextDate"), ElementsName.Transaction_Id_Text);
        String transactionNumber = transactionIdText.getText();
        System.out.println("transactionNumber:" + transactionNumber);
        String transactionId = transactionNumber.split(" ")[0];
        System.out.println("transactionId:" + transactionId);
        return transactionId;
    }


    public void clickBackBtn() throws Exception {
        WebElement backBtn = waitForElementWithID(cust.getProperty("backBtn"), ElementsName.Back_btn);
        clickOn(backBtn, ElementsName.Back_btn);
        addLog(Status.INFO, "Clicked Back button");

    }

    public void clickResendEmailBtn() throws Exception {
        WebElement resendEmailBtn = waitForElementWithID(cust.getProperty("resendEmailBtn"), ElementsName.Resend_Email_Btn);
        clickOn(resendEmailBtn, ElementsName.Resend_Email_Btn);
        addLog(Status.INFO, "Clicked on Download Pdf");

    }

    public String getResendEmailSuccessPopupText() {
        WebElement resendEmailPopupText = waitForElementWithID(cust.getProperty("resendEmailPopupText"), ElementsName.Resend_Email_Popup_Text);
        return resendEmailPopupText.getText();

    }

    public void clickOk() throws Exception {
        WebElement warningDialog = waitForElementWithID(cust.getProperty("okWarningDialog"), ElementsName.Warning_Dialog);
        clickOn(warningDialog, ElementsName.Warning_Dialog);
        waitFor(2000);
    }

    public boolean checkOkBtnDisplayed() throws Exception {
        WebElement warningDialog = waitForElementWithID(cust.getProperty("okWarningDialog"), ElementsName.Warning_Dialog);
        return warningDialog.isDisplayed();
    }

}
