package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class EquipmentDetailScreen extends BaseScreen {
    CustomerConfiguration customerConfiguration;
    SoftAssert softAssert;

    public EquipmentDetailScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
        customerConfiguration = new CustomerConfiguration();
        softAssert = new SoftAssert();
    }


    public void clickActionButton() throws Exception {
        WebElement actionButton = waitForElementWithID(cust.getProperty("actionButton"), ElementsName.Action_button);
//        waitForElement(actionButton, ElementsName.Action_button);
        clickOn(actionButton, ElementsName.Action_button);
        addLog(Status.INFO, "Clicked on action button.");
        waitFor(4000);
    }

    public void checkActionBtnDisplayed() throws Exception {
        WebElement actionButton = waitForElementWithID(cust.getProperty("actionButton"), ElementsName.Action_button);
//        waitForElement(actionButton, ElementsName.Action_button);
        actionButton.isDisplayed();
    }

    public String getOwnershipStatus() {
        WebElement ownerShipStatusText = driver.findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return ownerShipStatusText.getText();

    }

    public boolean checkAutoRentReadyToggle() {
        try {
            WebElement rentReadyToggle = driver.findElement(By.id(cust.getProperty("rentReadyToggle")));
            return rentReadyToggle.isDisplayed();
        } catch (Exception e) {
            System.out.println("Auto rent ready toggle is not present");
            return false;
        }


    }

    public boolean isRentReadyToggleDisplayed() throws Exception {

        int maxScrollAttempts = 2;
        int attempt = 0;

        while (attempt < maxScrollAttempts) {
            try {
                WebElement rentReadyToggle = driver.findElement(By.id(cust.getProperty("rentReadyToggle")));
                if (rentReadyToggle.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException e) {
                addLog(Status.INFO, "Rent ready Toggle is not displayed, scrolling...");
            }

            scrollToLastElement();
            waitFor(2000);
            attempt++;
        }
        addLog(Status.INFO, "Rent ready Toggle is not displayed after scrolling");
        return false;
    }

    public boolean checkRentReadyToggleIsDisabled() {
        try {
            WebElement disabledRentReadyToggle = driver.findElement(By.id(cust.getProperty("rentReadyToggle")));
            return !disabledRentReadyToggle.isEnabled();
        } catch (Exception e) {
            System.out.println("Rent ready toggle is not disabled");
            addLog(Status.FAIL, "Rent ready toggle is not disabled");
            return false;
        }
    }

    public boolean checkRentReadyToggleIsEnabled() {
        try {
            WebElement enabledRentReadyToggle = driver.findElement(By.id(cust.getProperty("rentReadyToggle")));
            return enabledRentReadyToggle.isEnabled();
        } catch (Exception e) {
            System.out.println("Rent ready toggle is not disabled");
            return false;
        }
    }

    public String getRentalLineStatus() {
        WebElement rentalLineStatusText = driver.findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return rentalLineStatusText.getText();

    }


    public void clickDownloadOfflineButton() throws Exception {
        WebElement downloadOfflineButton = waitForElementWithXPATH(cust.getProperty("downloadOfflineButton"), ElementsName.Download_Offline_Button);
//        waitForElement(downloadOfflineButton, ElementsName.Download_Offline_Button);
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
        WebElement successDownloadMessage = waitForElementWithXPATH(cust.getProperty("successDownloadMessage"), ElementsName.SuccessServiceOrderMessage);
//        waitForElement(successDownloadMessage, ElementsName.SuccessServiceOrderMessage);
        String successString = successDownloadMessage.getText();
        return successString;
    }

    public void clickOkButton() throws Exception {
        waitFor(5000);
        WebElement okButtonForSuccessDownload = waitForElementWithXPATH(cust.getProperty("okButtonForSuccessDownload"), ElementsName.Ok_Button_Download_Offline);
//        waitForElement(okButtonForSuccessDownload, ElementsName.Ok_Button_Download_Offline);
        clickOn(okButtonForSuccessDownload, ElementsName.Ok_Button_Download_Offline);
        addLog(Status.INFO, "Clicked on Ok button on Download offline popup");
        waitFor(5000);
    }

    public void clickOnBackButton() throws Exception {

        waitFor(3000);
        WebElement backButtonDashBoard = driver.findElement(By.xpath(cust.getProperty("backButtonDashBoard")));
//        waitFor(2000);
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button");

    }

    public void clickBarcodeScanButton() throws Exception {
        WebElement barcodeScanBtn = waitForElementWithID(cust.getProperty("barcodeScanBtn"), ElementsName.Barcode_Scan_Button);
//        waitForElement(barcodeScanBtn, ElementsName.Barcode_Scan_Button);
        clickOn(barcodeScanBtn, ElementsName.Barcode_Scan_Button);
        addLog(Status.INFO, "Clicked  barcode scan Button");
//        waitFor(5000);
    }

    public String getBarcodeNumberUpdateMsg() {
        WebElement barcodeUpdateMsg = waitForElementWithID(cust.getProperty("barcodeUpdateMsg"), ElementsName.Barcode_update_msg);
//        waitForElement(barcodeUpdateMsg, ElementsName.Barcode_update_msg);
        return barcodeUpdateMsg.getText();

    }

    public void clickBarcodeUpdatePopupOkButton() throws Exception {
        WebElement barcodeUpdateMsgOkBtn = waitForElementWithID(cust.getProperty("barcodeUpdateMsgOkBtn"), ElementsName.Barcode_Update_Msg_Ok_Btn);
//        waitForElement(barcodeUpdateMsgOkBtn, ElementsName.Barcode_Update_Msg_Ok_Btn);
        clickOn(barcodeUpdateMsgOkBtn, ElementsName.Barcode_Update_Msg_Ok_Btn);
        addLog(Status.INFO, "Clicked  barcode scan Button");
//        waitFor(5000);
    }

    public void clickEquipmentHistoryIcon() throws Exception {
//        waitFor(1000);
        WebElement equipmentHistoryIcon = waitForElementWithID(cust.getProperty("equipmentHistoryIcon"), ElementsName.Equipment_History_Icon);
        clickOn(equipmentHistoryIcon, ElementsName.Equipment_History_Icon);
//        waitFor(4000);
    }

    public void checkUpdateRentalLineStatus(String initialRentalLineStatus) throws Exception {
//        if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
//            scrollToLastElement();
//            softAssertion(getOwnershipStatus(), initialRentalLineStatus, "Rental Line Status is not updated, as expected", "Failed, Rental Line status is updated", softAssert);
//            System.out.println("Rental line status After Checkout : " + getOwnershipStatus());
//            scrollGesture("Model");
//        }

    }

    public Boolean isRentalContractDisplayed() throws Exception {
        int maxScrollAttempts = 2;
        int attempt = 0;

        while (attempt < maxScrollAttempts) {
            try {
                WebElement rentalContract = waitForElementWithXPATH(cust.getProperty("rentalContract"), ElementsName.Rental_Contract);
//                waitForElement(rentalContract, ElementsName.Rental_Contract);
                if (rentalContract.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException e) {
                addLog(Status.INFO, "Rental Contract is not displayed, scrolling...");
            }
            scrollToLastElement();
            waitFor(2000);
            attempt++;
        }
        addLog(Status.INFO, "Rental Contract is not displayed after scrolling");
        return false;
    }


    public Boolean isRentalLineStatusDisplayed() throws Exception {

        int maxScrollAttempts = 2;
        int attempt = 0;

        while (attempt < maxScrollAttempts) {
            try {
                WebElement rentalLineStatusDisplayed = waitForElementWithXPATH(cust.getProperty("rentalLineStatus"), ElementsName.Rental_Line_Status);
//                waitForElement(rentalLineStatusDisplayed, ElementsName.Rental_Line_Status);
                if (rentalLineStatusDisplayed.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException e) {
                addLog(Status.INFO, "Rental Line Status is not displayed, scrolling...");
            }
            scrollToLastElement();
//            waitFor(2000);
            attempt++;
        }
        addLog(Status.INFO, "Rental Line Status is not displayed after scrolling");
        return false;

    }


}
