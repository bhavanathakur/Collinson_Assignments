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
        WebElement screenTitle = driver.findElement(By.id(cust.getProperty("screenTitle")));
        waitForElement(screenTitle);
        System.out.println(screenTitle);
        return screenTitle.getText();

    }

    public void clickSerialSearch() throws Exception {
        WebElement serialSearchTab = driver.findElement(By.xpath(cust.getProperty("serialSearchTab")));
        waitForElement(serialSearchTab);
        clickOn(serialSearchTab, ElementsName.Serial_Search_Tab);
        addLog(Status.INFO, "Clicked Serial Search tab");
        waitFor(2000);
    }

    public void clickBarcodeScan() throws Exception {
        WebElement barcodeScan = driver.findElement(By.xpath(cust.getProperty("barcodeScan")));
        waitForElement(barcodeScan);
        clickOn(barcodeScan, ElementsName.Barcode_Scan_tab);
        addLog(Status.INFO, "Clicked Barcode Scan tab");
        waitFor(2000);
    }

    public void clickCustomerSearch() throws Exception {
        WebElement customerSearch = driver.findElement(By.xpath(cust.getProperty("customerSearch")));
        waitForElement(customerSearch);
        clickOn(customerSearch, ElementsName.Customer_Name_tab);
        addLog(Status.INFO, "Clicked Customer name search tab");
        waitFor(2000);
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu);
        clickOn(hamburgerMenu, ElementsName.Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu on home screen");
        waitFor(2000);
    }

    public void enterSearchText(String searchText) throws Exception {
        WebElement search = driver.findElement(By.id(cust.getProperty("search")));
        waitForElement(search);
        clickOn(search, ElementsName.Search);
        sendKeys(search, searchText, ElementsName.Search);
        addLog(Status.INFO, "Entered Search Text");
        waitFor(4000);
    }

    public Boolean isSerialNumberUnavailable() throws Exception {
        WebElement searchResult = driver.findElement(By.xpath(cust.getProperty("searchResult")));
        waitForElement(searchResult);
        return searchResult.isDisplayed();
    }

    public void addEquipmentWithSerialNumber() throws Exception {
        WebElement addNewEquipmentRadioButton = driver.findElement(By.id(cust.getProperty("addNewEquipmentRadioButton")));
        waitForElement(addNewEquipmentRadioButton);
        clickOn(addNewEquipmentRadioButton, ElementsName.Add_New_Equipment_Radio_Button);
        addLog(Status.INFO, "Clicked add New Equipment Radio Button");
        waitFor(4000);
    }

}
