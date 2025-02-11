package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HamburgerMenuScreen extends BaseScreen {

    public HamburgerMenuScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickHamburgerMenu() throws Exception {
        waitFor(2000);
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu, ElementsName.Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Hamburger_Menu);
        waitFor(3000);
    }

    public void clickAddEquipmentTab() throws Exception {
        WebElement addEquipmentTab = driver.findElement(By.xpath(cust.getProperty("addEquipmentTab")));
        waitForElement(addEquipmentTab, ElementsName.Add_Equipment_Tab);
        clickOn(addEquipmentTab, ElementsName.Add_Equipment_Tab);
        waitFor(5000);
    }

    public void clickInProgressTab() throws Exception {
        WebElement inProgressTab = driver.findElement(By.id(cust.getProperty("inProgressTab")));
        waitForElement(inProgressTab, ElementsName.In_Progress_Tab);
        clickOn(inProgressTab, ElementsName.In_Progress_Tab);
        addLog(Status.INFO, "Clicked on inprogress tab");
        waitFor(6000);
    }

    public void clickCycleCountTab() throws Exception {

        WebElement cycleCountTab = driver.findElement(By.id(cust.getProperty("cycleCountTab")));
        waitForElement(cycleCountTab, ElementsName.Cycle_Count_Tab);
        clickOn(cycleCountTab, ElementsName.Cycle_Count_Tab);
        waitFor(3000);
    }

    public void clickHomeTab() throws Exception {

        WebElement homeTab = driver.findElement(By.id(cust.getProperty("homeTab")));
        waitForElement(homeTab, ElementsName.Home_Tab);
        clickOn(homeTab, ElementsName.Home_Tab);
        waitFor(3000);
    }

    public void clickCollectDiagnosticsBtn() throws Exception {

        WebElement collectDiagnosticBtn = driver.findElement(By.xpath(cust.getProperty("collectDiagnosticBtn")));
        waitForElement(collectDiagnosticBtn, ElementsName.Collect_Diagnostics_Btn);
        clickOn(collectDiagnosticBtn, ElementsName.Collect_Diagnostics_Btn);
        waitFor(3000);
    }

    public String getInprogressActivityCounter() throws Exception {
        WebElement inprogressActivityCounter = driver.findElement(By.id(cust.getProperty("inprogressActivityCounter")));
        waitForElement(inprogressActivityCounter, ElementsName.In_Progress_Activity_Counter);
        return inprogressActivityCounter.getText();
    }

}
