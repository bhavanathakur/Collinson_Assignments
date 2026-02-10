package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ScanBarcodeScreen extends BaseScreen {
    public ScanBarcodeScreen() {
        super();
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = waitForElementWithID(cust.getProperty("backBtn"), ElementsName.Barcode_scan_back_btn);
        clickOn(backBtn, ElementsName.Barcode_scan_back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }

    public void enterBarcodeNumber(String barcode_number) throws Exception {
        WebElement barcodeNumberTextBox = waitForElementWithXPATH(cust.getProperty("barcodeValueElement"), ElementsName.Barcode_scan_textbox);
        clickOn(barcodeNumberTextBox, ElementsName.Barcode_scan_textbox);
        sendKeys(barcodeNumberTextBox, barcode_number, ElementsName.Barcode_scan_textbox);
        addLog(Status.INFO, "Barcode number entered");
    }

    public void enterUpdatedBarcodeNumber(String barcode_number) throws Exception {
        WebElement barcodeNumberTextBox = waitForElementWithID(cust.getProperty("barcodeNumberTextBox"), ElementsName.Barcode_scan_textbox);
        clickOn(barcodeNumberTextBox, ElementsName.Barcode_scan_textbox);
        sendKeys(barcodeNumberTextBox, barcode_number, ElementsName.Barcode_scan_textbox);
        addLog(Status.INFO, "Barcode number entered");
    }

    public void clickGoBtn() throws Exception {
        WebElement goBtn = waitForElementWithID(cust.getProperty("goBtnBarcodeNumber"), ElementsName.Barcode_scan_go_btn);
        clickOn(goBtn, ElementsName.Barcode_scan_go_btn);
        addLog(Status.INFO, "Clicked Go Button");
    }

    public void clickGoButton() throws Exception {
        WebElement goBtn = waitForElementWithID(cust.getProperty("goBtn"), ElementsName.Barcode_scan_go_btn);
        clickOn(goBtn, ElementsName.Barcode_scan_go_btn);
        addLog(Status.INFO, "Clicked Go Button");
    }

    public String getNextBarcode(String barcode) throws Exception {
        try {
            if (barcode == null || barcode.trim().isEmpty() ||
                    barcode.equalsIgnoreCase("NA") || barcode.equalsIgnoreCase("N/A")) {
                return "BAR-05";
            }

            String[] parts = barcode.split("-");
            if (parts.length < 2) return "BAR-05";

            int number = Integer.parseInt(parts[1]);
            return parts[0] + "-" + (number + 1);
        } catch (Exception e) {
            return "BAR-05";
        }
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Barcode_scan_Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Barcode_scan_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu button");
    }

    public void clickGoBtnScanBarcode() throws Exception {
        WebElement goBtnScanBarcode = waitForElementWithID(cust.getProperty("goBtnBarcodeNumber"), ElementsName.Barcode_scan_go_btn);
        clickOn(goBtnScanBarcode, ElementsName.Barcode_scan_go_btn);
        addLog(Status.INFO, "Clicked Go Button on scan barcode number");
    }

    public void enterBarcodeScanNumber(String barcode_number) throws Exception {
        WebElement scanBarcodeText = waitForElementWithID(cust.getProperty("scanBarcodeNumber"), ElementsName.Barcode_scan_textbox);
        clickOn(scanBarcodeText, ElementsName.Barcode_scan_textbox);
        sendKeys(scanBarcodeText, barcode_number, ElementsName.Barcode_scan_textbox);
        addLog(Status.INFO, "Barcode number entered");
    }

    public void clickConfirmationPopupYesBtn() throws Exception {
        WebElement yesBtnPopup = waitForElementWithID(cust.getProperty("yesBtnPopup"), ElementsName.Popup_yes_Btn_Barcode_Scan);
        clickOn(yesBtnPopup, ElementsName.Popup_yes_Btn_Barcode_Scan);
        addLog(Status.INFO, "Clicked yes Button on confirmation popup.");
    }

    public void clickConfirmationPopupNoBtn() throws Exception {
        WebElement yesBtnPopup = waitForElementWithID(cust.getProperty("noBtnPopup"), ElementsName.Popup_no_Btn_Barcode_Scan);
        clickOn(yesBtnPopup, ElementsName.Popup_no_Btn_Barcode_Scan);
        addLog(Status.INFO, "Clicked no Button on confirmation popup.");
    }
}
