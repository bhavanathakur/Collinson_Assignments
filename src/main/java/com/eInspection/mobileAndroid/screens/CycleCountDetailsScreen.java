package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CycleCountDetailsScreen extends BaseScreen {


    public CycleCountDetailsScreen() {
        super();
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = driver.findElement(By.id(cust.getProperty("backBtn")));
        waitForElement(backBtn, ElementsName.Cycle_count_details_back_btn);
        clickOn(backBtn, ElementsName.Cycle_count_details_back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu, ElementsName.Cycle_count_details_Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Cycle_count_details_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu ");
    }

    public void clickFirstRecord() throws Exception {
        List<WebElement> cycleCountRecords = driver.findElements(By.xpath("//android.widget.TextView[contains(@text,'Mfg')]"));
        waitForElement(cycleCountRecords.get(0), ElementsName.Cycle_count_details_first_record);
        clickOn(cycleCountRecords.get(0), ElementsName.Cycle_count_details_first_record);
        addLog(Status.INFO, "Clicked first record on cycle count details screen");
    }


}
