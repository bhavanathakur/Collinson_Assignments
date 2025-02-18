package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultScreen extends BaseScreen {

    public SearchResultScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void enterSearchText(String searchText) throws Exception {
        WebElement search = waitForElementWithID(cust.getProperty("search"), ElementsName.Search);
//        waitForElement(search, ElementsName.Search);
        clickOn(search, ElementsName.Search);
        sendKeys(search, searchText, ElementsName.Search);
        addLog(Status.INFO, "Entered Search Text");
        waitFor(4000);
    }

    public Boolean isSerialNumberUnavailable() throws Exception {
        WebElement searchResult = waitForElementWithXPATH(cust.getProperty("searchResult"), ElementsName.Search_Result);
//        waitForElement(searchResult, ElementsName.Search_Result);
        return searchResult.isDisplayed();
    }

    public void selectAddEquipmentRadioButton() throws Exception {
        WebElement addNewEquipmentRadioButton = waitForElementWithID(cust.getProperty("addNewEquipmentRadioButton"), ElementsName.Add_New_Equipment_Radio_Button);
//        waitForElement(addNewEquipmentRadioButton, ElementsName.Add_New_Equipment_Radio_Button);
        clickOn(addNewEquipmentRadioButton, ElementsName.Add_New_Equipment_Radio_Button);
        addLog(Status.INFO, "Clicked add New Equipment Radio Button.");
//        waitFor(4000);
    }


    public void enterUnitSearchText(String unitSearchText) throws Exception {
        WebElement unitSearch = waitForElementWithID(cust.getProperty("search"), ElementsName.Unit_Search_Text);
//        waitForElement(unitSearch, ElementsName.Unit_Search_Text);
        clickOn(unitSearch, ElementsName.Unit_Search_Text);
        sendKeys(unitSearch, unitSearchText, ElementsName.Unit_Search_Text);
        addLog(Status.INFO, "Entered Unit Search Text");
//        waitFor(4000);
    }

    public void clickSearchedUnitNumber(String searchedUnit) throws Exception {
//        waitFor(2000);
        String xpathTemplate = cust.getProperty("searchedUnitNumber");
        WebElement searchedUnitNumber = waitForElementWithXPATH(String.format(xpathTemplate, searchedUnit), ElementsName.Searched_Unit_Number);
//        waitFor(2000);
//        waitForElement(searchedUnitNumber, ElementsName.Searched_Unit_Number);
        clickOn(searchedUnitNumber, ElementsName.Searched_Unit_Number);
//        waitFor(6000);
    }

    public boolean isSearchedUnitNumberDisplayed(String searchedUnit) throws Exception {

        int maxScrollAttempts = 1;
        int attempt = 0;

        while (attempt < maxScrollAttempts) {
            try {
                String xpathTemplate = cust.getProperty("searchedUnitNumber");
                WebElement searchedUnitNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format(xpathTemplate, searchedUnit))));
//                waitForElement(searchedUnitNumber, ElementsName.Searched_Unit_Number);
                if (searchedUnitNumber.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException e) {
                addLog(Status.INFO, "Searched Unit is not displayed");
            } catch (TimeoutException e) {
                addLog(Status.INFO, "Searched Unit is not displayed");
            } catch (Exception e) {
                addLog(Status.INFO, "Searched Unit is not displayed");
            }

            waitFor(2000);
            attempt++;
        }
        addLog(Status.INFO, "Searched Unit is not displayed");
        return false;
    }


    public String getBarcodeNumber(String barcode) {
        String xpathTemplate = cust.getProperty("barcodeNumber");
        WebElement barcodeNumber = waitForElementWithXPATH(String.format(xpathTemplate, barcode), ElementsName.Barcode_Number);
        String barcodeArr[] = barcodeNumber.getText().split(": ");
        System.out.println(barcodeArr);
        return barcodeArr[1];
//        return barcodeNumber.getText();

    }

    public void clickFirstEntry() {
        WebElement firstEntry = driver.findElement(By.xpath(prop.getProperty("android.widget.LinearLayout[1]")));
        firstEntry.click();
    }

    public void enterSerialSearchText(String serialNumberText) throws Exception {
        WebElement unknownSerialNumber = waitForElementWithID(cust.getProperty("search"), ElementsName.Serial_Number_TextBox);
//        waitForElement(unknownSerialNumber, ElementsName.Serial_Number_TextBox);
        clickOn(unknownSerialNumber, ElementsName.Serial_Number_TextBox);
        sendKeys(unknownSerialNumber, serialNumberText, ElementsName.Serial_Number_TextBox);
        addLog(Status.INFO, "Entered serial number search text");
//        waitFor(4000);
    }

    //    public void clickSearchedUnitNumber(String searchedUnit) throws Exception {
//        String xpathTemplate = cust.getProperty("searchedUnitNumber");
//        WebElement searchedUnitNumber = waitForElementWithXPATH(String.format(xpathTemplate, searchedUnit)));
//        waitForElement(searchedUnitNumber, ElementsName.Searched_Unit_Number);
//        clickOn(searchedUnitNumber, ElementsName.Searched_Unit_Number);
//        waitFor(4000);
//    }
    public void selectCriteria() throws Exception {
        WebElement criteriaSelected = waitForElementWithID("com.eemphasys.einspectionplus:id/lytManufacturer", ElementsName.Selected_criteria);
//        waitForElement(criteriaSelected, ElementsName.Selected_criteria);
        clickOn(criteriaSelected, ElementsName.Selected_criteria);
        waitFor(4000);
    }

    public void enterManufacturerName(String manufacturerName) throws Exception {
        WebElement manufacturerSearchBox = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Manufacturer_TextBox);
//        waitForElement(manufacturerSearchBox, ElementsName.Manufacturer_TextBox);
        clickOn(manufacturerSearchBox, ElementsName.Manufacturer_TextBox);
        sendKeys(manufacturerSearchBox, manufacturerName, ElementsName.Manufacturer_TextBox);
        addLog(Status.INFO, "Entered manufacture name in  search box");
        waitFor(4000);
    }

    public void selectFirstManufacturerEntry() {
        WebElement firstEntry = driver.findElement(By.id(cust.getProperty("manufacturerFirstEntry")));
        firstEntry.click();
    }

    public String isExpiredStatusDisplayed() throws Exception {
        WebElement expiredStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(cust.getProperty("expiredStatus"))));
        return expiredStatus.getText();
    }

}
