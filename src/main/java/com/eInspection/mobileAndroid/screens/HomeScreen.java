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
        clickOn(serialSearchTab,ElementsName.Serial_Search_Tab);
        addLog(Status.INFO,"Clicked Serial Search tab");
        waitFor(2000);
    }

    public void enterSearchText(String searchText) throws Exception {
        WebElement search = driver.findElement(By.id(cust.getProperty("search")));
        waitForElement(search);
        clickOn(search,ElementsName.Search);
        sendKeys(search,searchText,ElementsName.Search);
        addLog(Status.INFO,"Entered Search Text");
        waitFor(4000);
    }

    public Boolean isSerialNumberUnavailable() throws Exception{
        WebElement searchResult = driver.findElement(By.xpath(cust.getProperty("searchResult")));
        waitForElement(searchResult);
        return searchResult.isDisplayed();
    }

    public void addEquipmentWithSerialNumber() throws Exception{
        WebElement addNewEquipmentRadioButton = driver.findElement(By.id(cust.getProperty("addNewEquipmentRadioButton")));
        waitForElement(addNewEquipmentRadioButton);
        clickOn(addNewEquipmentRadioButton,ElementsName.Add_New_Equipment_Radio_Button);
        addLog(Status.INFO,"Clicked add New Equipment Radio Button.");
        waitFor(4000);
    }

    public void clickUnitSearch() throws Exception {
        WebElement unitSearchTab = driver.findElement(By.xpath(cust.getProperty("unitSearchTab")));
        waitForElement(unitSearchTab);
        clickOn(unitSearchTab,ElementsName.Unit_Search_Tab);
        addLog(Status.INFO,"Clicked Unit Search tab");
        waitFor(2000);
    }

    public void enterUnitSearchText(String unitSearchText) throws Exception {
        WebElement unitSearch = driver.findElement(By.id(cust.getProperty("search")));
        waitForElement(unitSearch);
        clickOn(unitSearch,ElementsName.Unit_Search_Text);
        sendKeys(unitSearch,unitSearchText,ElementsName.Unit_Search_Text);
        addLog(Status.INFO,"Entered Unit Search Text");
        waitFor(4000);
    }

    public void clickSearchedUnitNumber(String searchedUnit) throws Exception{
        String xpathTemplate = cust.getProperty("searchedUnitNumber");
        WebElement searchedUnitNumber = driver.findElement(By.xpath(String.format(xpathTemplate, searchedUnit)));
        waitForElement(searchedUnitNumber);
        clickOn(searchedUnitNumber, ElementsName.Searched_Unit_Number);
        waitFor(4000);
    }
}
