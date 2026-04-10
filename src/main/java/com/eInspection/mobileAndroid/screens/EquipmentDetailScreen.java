package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class EquipmentDetailScreen extends BaseScreen {
    CustomerConfiguration customerConfiguration;
    SoftAssert softAssert;

    public EquipmentDetailScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
        customerConfiguration = new CustomerConfiguration();
        softAssert = new SoftAssert();
    }

    public void clickDocumentManagement() throws Exception {
        WebElement documentManagement = waitForElementWithID(cust.getProperty("documentManagementTab"), ElementsName.documentManagement);
        clickOn(documentManagement, ElementsName.documentManagement);
        addLog(Status.INFO, "Clicked Document Management button on Equipment detail screen");

    }

    public void switchRentReady() {
        try {
            WebElement offToggle = waitForElementWithID( cust.getProperty("offButton"),ElementsName.Rent_Ready_Toggle);
            offToggle.click();
            addLog(Status.INFO, "✅ Toggled Rent Ready to ON");
            System.out.println("✅ Toggled Rent Ready to ON");
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "ℹ️ Rent Ready already ON");
            System.out.println("✅ Toggled Rent Ready to ON");
        }
    }

    public String getRentReadyValue(){

        WebElement rentReadyElement= waitForElementWithID(cust.getProperty("rentReadyValue"), ElementsName.Rent_Ready_Value);
        String rentReadyValue = rentReadyElement.getAttribute("checked");
        System.out.println("Rent ready value is : " + rentReadyValue);
        return  rentReadyValue;

    }

    public String getBarcodeValue() throws Exception {
       scrollGesture("Barcode #");
        WebElement barcodeValue = waitForElementWithXPATH(cust.getProperty("barcodeNumberTextBox"), ElementsName.Barcode_Code_Value);
        return  barcodeValue.getText();

    }
    public void clickImageBarCode() throws Exception {
        WebElement imageBarcode = waitForElementWithXPATH(cust.getProperty("imageBarcode"), ElementsName.Image_Barcode);
        clickOn(imageBarcode, ElementsName.Image_Barcode);
        addLog(Status.INFO, "Clicked Image Barcode on Equipment Details Screen");
    }

    public void clickActionButton() throws Exception {
        WebElement actionButton = waitForElementWithID(cust.getProperty("actionButton"), ElementsName.Action_button);
        clickOn(actionButton, ElementsName.Action_button);
        addLog(Status.INFO, "Clicked on action button.");
        waitFor(4000);
    }

    public void checkActionBtnDisplayed() throws Exception {
        WebElement actionButton = waitForElementWithID(cust.getProperty("actionButton"), ElementsName.Action_button);
        actionButton.isDisplayed();
    }

    public String getOwnershipStatus() throws Exception {
        waitFor(1000);
        WebElement ownerShipStatusText = getDriver().findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return ownerShipStatusText.getText();
    }

    public boolean checkAutoRentReadyToggle() {
        try {
            WebElement rentReadyToggle = getDriver().findElement(By.id(cust.getProperty("rentReadyToggle")));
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
                WebElement rentReadyToggle = getDriver().findElement(By.id(cust.getProperty("rentReadyToggle")));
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
            WebElement disabledRentReadyToggle = getDriver().findElement(By.id(cust.getProperty("rentReadyToggle")));
            return !disabledRentReadyToggle.isEnabled();
        } catch (Exception e) {
            System.out.println("Rent ready toggle is not disabled");
            addLog(Status.FAIL, "Rent ready toggle is not disabled");
            return false;
        }
    }

    public boolean checkRentReadyToggleIsEnabled() {
        try {
            WebElement enabledRentReadyToggle = getDriver().findElement(By.id(cust.getProperty("rentReadyToggle")));
            return enabledRentReadyToggle.isEnabled();
        } catch (Exception e) {
            System.out.println("Rent ready toggle is not disabled");
            return false;
        }
    }

    public String getRentalLineStatus() {
        WebElement rentalLineStatusText = getDriver().findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return rentalLineStatusText.getText();
    }

    public void clickDownloadOfflineButton() throws Exception {
        WebElement downloadOfflineButton = waitForElementWithXPATH(cust.getProperty("downloadOfflineButton"), ElementsName.Download_Offline_Button);
        clickOn(downloadOfflineButton, ElementsName.Download_Offline_Button);
        addLog(Status.INFO, "Clicked on Download Offline button.");
        waitFor(3000);
    }

    public void clickButtonAndWaitForLoadingIcon() throws Exception {
        clickDownloadOfflineButton();
        int waitTime = 10;
        waitFor(5000);
        while (isLoadingIconPresent(By.xpath(cust.getProperty("loadingIcon")), 10)) {
            waitTime += 10;
        }
    }

    public String getDownloadSuccessMessage() throws Exception {
        waitFor(5000);
        WebElement successDownloadMessage = waitForElementWithXPATH(cust.getProperty("successDownloadMessage"), ElementsName.SuccessServiceOrderMessage);
        String successString = successDownloadMessage.getText();
        return successString;
    }

    public boolean isSetNumberPresent() {
        WebElement setNoElement = waitForElementWithXPATH(cust.getProperty("setNo"), ElementsName.set_no);
        return  isElementPresent(setNoElement,ElementsName.set_no);

    }

    public boolean isPositionNumberPresent() {
        WebElement setNoElement = waitForElementWithXPATH(cust.getProperty("positionNo"), ElementsName.Position_no);
        return  isElementPresent(setNoElement,ElementsName.Position_no);

    }


    public void clickOkButton() throws Exception {
        waitFor(5000);
        WebElement okButtonForSuccessDownload = waitForElementWithXPATH(cust.getProperty("okButtonForSuccessDownload"), ElementsName.Ok_Button_Download_Offline);
        clickOn(okButtonForSuccessDownload, ElementsName.Ok_Button_Download_Offline);
        addLog(Status.INFO, "Clicked on Ok button on Download offline popup");
        waitFor(5000);
    }

    public void clickOnBackButton() throws Exception {
        waitFor(3000);
        WebElement backButtonDashBoard = getDriver().findElement(By.xpath(cust.getProperty("backButtonDashBoard")));
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button");
    }

    public void clickBarcodeScanButton() throws Exception {
        WebElement barcodeScanBtn = waitForElementWithID(cust.getProperty("barcodeScanBtn"), ElementsName.Barcode_Scan_Button);
        clickOn(barcodeScanBtn, ElementsName.Barcode_Scan_Button);
        addLog(Status.INFO, "Clicked  barcode scan Button");
    }

    public String getBarcodeNumberUpdateMsg() {
        WebElement barcodeUpdateMsg = waitForElementWithID(cust.getProperty("barcodeUpdateMsg"), ElementsName.Barcode_update_msg);
        return barcodeUpdateMsg.getText();
    }

    public void clickBarcodeUpdatePopupOkButton() throws Exception {
        WebElement barcodeUpdateMsgOkBtn = waitForElementWithID(cust.getProperty("barcodeUpdateMsgOkBtn"), ElementsName.Barcode_Update_Msg_Ok_Btn);
        clickOn(barcodeUpdateMsgOkBtn, ElementsName.Barcode_Update_Msg_Ok_Btn);
        addLog(Status.INFO, "Clicked  barcode scan Button");
    }

    public void clickEquipmentHistoryIcon() throws Exception {
        WebElement equipmentHistoryIcon = waitForElementWithID(cust.getProperty("equipmentHistoryIcon"), ElementsName.Equipment_History_Icon);
        clickOn(equipmentHistoryIcon, ElementsName.Equipment_History_Icon);
    }

    public void checkUpdateRentalLineStatus(String initialRentalLineStatus) throws Exception {
//        if ((customerConfiguration.updateRentContractLineToggle()).equals("OFF")) {
//            scrollToLastElement();
//            softAssertion(getOwnershipStatus(), initialRentalLineStatus, "Rental Line Status is not updated, as expected", "Failed, Rental Line status is updated", softAssert);
//            System.out.println("Rental line status After Checkout : " + getOwnershipStatus());
//            scrollGesture("Model");
//        }
    }
    public boolean isRentalContractDisplayed() throws Exception {
        int maxScrollAttempts = 3;

        for (int attempt = 1; attempt <= maxScrollAttempts; attempt++) {
            try {
                WebElement rentalContract = getDriver().findElement(By.xpath(cust.getProperty("rentalContract")));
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
                if (rentalLineStatusDisplayed.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException e) {
                addLog(Status.INFO, "Rental Line Status is not displayed, scrolling...");
            }
            scrollToLastElement();
            attempt++;
        }
        addLog(Status.INFO, "Rental Line Status is not displayed after scrolling");
        return false;
    }
}
