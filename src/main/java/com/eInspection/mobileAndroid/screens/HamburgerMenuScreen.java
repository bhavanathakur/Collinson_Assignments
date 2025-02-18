package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HamburgerMenuScreen extends BaseScreen {

    public HamburgerMenuScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickHamburgerMenu() throws Exception {
//        waitFor(2000);
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Hamburger_Menu);
//        waitForElement(hamburgerMenu, ElementsName.Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Hamburger_Menu);
//        waitFor(3000);
    }

    public void clickAddEquipmentTab() throws Exception {
        WebElement addEquipmentTab = waitForElementWithXPATH(cust.getProperty("addEquipmentTab"), ElementsName.Add_Equipment_Tab);
//        waitForElement(addEquipmentTab, ElementsName.Add_Equipment_Tab);
        clickOn(addEquipmentTab, ElementsName.Add_Equipment_Tab);
//        waitFor(5000);
    }

    public void clickInProgressTab() throws Exception {
        WebElement inProgressTab = waitForElementWithID(cust.getProperty("inProgressTab"), ElementsName.In_Progress_Tab);
//        waitForElement(inProgressTab, ElementsName.In_Progress_Tab);
        clickOn(inProgressTab, ElementsName.In_Progress_Tab);
        addLog(Status.INFO, "Clicked on inprogress tab");
//        waitFor(6000);
    }

    public void clickCycleCountTab() throws Exception {

        WebElement cycleCountTab = waitForElementWithID(cust.getProperty("cycleCountTab"), ElementsName.Cycle_Count_Tab);
//        waitForElement(cycleCountTab, ElementsName.Cycle_Count_Tab);
        clickOn(cycleCountTab, ElementsName.Cycle_Count_Tab);
//        waitFor(3000);
    }

    public void clickHomeTab() throws Exception {

        WebElement homeTab = waitForElementWithID(cust.getProperty("homeTab"), ElementsName.Home_Tab);
//        waitForElement(homeTab, ElementsName.Home_Tab);
        clickOn(homeTab, ElementsName.Home_Tab);
//        waitFor(3000);
    }

    public void clickCollectDiagnosticsBtn() throws Exception {

        WebElement collectDiagnosticBtn = waitForElementWithXPATH(cust.getProperty("collectDiagnosticBtn"), ElementsName.Collect_Diagnostics_Btn);
//        waitForElement(collectDiagnosticBtn, ElementsName.Collect_Diagnostics_Btn);
        clickOn(collectDiagnosticBtn, ElementsName.Collect_Diagnostics_Btn);
//        waitFor(3000);
    }

    public String getInprogressActivityCounter() throws Exception {
        try {
            WebElement inprogressActivityCounter = waitForElementWithID(cust.getProperty("inprogressActivityCounter"), ElementsName.In_Progress_Activity_Counter);
            //        waitForElement(inprogressActivityCounter, ElementsName.In_Progress_Activity_Counter);
            return inprogressActivityCounter.getText();
        } catch (NoSuchElementException e) {
            return "0";
        }


    }

}
