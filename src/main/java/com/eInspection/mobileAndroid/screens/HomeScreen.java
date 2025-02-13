package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomeScreen extends BaseScreen {


    public HomeScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public String getScreenTitle() {
//        WebElement screenTitle = waitForElementWithID(cust.getProperty("screenTitle")));
        WebElement screenTitle = waitForElementWithID(cust.getProperty("screenTitle"), ElementsName.Sreen_Title);
        System.out.println(screenTitle);
        return screenTitle.getText();

    }

    public void clickSerialSearch() throws Exception {
//        WebElement serialSearchTab = waitForElementWithXPATH(cust.getProperty("serialSearchTab")));
        WebElement serialSearchTab = waitForElementWithXPATH(cust.getProperty("serialSearchTab"), ElementsName.Serial_Search_Tab);
        clickOn(serialSearchTab, ElementsName.Serial_Search_Tab);
        addLog(Status.INFO, "Clicked Serial Search tab");
        waitFor(2000);
    }


    public void clickUnitSearch() throws Exception {
//        waitFor(3000);
//        WebElement unitSearchTab = waitForElementWithXPATH(cust.getProperty("unitSearchTab")));
        WebElement unitSearchTab = waitForElementWithXPATH(cust.getProperty("unitSearchTab"), ElementsName.Unit_Search_Tab);
        clickOn(unitSearchTab, ElementsName.Unit_Search_Tab);
        addLog(Status.INFO, "Clicked Unit Search tab");
//        waitFor(2000);
    }


    public void clickBarcodeScan() throws Exception {
//        WebElement barcodeScan = waitForElementWithXPATH(cust.getProperty("barcodeScan")));
        WebElement barcodeScan = waitForElementWithXPATH(cust.getProperty("barcodeScan"), ElementsName.Barcode_Scan_tab);
        clickOn(barcodeScan, ElementsName.Barcode_Scan_tab);
        addLog(Status.INFO, "Clicked Barcode Scan tab");
//        waitFor(2000);
    }

//    public void clickCustomerSearch() throws Exception {
//        WebElement customerSearch = waitForElementWithXPATH(cust.getProperty("customerSearch")));
//        waitForElement(customerSearch);
//        clickOn(customerSearch, ElementsName.Customer_Name_tab);
//        addLog(Status.INFO, "Clicked Customer name search tab");
//        waitFor(2000);
//    }

    public void clickHamburgerMenu() throws Exception {
//        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu")));
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu on home screen");
//        waitFor(2000);
    }


}
