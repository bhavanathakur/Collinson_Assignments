package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import com.fasterxml.jackson.databind.ser.Serializers;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
public class AddEquipmentScreen extends BaseScreen {

    public AddEquipmentScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void enterCustomerName(String customer) throws Exception {
        WebElement customerName = driver.findElement(By.id(cust.getProperty("customerName")));
        waitForElement(customerName);
        sendKeys(customerName,customer, ElementsName.Customer_Name);
        waitFor(5000);

        WebElement customerOption = driver.findElement(By.id(cust.getProperty("customerOption")));
        waitForElement(customerOption);
        waitFor(2000);
        clickOn(customerOption, ElementsName.Customer_Option);
        addLog(Status.INFO,"Selected customer option");
        Thread.sleep(3000);
    }

    public void enterModelName(String model, String modelOpt) throws Exception {
        WebElement modelName = driver.findElement(By.id(cust.getProperty("modelName")));
        waitForElement(modelName);
        sendKeys(modelName,model, ElementsName.Model_Name);
        addLog(Status.INFO,"Entered model name.");
        waitFor(5000);

        String xpathTemplate = cust.getProperty("modelOption");
        WebElement modelOption = driver.findElement(By.xpath(String.format(xpathTemplate, modelOpt)));
        waitForElement(modelOption);
        clickOn(modelOption,ElementsName.Model_Option);
        addLog(Status.INFO,"Selected model option");
        waitFor(2000);
    }


    public void enterSerial(String serial) throws Exception {
        WebElement serialNumber = driver.findElement(By.xpath(cust.getProperty("serialNumber")));
        waitForElement(serialNumber);
        scrollGesture("ADD EQUIPMENT");
        waitFor(2000);
        sendKeys(serialNumber,serial,ElementsName.Serial_Number);
        addLog(Status.INFO,"Entered Serial number");
        waitFor(2000);
        driver.hideKeyboard();
        waitFor(3000);
    }

    public void enterCustomerUnit(String customerUnit) throws Exception {
        WebElement customerUnitNumber = driver.findElement(By.xpath(cust.getProperty("customerUnitNumber")));
        waitForElement(customerUnitNumber);
        scrollGesture("ADD EQUIPMENT");
        waitFor(4000);
        sendKeys(customerUnitNumber,customerUnit,ElementsName.Customer_Unit_Number);
        addLog(Status.INFO,"Entered Customer unit number");
        waitFor(2000);
        driver.hideKeyboard();
        waitFor(3000);
    }

    public void selectLineOfBusiness(String LOB) throws Exception {
        WebElement lineOfBusiness = driver.findElement(By.id(cust.getProperty("lineOfBusiness")));
        waitForElement(lineOfBusiness);
        scrollGesture("ADD EQUIPMENT");
        waitFor(2000);
        clickOn(lineOfBusiness,ElementsName.Line_Of_Business);
        addLog(Status.INFO,"Entered Line of Business");
        waitFor(5000);

        String xpathTemplate = cust.getProperty("lineOfBusinessOption");
        WebElement lineOfBusinessOption = driver.findElement(By.xpath(String.format(xpathTemplate, LOB)));
        waitForElement(lineOfBusinessOption);
        clickOn(lineOfBusinessOption,ElementsName.Line_Of_Business_Option);
        addLog(Status.INFO,"Selected Line of Business");
        waitFor(2000);
    }

    public void clickAddEquipmentButton() throws Exception {
        WebElement addEquipmentButton = driver.findElement(By.xpath(cust.getProperty("addEquipmentButton")));
        waitForElement(addEquipmentButton);
        clickOn(addEquipmentButton,ElementsName.Add_Equipment_Button);
        addLog(Status.INFO,"Clicked Add Equipment Button");
        waitFor(5000);
    }

    public String getUnitNumberText() throws Exception{
        WebElement unitNumber = driver.findElement(By.id(cust.getProperty("unit_number")));
        waitForElement(unitNumber);
        return unitNumber.getText();
    }
}
