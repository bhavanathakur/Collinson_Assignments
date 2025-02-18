package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CycleCountScreen extends BaseScreen {


    public CycleCountScreen() {
        super();
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = waitForElementWithID(cust.getProperty("backBtn"), ElementsName.Back_btn);
//        waitForElement(backBtn, ElementsName.Back_btn);
        clickOn(backBtn, ElementsName.Back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }

    public void clickSingleScanTab() throws Exception {
        WebElement singleScanTab = waitForElementWithXPATH(cust.getProperty("singleScanTab"), ElementsName.Single_Scan_Tab);
//        waitForElement(singleScanTab, ElementsName.Single_Scan_Tab);
        clickOn(singleScanTab, ElementsName.Single_Scan_Tab);
        addLog(Status.INFO, "Clicked single scan tab");
    }

    public void clickMultipleScanTab() throws Exception {
        WebElement multipleScanTab = waitForElementWithXPATH(cust.getProperty("multipleScanTab"), ElementsName.Multiple_Scan_Tab);
//        waitForElement(multipleScanTab, ElementsName.Multiple_Scan_Tab);
        clickOn(multipleScanTab, ElementsName.Multiple_Scan_Tab);
        addLog(Status.INFO, "Clicked Multiple scan tab");
    }

    public void enterSerialNumber(String serial_number) throws Exception {
        WebElement serialNumberTextBox = waitForElementWithID(cust.getProperty("serialNumberTextBox"), ElementsName.Serial_number_textbox);
//        waitForElement(serialNumberTextBox, ElementsName.Serial_number_textbox);
        clickOn(serialNumberTextBox, ElementsName.Serial_number_textbox);
        sendKeys(serialNumberTextBox, serial_number, ElementsName.Serial_number_textbox);
//        waitFor(1000);
        addLog(Status.INFO, "Serial number entered");
    }

    public void enterSerialNoMultiTextbox(String serial_number) throws Exception {
        WebElement serialNumberMultiTextBox = waitForElementWithID(cust.getProperty("serialNumberMultiTextBox"), ElementsName.Serial_number_multiple_textbox);
//        waitForElement(serialNumberMultiTextBox, ElementsName.Serial_number_multiple_textbox);
        clickOn(serialNumberMultiTextBox, ElementsName.Serial_number_multiple_textbox);
        sendKeys(serialNumberMultiTextBox, serial_number, ElementsName.Serial_number_multiple_textbox);
//        waitFor(1000);
        addLog(Status.INFO, "Serial number entered");
    }

    public void clickGoBtn() throws Exception {
        WebElement goBtn = waitForElementWithID(cust.getProperty("goBtn"), ElementsName.Go_btn);
//        waitForElement(goBtn, ElementsName.Go_btn);
        clickOn(goBtn, ElementsName.Go_btn);
        addLog(Status.INFO, "Clicked Go Button");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Cycle_count_Hamburger_Menu);
//        waitForElement(hamburgerMenu, ElementsName.Cycle_count_Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Cycle_count_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu button");
    }

    public void clickFinishScanBtn() throws Exception {
        try {
            WebElement finishScanBtn = waitForElementWithXPATH(cust.getProperty("finishScanBtn"), ElementsName.Finish_scan_btn);
//        waitForElement(finishScanBtn, ElementsName.Finish_scan_btn);
            clickOn(finishScanBtn, ElementsName.Finish_scan_btn);
            addLog(Status.INFO, "Clicked finish scan button");

        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Finish scan button not displayed.");
        }


    }

    public String getToastSuccessMessage() throws Exception {
        try {
            WebElement itemCountedToast = driver.findElement(By.xpath(cust.getProperty("itemCountedToast")));
//        WebElement itemCountedToast = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(cust.getProperty("itemCountedToast"))));
            System.out.println(itemCountedToast.getText());
            return itemCountedToast.getText();

        } catch (NoSuchElementException e) {
            return "Toast message not displayed";
        }
//        catch (StaleElementReferenceException e) {
//            return "Toast message not displayed";
//        }

    }


}
