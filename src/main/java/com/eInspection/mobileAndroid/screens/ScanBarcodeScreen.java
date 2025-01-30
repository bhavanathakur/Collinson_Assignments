package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ScanBarcodeScreen extends BaseScreen {


    public ScanBarcodeScreen() {
        super();
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = driver.findElement(By.id(cust.getProperty("backBtn")));
        waitForElement(backBtn, ElementsName.Barcode_scan_back_btn);
        clickOn(backBtn, ElementsName.Barcode_scan_back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }


    public void enterBarcodeNumber(String barcode_number) throws Exception {
        WebElement barcodeNumberTextBox = driver.findElement(By.id(cust.getProperty("barcodeNumberTextBox")));
        waitForElement(barcodeNumberTextBox, ElementsName.Barcode_scan_textbox);
        clickOn(barcodeNumberTextBox, ElementsName.Barcode_scan_textbox);
        sendKeys(barcodeNumberTextBox, barcode_number, ElementsName.Barcode_scan_textbox);
        waitFor(1000);
        addLog(Status.INFO, "Barcode number entered");
    }


    public void clickGoBtn() throws Exception {
        WebElement goBtn = driver.findElement(By.id(cust.getProperty("goBtn")));
        waitForElement(goBtn, ElementsName.Barcode_scan_go_btn);
        clickOn(goBtn, ElementsName.Barcode_scan_go_btn);
        addLog(Status.INFO, "Clicked Go Button");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu, ElementsName.Barcode_scan_Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Barcode_scan_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu button");
    }

    public void clickGoBtnScanBarcode() throws Exception {
        WebElement goBtnScanBarcode = driver.findElement(By.id(cust.getProperty("goBtnBarcodeNumber")));
        waitForElement(goBtnScanBarcode, ElementsName.Barcode_scan_go_btn);
        clickOn(goBtnScanBarcode, ElementsName.Barcode_scan_go_btn);
        addLog(Status.INFO, "Clicked Go Button on scan barcode number");
    }

    public void enterBarcodeScanNumber(String barcode_number) throws Exception {
        WebElement scanBarcodeText = driver.findElement(By.id(cust.getProperty("scanBarcodeNumber")));
        waitForElement(scanBarcodeText, ElementsName.Barcode_scan_textbox);
        clickOn(scanBarcodeText, ElementsName.Barcode_scan_textbox);
        sendKeys(scanBarcodeText, barcode_number, ElementsName.Barcode_scan_textbox);
        waitFor(1000);
        addLog(Status.INFO, "Barcode number entered");
    }


    public void clickConfirmationPopupYesBtn() throws Exception {
        WebElement yesBtnPopup = driver.findElement(By.id(cust.getProperty("yesBtnPopup")));
        waitForElement(yesBtnPopup, ElementsName.Popup_yes_Btn_Barcode_Scan);
        clickOn(yesBtnPopup, ElementsName.Popup_yes_Btn_Barcode_Scan);
        addLog(Status.INFO, "Clicked yes Button on confirmation popup.");
    }

    public void clickConfirmationPopupNoBtn() throws Exception {
        WebElement yesBtnPopup = driver.findElement(By.id(cust.getProperty("noBtnPopup")));
        waitForElement(yesBtnPopup, ElementsName.Popup_no_Btn_Barcode_Scan);
        clickOn(yesBtnPopup, ElementsName.Popup_no_Btn_Barcode_Scan);
        addLog(Status.INFO, "Clicked no Button on confirmation popup.");
    }

}
