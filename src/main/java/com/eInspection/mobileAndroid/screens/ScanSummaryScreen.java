package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class ScanSummaryScreen extends BaseScreen {


    public ScanSummaryScreen() {
        super();
    }

    public void clickSubmitScanBtn() throws Exception {
        try {
            WebElement submitScanBtn = waitForElementWithID(cust.getProperty("submitScanBtn"), ElementsName.Submit_scan_btn);
//        waitForElement(submitScanBtn, ElementsName.Submit_scan_btn);
            clickOn(submitScanBtn, ElementsName.Submit_scan_btn);
            addLog(Status.INFO, "Clicked submit scan button");

        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Submit scan button not displayed");
        }

    }

    public void clickClearAllBtn() throws Exception {
        WebElement clearAllBtn = waitForElementWithID(cust.getProperty("clearAllBtn"), ElementsName.Clear_all_btn);
//        waitForElement(clearAllBtn, ElementsName.Clear_all_btn);
        clickOn(clearAllBtn, ElementsName.Clear_all_btn);
        addLog(Status.INFO, "Clicked clear all button");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Submit_scan_Hamburger_Menu);
//        waitForElement(hamburgerMenu, ElementsName.Submit_scan_Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Submit_scan_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu ");
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = waitForElementWithID(cust.getProperty("backBtn"), ElementsName.Submit_scan_back_btn);
//        waitForElement(backBtn, ElementsName.Submit_scan_back_btn);
        clickOn(backBtn, ElementsName.Submit_scan_back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }

    public String getToastSuccessMessage() throws Exception {
        WebElement itemSubmittedToast = driver.findElement(By.xpath(cust.getProperty("itemSubmittedToast")));
        System.out.println(itemSubmittedToast.getText());
        return itemSubmittedToast.getText();
    }

}
