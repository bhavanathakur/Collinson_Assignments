package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomeScreen extends BaseScreen {
    public HomeScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public String getScreenTitle() {
        WebElement screenTitle = waitForElementWithID(cust.getProperty("screenTitle"), ElementsName.Sreen_Title);
        System.out.println(screenTitle);
        return screenTitle.getText();
    }

    public void clickSerialSearch() throws Exception {
        WebElement serialSearchTab = waitForElementWithXPATH(cust.getProperty("serialSearchTab"), ElementsName.Serial_Search_Tab);
        clickOn(serialSearchTab, ElementsName.Serial_Search_Tab);
        addLog(Status.INFO, "Clicked Serial Search tab");
        waitFor(2000);
    }

    public void clickUnitSearch() throws Exception {
        WebElement unitSearchTab = waitForElementWithXPATH(cust.getProperty("unitSearchTab"), ElementsName.Unit_Search_Tab);
        clickOn(unitSearchTab, ElementsName.Unit_Search_Tab);
        addLog(Status.INFO, "Clicked Unit Search tab");
    }

    public void clickCustomerSearch() throws Exception {
        WebElement customerSearchTab = waitForElementWithXPATH(cust.getProperty("customerSearchTab"), ElementsName.Customer_Search_Tab);
        clickOn(customerSearchTab, ElementsName.Customer_Search_Tab);
        addLog(Status.INFO, "Clicked Customer Search tab");
    }
    public void clickBarcodeScan() throws Exception {
        WebElement barcodeScan = waitForElementWithXPATH(cust.getProperty("barcodeScan"), ElementsName.Barcode_Scan_tab);
        clickOn(barcodeScan, ElementsName.Barcode_Scan_tab);
        addLog(Status.INFO, "Clicked Barcode Scan tab");
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu on home screen");
    }




    public void get() throws Exception {
        WebElement imageBarcode = waitForElementWithXPATH(cust.getProperty("imageBarcode"), ElementsName.Image_Barcode);
        clickOn(imageBarcode, ElementsName.Image_Barcode);
        addLog(Status.INFO, "Clicked Image Barcode on Equipment Details Screen");
    }
}
