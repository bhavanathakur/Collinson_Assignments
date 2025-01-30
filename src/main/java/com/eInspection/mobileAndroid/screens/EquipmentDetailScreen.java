package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class EquipmentDetailScreen extends BaseScreen {

    public EquipmentDetailScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickActionButton() throws Exception {
        WebElement actionButton = driver.findElement(By.id(cust.getProperty("actionButton")));
        waitForElement(actionButton, ElementsName.Action_button);
        clickOn(actionButton, ElementsName.Action_button);
        addLog(Status.INFO, "Clicked on action button.");
        waitFor(3000);
    }

    public String getOwnershipStatus() {
        WebElement ownerShipStatusText = driver.findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return ownerShipStatusText.getText();

    }

    public boolean checkRentReadyToggle() {
        try {
            WebElement rentReadyToggle = driver.findElement(By.id(cust.getProperty("rentReadyToggle")));
            return rentReadyToggle.isDisplayed();
        } catch (Exception e) {
            System.out.println("Auto rent ready toggle is not present");
            return false;
        }


    }

    public String getRentalLineStatus() {
        WebElement rentalLineStatusText = driver.findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return rentalLineStatusText.getText();

    }


    public void clickDownloadOfflineButton() throws Exception {
        WebElement downloadOfflineButton = driver.findElement(By.xpath(cust.getProperty("downloadOfflineButton")));
        waitForElement(downloadOfflineButton, ElementsName.Download_Offline_Button);
        clickOn(downloadOfflineButton, ElementsName.Download_Offline_Button);
        addLog(Status.INFO, "Clicked on Download Offline button.");
        waitFor(3000);
    }

    public void clickButtonAndWaitForLoadingIcon() throws Exception {
        // Locate the button element
        clickDownloadOfflineButton();
        int waitTime = 10;
        // Wait for the loading icon to appear
        waitFor(5000);
        while (isLoadingIconPresent(By.xpath(cust.getProperty("loadingIcon")), 10)) {
            // If loading icon is still present, increase wait time by 10 seconds
            waitTime += 10;
        }
    }

    public String getDownloadSuccessMessage() throws Exception {

        waitFor(5000);
        WebElement successDownloadMessage = driver.findElement(By.xpath(cust.getProperty("successDownloadMessage")));
        waitForElement(successDownloadMessage, ElementsName.SuccessServiceOrderMessage);
        String successString = successDownloadMessage.getText();
        return successString;
    }

    public void clickOkButton() throws Exception {
        waitFor(5000);
        WebElement okButtonForSuccessDownload = driver.findElement(By.xpath(cust.getProperty("okButtonForSuccessDownload")));
        waitForElement(okButtonForSuccessDownload, ElementsName.Ok_Button_Download_Offline);
        clickOn(okButtonForSuccessDownload, ElementsName.Ok_Button_Download_Offline);
        addLog(Status.INFO, "Clicked on Ok button on Download offline popup");
        waitFor(5000);
    }

    public void clickOnBackButton() throws Exception {

        waitFor(3000);
        WebElement backButtonDashBoard = driver.findElement(By.xpath(cust.getProperty("backButtonDashBoard")));
        waitFor(2000);
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button");

    }

    public void clickBarcodeScanButton() throws Exception {
        WebElement barcodeScanBtn = driver.findElement(By.id(cust.getProperty("barcodeScanBtn")));
        waitForElement(barcodeScanBtn, ElementsName.Barcode_Scan_Button);
        clickOn(barcodeScanBtn, ElementsName.Barcode_Scan_Button);
        addLog(Status.INFO, "Clicked  barcode scan Button");
        waitFor(5000);
    }

    public String getBarcodeNumberUpdateMsg() {
        WebElement barcodeUpdateMsg = driver.findElement(By.id(cust.getProperty("barcodeUpdateMsg")));
        waitForElement(barcodeUpdateMsg, ElementsName.Barcode_update_msg);
        return barcodeUpdateMsg.getText();

    }

    public void clickBarcodeUpdatePopupOkButton() throws Exception {
        WebElement barcodeUpdateMsgOkBtn = driver.findElement(By.id(cust.getProperty("barcodeUpdateMsgOkBtn")));
        waitForElement(barcodeUpdateMsgOkBtn, ElementsName.Barcode_Update_Msg_Ok_Btn);
        clickOn(barcodeUpdateMsgOkBtn, ElementsName.Barcode_Update_Msg_Ok_Btn);
        addLog(Status.INFO, "Clicked  barcode scan Button");
        waitFor(5000);
    }

}
