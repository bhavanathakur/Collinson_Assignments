package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AddEquipmentScreen extends BaseScreen {
    public AddEquipmentScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void enterCustomerName(String customer) throws Exception {
        WebElement customerName = waitForElementWithID(cust.getProperty("customerName"), ElementsName.Customer_Name);
        sendKeys(customerName, customer, ElementsName.Customer_Name);
        WebElement customerOption = waitForElementWithID(cust.getProperty("customerOption"), ElementsName.Customer_Option);
        clickOn(customerOption, ElementsName.Customer_Option);
        addLog(Status.INFO, "Selected customer option");
    }

    public void enterModelName(String model, String modelOpt) throws Exception {
        WebElement modelName = waitForElementWithID(cust.getProperty("modelName"), ElementsName.Model_Name);
        sendKeys(modelName, model, ElementsName.Model_Name);
        addLog(Status.INFO, "Entered model name.");
        String xpathTemplate = cust.getProperty("modelOption");
        WebElement modelOption = waitForElementWithXPATH(String.format(xpathTemplate, modelOpt), ElementsName.Model_Option);
        clickOn(modelOption, ElementsName.Model_Option);
        addLog(Status.INFO, "Selected model option");
    }

    public String getCustomerWarningMessage(){
        WebElement customerWarningMessage=waitForElementWithID(cust.getProperty("alertMessage"),ElementsName.customerName);
        return customerWarningMessage.getText();

    }



    public void clickOkButton() throws Exception {
        waitFor(5000);
        WebElement okButtonForSuccessDownload = waitForElementWithXPATH(cust.getProperty("okButtonForSuccessDownload"), ElementsName.Ok_Button_Download_Offline);
        clickOn(okButtonForSuccessDownload, ElementsName.Ok_Button_Download_Offline);
        addLog(Status.INFO, "Clicked on Ok button on Download offline popup");
        waitFor(5000);
    }

    public String getModelWarningMessage(){
        WebElement modelWarningMessage=waitForElementWithID(cust.getProperty("alertMessage"),ElementsName.Model_Name);
        return modelWarningMessage.getText();

    }

    public void enterSerial(String serial) throws Exception {
        WebElement serialNumber = waitForElementWithXPATH(cust.getProperty("serialNumber"), ElementsName.Serial_Number);
        scrollGesture("ADD EQUIPMENT");
        sendKeys(serialNumber, serial, ElementsName.Serial_Number);
        addLog(Status.INFO, "Entered Serial number");
        getDriver().hideKeyboard();
    }

    public void enterCustomerUnit(String customerUnit) throws Exception {
        WebElement customerUnitNumber = waitForElementWithXPATH(cust.getProperty("customerUnitNumber"), ElementsName.Customer_Unit_Number);
        scrollGesture("ADD EQUIPMENT");
        sendKeys(customerUnitNumber, customerUnit, ElementsName.Customer_Unit_Number);
        addLog(Status.INFO, "Entered Customer unit number");
        getDriver().hideKeyboard();
    }

    public void selectLineOfBusiness(String LOB) throws Exception {
        WebElement lineOfBusiness = waitForElementWithID(cust.getProperty("lineOfBusiness"), ElementsName.Line_Of_Business);
        scrollGesture("ADD EQUIPMENT");
        clickOn(lineOfBusiness, ElementsName.Line_Of_Business);
        addLog(Status.INFO, "Entered Line of Business");
        String xpathTemplate = cust.getProperty("lineOfBusinessOption");
        WebElement lineOfBusinessOption = waitForElementWithXPATH(String.format(xpathTemplate, LOB), ElementsName.Line_Of_Business_Option);
        clickOn(lineOfBusinessOption, ElementsName.Line_Of_Business_Option);
        addLog(Status.INFO, "Selected Line of Business");
    }

    public void clickAddEquipmentButton() throws Exception {
        WebElement addEquipmentButton = waitForElementWithXPATH(cust.getProperty("addEquipmentButton"), ElementsName.Add_Equipment_Button);
        clickOn(addEquipmentButton, ElementsName.Add_Equipment_Button);
        addLog(Status.INFO, "Clicked Add Equipment Button");
    }

    public String getUnitNumberText() throws Exception {
        WebElement unitNumber = waitForElementWithID(cust.getProperty("unit_number"), ElementsName.Unit_Number);
        return unitNumber.getText();
    }

    public void enterBarcodeNumber(String barcode) throws Exception {
        WebElement barcodeTextField = waitForElementWithID(cust.getProperty("barcodeTextField"), ElementsName.Barcode_Tex_tField);
        sendKeys(barcodeTextField, barcode, ElementsName.Barcode_Tex_tField);
    }

    public String getBarcodeValue() throws Exception {
        WebElement barcodeValue = waitForElementWithID(cust.getProperty("barcodeValue"), ElementsName.Barcode_Code_Value);
        return barcodeValue.getText();
    }

    public String getEquipmentAddedPopupText() throws Exception {
        WebElement equipmentAddedText = waitForElementWithID(cust.getProperty("equipmentAddedText"), ElementsName.Equipment_Added_Text);
        return equipmentAddedText.getText();
    }
}
