package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchResultScreen extends BaseScreen {


    public SearchResultScreen() {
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

    public void selectAddEquipmentRadioButton() throws Exception {
        WebElement addNewEquipmentRadioButton = driver.findElement(By.id(cust.getProperty("addNewEquipmentRadioButton")));
        waitForElement(addNewEquipmentRadioButton);
        clickOn(addNewEquipmentRadioButton, ElementsName.Add_New_Equipment_Radio_Button);
        addLog(Status.INFO, "Clicked add New Equipment Radio Button");
        waitFor(4000);
    }

    public void enterUnitSearchText(String unitSearchText) throws Exception {
        WebElement unitSearch = driver.findElement(By.id(cust.getProperty("search")));
        waitForElement(unitSearch);
        clickOn(unitSearch, ElementsName.Unit_Search_Text);
        sendKeys(unitSearch, unitSearchText, ElementsName.Unit_Search_Text);
        addLog(Status.INFO, "Entered Unit Search Text");
        waitFor(4000);
    }

    public void clickSearchedUnitNumber(String searchedUnit) throws Exception {
        String xpathTemplate = cust.getProperty("searchedUnitNumber");
        WebElement searchedUnitNumber = driver.findElement(By.xpath(String.format(xpathTemplate, searchedUnit)));
        waitForElement(searchedUnitNumber);
        clickOn(searchedUnitNumber, ElementsName.Searched_Unit_Number);
        waitFor(4000);
    }

    public String getBarcodeNumber(String barcode) {
        String xpathTemplate = cust.getProperty("barcodeNumber");
        WebElement barcodeNumber = driver.findElement(By.xpath(String.format(xpathTemplate, barcode)));
        String barcodeArr[] = barcodeNumber.getText().split(":");
        System.out.println(barcodeArr);
        return barcodeArr[1];
//        return barcodeNumber.getText();

    }

    public void clickFirstEntry() {
        WebElement firstEntry = driver.findElement(By.xpath(prop.getProperty("android.widget.LinearLayout[1]")));
        firstEntry.click();


    }

}
