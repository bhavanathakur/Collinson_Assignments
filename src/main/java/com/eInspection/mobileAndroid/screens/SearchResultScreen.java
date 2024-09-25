package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchResultsScreen extends BaseScreen {


    public SearchResultsScreen() {
        super();
    }

    public void clickBackBtn() throws Exception {
        WebElement backBtn = driver.findElement(By.id(cust.getProperty("backBtn")));
        waitForElement(backBtn);
        clickOn(backBtn, ElementsName.Back_btn);
        addLog(Status.INFO, "Clicked Back button");
    }


    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = driver.findElement(By.id(cust.getProperty("hamburgerMenu")));
        waitForElement(hamburgerMenu);
        clickOn(hamburgerMenu, ElementsName.Cycle_count_Hamburger_Menu);
        addLog(Status.INFO, "Clicked hamburger menu button");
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

    public void selectFirstEntry() {


    }


}
