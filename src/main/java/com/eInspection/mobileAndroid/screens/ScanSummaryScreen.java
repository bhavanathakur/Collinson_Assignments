package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ScanSummaryScreen extends BaseScreen {


    public ScanSummaryScreen() {
        super();
    }

    public void clickSubmitScanBtn() throws Exception {
        WebElement submitScanBtn = driver.findElement(By.id(cust.getProperty("submitScanBtn")));
        waitForElement(submitScanBtn);
        clickOn(submitScanBtn, ElementsName.Submit_scan_btn);
        addLog(Status.INFO, "Clicked submit scan button");
    }

    public void clickClearAllBtn() throws Exception {
        WebElement clearAllBtn = driver.findElement(By.id(cust.getProperty("clearAllBtn")));
        waitForElement(clearAllBtn);
        clickOn(clearAllBtn, ElementsName.Clear_all_btn);
        addLog(Status.INFO, "Clicked clear all button");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu);
        clickOn(hamburgerMenu, ElementsName.Submit_scan_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu ");
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = driver.findElement(By.id(cust.getProperty("backBtn")));
        waitForElement(backBtn);
        clickOn(backBtn, ElementsName.Submit_scan_back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }

    public String getToastSuccessMessage() throws Exception {
        WebElement itemSubmittedToast = driver.findElement(By.xpath(cust.getProperty("itemSubmittedToast")));
        System.out.println(itemSubmittedToast.getText());
        return itemSubmittedToast.getText();
    }

}
