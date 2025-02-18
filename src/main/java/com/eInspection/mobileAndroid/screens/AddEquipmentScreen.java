package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AddEquipmentScreen extends BaseScreen {

    public AddEquipmentScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void enterCustomerName(String customer) throws Exception {
        WebElement customerName = waitForElementWithID(cust.getProperty("customerName"), ElementsName.Customer_Name);
//        waitForElement(customerName, ElementsName.Customer_Name);
        sendKeys(customerName, customer, ElementsName.Customer_Name);
//        waitFor(5000);

        WebElement customerOption = waitForElementWithID(cust.getProperty("customerOption"), ElementsName.Customer_Option);
//        waitForElement(customerOption, ElementsName.Customer_Option);
//        waitFor(2000);
        clickOn(customerOption, ElementsName.Customer_Option);
        addLog(Status.INFO, "Selected customer option");
//        Thread.sleep(3000);
    }

    public void enterModelName(String model, String modelOpt) throws Exception {
        WebElement modelName = waitForElementWithID(cust.getProperty("modelName"), ElementsName.Model_Name);
//        waitForElement(modelName, ElementsName.Model_Name);
        sendKeys(modelName, model, ElementsName.Model_Name);
        addLog(Status.INFO, "Entered model name.");
//        waitFor(5000);

        String xpathTemplate = cust.getProperty("modelOption");
        WebElement modelOption = waitForElementWithXPATH(String.format(xpathTemplate, modelOpt), ElementsName.Model_Option);
//        waitForElement(modelOption, ElementsName.Model_Option);
        clickOn(modelOption, ElementsName.Model_Option);
        addLog(Status.INFO, "Selected model option");
//        waitFor(2000);
    }


    public void enterSerial(String serial) throws Exception {
        WebElement serialNumber = waitForElementWithXPATH(cust.getProperty("serialNumber"), ElementsName.Serial_Number);
//        waitForElement(serialNumber, ElementsName.Serial_Number);
        scrollGesture("ADD EQUIPMENT");
//        waitFor(2000);
        sendKeys(serialNumber, serial, ElementsName.Serial_Number);
        addLog(Status.INFO, "Entered Serial number");
//        waitFor(2000);
        driver.hideKeyboard();
//        waitFor(3000);
    }

    public void enterCustomerUnit(String customerUnit) throws Exception {
        WebElement customerUnitNumber = waitForElementWithXPATH(cust.getProperty("customerUnitNumber"), ElementsName.Customer_Unit_Number);
//        waitForElement(customerUnitNumber, ElementsName.Customer_Unit_Number);
        scrollGesture("ADD EQUIPMENT");
//        waitFor(4000);
        sendKeys(customerUnitNumber, customerUnit, ElementsName.Customer_Unit_Number);
        addLog(Status.INFO, "Entered Customer unit number");
//        waitFor(2000);
        driver.hideKeyboard();
//        waitFor(3000);
    }

    public void selectLineOfBusiness(String LOB) throws Exception {
        WebElement lineOfBusiness = waitForElementWithID(cust.getProperty("lineOfBusiness"), ElementsName.Line_Of_Business);
//        waitForElement(lineOfBusiness, ElementsName.Line_Of_Business);
        scrollGesture("ADD EQUIPMENT");
//        waitFor(2000);
        clickOn(lineOfBusiness, ElementsName.Line_Of_Business);
        addLog(Status.INFO, "Entered Line of Business");
//        waitFor(5000);

        String xpathTemplate = cust.getProperty("lineOfBusinessOption");
        WebElement lineOfBusinessOption = waitForElementWithXPATH(String.format(xpathTemplate, LOB), ElementsName.Line_Of_Business_Option);
//        waitForElement(lineOfBusinessOption, ElementsName.Line_Of_Business_Option);
        clickOn(lineOfBusinessOption, ElementsName.Line_Of_Business_Option);
        addLog(Status.INFO, "Selected Line of Business");
//        waitFor(2000);
    }

    public void clickAddEquipmentButton() throws Exception {
        WebElement addEquipmentButton = waitForElementWithXPATH(cust.getProperty("addEquipmentButton"), ElementsName.Add_Equipment_Button);
//        waitForElement(addEquipmentButton, ElementsName.Add_Equipment_Button);
        clickOn(addEquipmentButton, ElementsName.Add_Equipment_Button);
        addLog(Status.INFO, "Clicked Add Equipment Button");
//        waitFor(5000);
    }

    public String getUnitNumberText() throws Exception {
        WebElement unitNumber = waitForElementWithID(cust.getProperty("unit_number"), ElementsName.Unit_Number);
//        waitForElement(unitNumber, ElementsName.Unit_Number);
        return unitNumber.getText();
    }

    public void enterBarcodeNumber(String barcode) throws Exception {
        WebElement barcodeTextField = waitForElementWithID(cust.getProperty("barcodeTextField"), ElementsName.Barcode_Tex_tField);
//        waitForElement(barcodeTextField, ElementsName.Barcode_Tex_tField);
        sendKeys(barcodeTextField, barcode, ElementsName.Barcode_Tex_tField);
//        waitFor(5000);
    }

    public String getBarcodeValue() throws Exception {
        WebElement barcodeValue = waitForElementWithID(cust.getProperty("barcodeValue"), ElementsName.Barcode_Code_Value);
//        waitForElement(barcodeValue, ElementsName.Barcode_Code_Value);
        return barcodeValue.getText();
    }

    public String getEquipmentAddedPopupText() throws Exception {
        WebElement equipmentAddedText = waitForElementWithID(cust.getProperty("equipmentAddedText"), ElementsName.Equipment_Added_Text);
//        waitForElement(equipmentAddedText, ElementsName.Equipment_Added_Text);
        return equipmentAddedText.getText();
    }


}
