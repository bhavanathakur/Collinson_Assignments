package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InspectionScreen extends BaseScreen {
    CustomerConfiguration customerConfiguration;

    public InspectionScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickInspectionDefaultOption() throws Exception {
        customerConfiguration = new CustomerConfiguration();
        waitFor(10000);
        scrollGesture("Inspection_Default");
        WebElement inspectionDefaultOption = waitForElementWithXPATH(customerConfiguration.getDefaultInspectionForm(), ElementsName.Inspection_Default_Option);
        clickOn(inspectionDefaultOption, ElementsName.Inspection_Default_Option);
        addLog(Status.INFO, "Clicked on Inspection Default form option");
    }

    public void clickStartNewOption() throws Exception {
        try {
            WebElement startNewButton = waitForElementWithXPATH(cust.getProperty("startNewButton"), ElementsName.Start_New_Button);
            clickOn(startNewButton, ElementsName.Start_New_Button);
            addLog(Status.INFO, "Clicked on Start New Popup option");
        } catch (Exception exception) {
            addLog(Status.INFO, "Start New option is not displayed");
        }
    }

    public void clickCoolingSystemOption() throws Exception {
        WebElement coolingSystemOption = waitForElementWithXPATH(cust.getProperty("coolingSystem"), ElementsName.Cooling_System);
        clickOn(coolingSystemOption, ElementsName.Cooling_System);
        addLog(Status.INFO, "Clicked on Cooling System form option");
    }


    public void clickHeaderTab() throws Exception {
        WebElement headerTab = waitForElementWithXPATH(cust.getProperty("headerOption"), ElementsName.Click_Header_Tab);
        clickOn(headerTab, ElementsName.Click_Header_Tab);
        addLog(Status.INFO, "Clicked on header tab form");
    }

    public void clickHeaderTabTwo() throws Exception {
        WebElement headerTab = waitForElementWithXPATH(cust.getProperty("headerOptionTwo"), ElementsName.Click_Header_Tab);
        clickOn(headerTab, ElementsName.Click_Header_Tab);
        addLog(Status.INFO, "Clicked on header tab form");
    }


    public void clickServiceableRadioButtonOption() throws Exception {
        WebElement serviceableRadioButton = waitForElementWithXPATH(cust.getProperty("serviceableRadioButton"), ElementsName.ServiceableRadioButton);
        clickOn(serviceableRadioButton, ElementsName.ServiceableRadioButton);
        addLog(Status.INFO, "Clicked on Serviceable radio option");
    }

    public void clickSubmitButton() throws Exception {
        WebElement submitButton = waitForElementWithXPATH(cust.getProperty("submitButton"), ElementsName.Submit_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Submit_Button_Inspection_Form);
        addLog(Status.INFO, "Clicked on Submit button");
    }

    public void clickOkButton() throws Exception {
        WebElement submitButton = waitForElementWithID(cust.getProperty("OkButton"), ElementsName.Ok_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Ok_Button_Inspection_Form);
        addLog(Status.INFO, "Clicked on Ok button");
    }

    public void clickOkBtn() throws Exception {
        WebElement submitButton = waitForElementWithID(cust.getProperty("OkBtn"), ElementsName.Ok_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Ok_Button_Inspection_Form);
        addLog(Status.INFO, "Clicked on Ok button");
    }
    public void enterDriverName(String driverName) throws Exception {
        WebElement NameSign = waitForElementWithXPATH(cust.getProperty("NameOnSignature"), ElementsName.Driver_Name);
        sendKeys(NameSign, driverName, ElementsName.Driver_Name);
        addLog(Status.INFO, "Entered Driver Name on Sign Form");
    }

    public void clickCustomerName() throws Exception {
        WebElement customerOption_Sign = waitForElementWithXPATH(cust.getProperty("customerNameSign"), ElementsName.CustomerNameSign);
        clickOn(customerOption_Sign, ElementsName.CustomerNameSign);
        addLog(Status.INFO, "Clicked Customer Name on Sign Form");
    }

    public void enterCustomerName(String customerName) throws Exception {
        WebElement NameSign = waitForElementWithXPATH(cust.getProperty("NameOnSignature"), ElementsName.Customer_Name_Signature);
        sendKeys(NameSign, customerName, ElementsName.Customer_Name_Signature);
        addLog(Status.INFO, "Entered Customer Name on Sign Form");
    }

    public void clickYardName() throws Exception {
        WebElement YardOption = waitForElementWithXPATH(cust.getProperty("yardTab"), ElementsName.YardNameSign);
        clickOn(YardOption, ElementsName.YardNameSign);
        addLog(Status.INFO, "Clicked Yard Name on Sign Form");
    }

    public void enterYardName(String yardName) throws Exception {
        WebElement NameSign = waitForElementWithXPATH(cust.getProperty("NameOnSignature"), ElementsName.YardName);
        sendKeys(NameSign, yardName, ElementsName.YardName);
        addLog(Status.INFO, "Entered Yard Name on Sign Form");
    }

    public void performSign() throws Exception {
        WebElement signaturePad = waitForElementWithXPATH(cust.getProperty("signaturePad"), ElementsName.Signature_Pad);
        dragAndDrop(signaturePad, -300, 0, 300, 0);
    }

    public void clickSubmitSignatureButton() throws Exception {
        WebElement signatureSubmitButton = waitForElementWithXPATH(cust.getProperty("signatureSubmitButton"), ElementsName.Submit_Signature_Name);
        clickOn(signatureSubmitButton, ElementsName.Submit_Signature_Name);
        addLog(Status.INFO, "Clicked on Signature Submit button");
    }

    public void clickYesButtonForServiceOrder() throws Exception {
        WebElement yesButtonOfServiceOrder = waitForElementWithXPATH(cust.getProperty("yesButtonOfServiceOrder"), ElementsName.yesButtonOfServiceOrder);
        clickOn(yesButtonOfServiceOrder, ElementsName.yesButtonOfServiceOrder);
        addLog(Status.INFO, "Clicked on yes Button of ServiceOrder ");
    }

    public void clickNoButtonForServiceOrder() throws Exception {
        WebElement NoButtonOfServiceOrder = waitForElementWithXPATH(cust.getProperty("NoButtonOfServiceOrder"), ElementsName.NoButtonOfServiceOrder);
        clickOn(NoButtonOfServiceOrder, ElementsName.NoButtonOfServiceOrder);
        addLog(Status.INFO, "Clicked on No Button of ServiceOrder");
    }

    public void clickOkButtonForNoActivity() throws Exception {
        WebElement okButtonForNoActivity = waitForElementWithXPATH(cust.getProperty("okButtonForNoActivity"), ElementsName.NoButtonOfServiceOrder);
        clickOn(okButtonForNoActivity, ElementsName.NoButtonOfServiceOrder);
        addLog(Status.INFO, "Clicked on Ok button for not creating Service order");
    }

    public boolean isServiceOrderSuccessMessageDisplayed() throws Exception {
    waitFor(20000);
        try {
            WebElement ele = getDriver().findElement(By.xpath(
                    cust.getProperty("successServiceOrderMessage")));
            return ele.isDisplayed();
        } catch (Exception e) {
            addLog(Status.INFO, "Success service order message not displayed");
            return false;
        }
    }
    public String getServiceOrderNumber() throws Exception {
        waitFor(5000);
        WebElement successServiceOrderMessage = waitForElementWithXPATH(cust.getProperty("successServiceOrderMessage"), ElementsName.SuccessServiceOrderMessage);
        String successServiceOrderMessageFullString = successServiceOrderMessage.getText();
        int startIndex = successServiceOrderMessageFullString.indexOf("SWO");
        String serviceOrder = successServiceOrderMessageFullString.substring(startIndex, startIndex + 9);
        System.out.println(serviceOrder);
        return serviceOrder;
    }

    public void clickMeterReadingOption() throws Exception {
        waitFor(10000);
        scrollGesture("Meter Reading");
        WebElement meterReadingOption = waitForElementWithXPATH(cust.getProperty("meterReadingOption"), ElementsName.meterReadingOption);
        clickOn(meterReadingOption, ElementsName.meterReadingOption);
        addLog(Status.INFO, "Clicked on Meter Reading form option");
    }

    public Boolean checkMeterReadingIsDisplayed() throws Exception {
        int maxScrollAttempts = 2;
        int attempt = 0;
        while (attempt < maxScrollAttempts) {
            try {
                WebElement meterReadingOption = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((cust.getProperty("meterReadingOption")))));
                if (meterReadingOption.isDisplayed()) {
                    return true;
                }
            } catch (NoSuchElementException e) {
                addLog(Status.INFO, "Meter reading is not displayed, scrolling...");
            }
            scrollToLastElement();
            waitFor(2000);
            attempt++;
        }
        addLog(Status.INFO, "Meter reading is not displayed after scrolling");
        return false;
    }

    public void enterCurrentMeterReading(String meterReading) throws Exception {
        waitFor(5000);
        scrollGesture("Current Meter Reading");
        WebElement currentMeterReadingOption = waitForElementWithXPATH(cust.getProperty("currentMeterReadingOption"), ElementsName.currentReadingOption);
        if (currentMeterReadingOption.isEnabled()) {
            clickUsingAction(currentMeterReadingOption);
            currentMeterReadingOption.clear();
            currentMeterReadingOption.sendKeys(meterReading);
            getDriver().hideKeyboard();
            addLog(Status.INFO, "Entered Current Meter Reading Option on Inspection Default Form");
        } else {
            System.out.println("element not available");
        }
    }

    public double getMeterReadingUpdatedValue(String locator) throws Exception {
        waitFor(5000);
        scrollGesture("Current Meter Reading");
        WebElement currentMeterReadingOption = waitForElementWithXPATH(locator, ElementsName.currentMeterReadingOption);
        String meterCurrentMeterReading = currentMeterReadingOption.getText();
        double currentReading = Double.parseDouble(meterCurrentMeterReading);
        double updatedMeterReading = currentReading + 1.00;
        System.out.println("updated Meter Reading: " + updatedMeterReading);
        return updatedMeterReading;
    }

    public String getLastMeterReadingValue() throws Exception {
        scrollGesture("Last Meter Reading");
        WebElement currentMeterReadingOption =waitForElementWithXPATH(cust.getProperty("currentMeterReadingOption"), ElementsName.currentMeterReadingOption);
        String meterLastMeterReading = currentMeterReadingOption.getText();
        return meterLastMeterReading;
    }

    public String getCurrentMeterReading() throws Exception {
        String updatedValue = String.valueOf(getMeterReadingUpdatedValue(cust.getProperty("currentMeterReadingOption")));
        return updatedValue;
    }

    public String getLastMeterReading() throws Exception {
        String updatedValue = String.valueOf(getMeterReadingUpdatedValue(cust.getProperty("lastMeterReadingOption")));
        return updatedValue;
    }

    public String getMeterReadingUpdatedSuccessMessage() throws Exception {
        WebElement meterReadingUpdatedSuccessOption = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(cust.getProperty("meterReadingUpdatedSuccessOption"))));
        addLog(Status.INFO, "Success message is displayed");
        return meterReadingUpdatedSuccessOption.getText();
    }

    public Boolean checkMeterReadingUpdateSuccessMsgDisplayed() throws Exception {
        try {
            WebElement meterReadingUpdatedSuccessOption = getDriver().findElement(By.xpath(cust.getProperty("meterReadingUpdatedSuccessOption")));
            waitForElement(meterReadingUpdatedSuccessOption, ElementsName.SuccessServiceOrderMessage);
            if (meterReadingUpdatedSuccessOption.isDisplayed()) {
                addLog(Status.FAIL, "Meter reading updated message is displayed");
                System.out.println("Success message displayed");
                return true;
            }
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Meter reading updated message is not displayed");
        }
        return false;
    }

    public void clickYesForMeterReadingOption(String currentMeterValue) throws Exception {
        waitFor(5000);
        scrollGesture("Current Meter Reading : " + currentMeterValue);
        WebElement yesOptionForMeterReadingOption = waitForElementWithXPATH(cust.getProperty("yesOptionForMeterReadingOption"), ElementsName.yesOptionForMeterReadingOption);
        waitForElement(yesOptionForMeterReadingOption, ElementsName.yesOptionForMeterReadingOption);
        clickOn(yesOptionForMeterReadingOption, ElementsName.yesOptionForMeterReadingOption);
        addLog(Status.INFO, "Clicked on Yes for Meter Reading form option");
    }

    public void scrollToMeterReading() throws Exception {
        scrollGesture("Current Meter Reading");
    }

    public void enterLastMeterReading(String meterReading, String lastMeterReading) throws Exception {
        WebElement lastMeterReadingOption = waitForElementWithXPATH(cust.getProperty("lastMeterReadingOption"), ElementsName.lastMeterReadingOption);
        if (lastMeterReadingOption.isEnabled()) {
            clickUsingAction(lastMeterReadingOption);
            lastMeterReadingOption.clear();
            lastMeterReadingOption.sendKeys(meterReading);
            getDriver().hideKeyboard();
        } else {
            System.out.println("element not available to click");
        }
        addLog(Status.INFO, "Entered Last Meter Reading Option on Inspection Default Form");
    }

    public int getMeterSequence() throws Exception {
        WebElement meterSequenceLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(cust.getProperty("meterSequenceLabel"))));
        String meterSequence = meterSequenceLabel.getText();
        System.out.println("meterSequence value: " + meterSequence);
        int colonIndex = meterSequence.indexOf(':');
        int meterSequenceValue = Integer.parseInt(meterSequence.substring(colonIndex + 1).trim());
        return meterSequenceValue;
    }

    public void clickOnBackButton() throws Exception {
        WebElement backButtonDashBoard = waitForElementWithXPATH(cust.getProperty("backButtonDashBoard"), ElementsName.backBtnOnForm);
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button from Equipment History screen");
    }
}
