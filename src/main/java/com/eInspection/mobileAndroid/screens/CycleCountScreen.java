package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CycleCountScreen extends BaseScreen {


    public CycleCountScreen() {
        super();
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = driver.findElement(By.id(cust.getProperty("backBtn")));
        waitForElement(backBtn, ElementsName.Back_btn);
        clickOn(backBtn, ElementsName.Back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }

    public void clickSingleScanTab() throws Exception {
        WebElement singleScanTab = driver.findElement(By.xpath(cust.getProperty("singleScanTab")));
        waitForElement(singleScanTab, ElementsName.Single_Scan_Tab);
        clickOn(singleScanTab, ElementsName.Single_Scan_Tab);
        addLog(Status.INFO, "Clicked single scan tab");
    }

    public void clickMultipleScanTab() throws Exception {
        WebElement multipleScanTab = driver.findElement(By.xpath(cust.getProperty("multipleScanTab")));
        waitForElement(multipleScanTab, ElementsName.Multiple_Scan_Tab);
        clickOn(multipleScanTab, ElementsName.Multiple_Scan_Tab);
        addLog(Status.INFO, "Clicked Multiple scan tab");
    }

    public void enterSerialNumber(String serial_number) throws Exception {
        WebElement serialNumberTextBox = driver.findElement(By.id(cust.getProperty("serialNumberTextBox")));
        waitForElement(serialNumberTextBox, ElementsName.Serial_number_textbox);
        clickOn(serialNumberTextBox, ElementsName.Serial_number_textbox);
        sendKeys(serialNumberTextBox, serial_number, ElementsName.Serial_number_textbox);
        waitFor(1000);
        addLog(Status.INFO, "Serial number entered");
    }

    public void enterSerialNoMultiTextbox(String serial_number) throws Exception {
        WebElement serialNumberMultiTextBox = driver.findElement(By.id(cust.getProperty("serialNumberMultiTextBox")));
        waitForElement(serialNumberMultiTextBox, ElementsName.Serial_number_multiple_textbox);
        clickOn(serialNumberMultiTextBox, ElementsName.Serial_number_multiple_textbox);
        sendKeys(serialNumberMultiTextBox, serial_number, ElementsName.Serial_number_multiple_textbox);
        waitFor(1000);
        addLog(Status.INFO, "Serial number entered");
    }

    public void clickGoBtn() throws Exception {
        WebElement goBtn = driver.findElement(By.id(cust.getProperty("goBtn")));
        waitForElement(goBtn, ElementsName.Go_btn);
        clickOn(goBtn, ElementsName.Go_btn);
        addLog(Status.INFO, "Clicked Go Button");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu, ElementsName.Cycle_count_Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Cycle_count_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu button");
    }

    public void clickFinishScanBtn() throws Exception {
        WebElement finishScanBtn = driver.findElement(By.xpath(cust.getProperty("finishScanBtn")));
        waitForElement(finishScanBtn, ElementsName.Finish_scan_btn);
        clickOn(finishScanBtn, ElementsName.Finish_scan_btn);
        addLog(Status.INFO, "Clicked finish scan button");
    }

    public String getToastSuccessMessage() throws Exception {
        WebElement itemCountedToast = driver.findElement(By.xpath(cust.getProperty("itemCountedToast")));
        System.out.println(itemCountedToast.getText());
        return itemCountedToast.getText();
    }


}
