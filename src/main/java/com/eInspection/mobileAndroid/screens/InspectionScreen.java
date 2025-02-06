package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class InspectionScreen extends BaseScreen {
    CustomerConfiguration customerConfiguration;


    public InspectionScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickInspectionDefaultOption() throws Exception {
        customerConfiguration = new CustomerConfiguration();
        waitFor(10000);
        scrollGesture("Inspection_Default");
        waitFor(5000);
        WebElement inspectionDefaultOption = driver.findElement(By.xpath(customerConfiguration.getDefaultInspectionForm()));
        waitForElement(inspectionDefaultOption, ElementsName.Inspection_Default_Option);
        clickOn(inspectionDefaultOption, ElementsName.Inspection_Default_Option);

        addLog(Status.INFO, "Clicked on Inspection Default form option");
        waitFor(10000);
    }

    public void clickStartNewOption() throws Exception {
        try {
            waitFor(5000);
            WebElement startNewButton = driver.findElement(By.xpath(cust.getProperty("startNewButton")));
            waitForElement(startNewButton, ElementsName.Start_New_Button);
            clickOn(startNewButton, ElementsName.Start_New_Button);
            addLog(Status.INFO, "Clicked on Start New Popup option");
            waitFor(10000);
        } catch (Exception exception) {
            addLog(Status.INFO, "Start New option is not displayed");
        }

    }

    public void clickCoolingSystemOption() throws Exception {
        waitFor(10000);
        WebElement coolingSystemOption = driver.findElement(By.xpath(cust.getProperty("coolingSystem")));
        waitForElement(coolingSystemOption, ElementsName.Cooling_System);
        clickOn(coolingSystemOption, ElementsName.Cooling_System);
        addLog(Status.INFO, "Clicked on Cooling System form option");
        waitFor(3000);
    }

    public void clickServiceableRadioButtonOption() throws Exception {
        waitFor(5000);
        WebElement serviceableRadioButton = driver.findElement(By.xpath(cust.getProperty("serviceableRadioButton")));
        waitForElement(serviceableRadioButton, ElementsName.ServiceableRadioButton);
        clickOn(serviceableRadioButton, ElementsName.ServiceableRadioButton);
        addLog(Status.INFO, "Clicked on Serviceable radio option");
        waitFor(3000);
    }

    public void clickSubmitButton() throws Exception {
        waitFor(5000);
        WebElement submitButton = driver.findElement(By.xpath(cust.getProperty("submitButton")));
        waitForElement(submitButton, ElementsName.Submit_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Submit_Button_Inspection_Form);
        addLog(Status.INFO, "Clicked on Submit button");
        waitFor(5000);
    }

    public void clickOkButton() throws Exception {
        waitFor(10000);
        WebElement submitButton = driver.findElement(By.xpath(cust.getProperty("OkButton")));
        waitForElement(submitButton, ElementsName.Ok_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Ok_Button_Inspection_Form);
        addLog(Status.INFO, "Clicked on Ok button");
        waitFor(5000);
    }

    public void enterDriverName(String driverName) throws Exception {
        waitFor(5000);
        WebElement NameSign = driver.findElement(By.xpath(cust.getProperty("NameOnSignature")));
        waitForElement(NameSign, ElementsName.Driver_Name);
        waitFor(5000);
        sendKeys(NameSign, driverName, ElementsName.Driver_Name);
        addLog(Status.INFO, "Entered Driver Name on Sign Form");
        waitFor(5000);
    }

    public void clickCustomerName() throws Exception {
        waitFor(5000);
        WebElement customerOption_Sign = driver.findElement(By.xpath(cust.getProperty("customerNameSign")));
        waitForElement(customerOption_Sign, ElementsName.CustomerNameSign);
        clickOn(customerOption_Sign, ElementsName.CustomerNameSign);
        waitFor(5000);
        addLog(Status.INFO, "Clicked Customer Name on Sign Form");

    }

    public void enterCustomerName(String customerName) throws Exception {
        waitFor(5000);
        WebElement NameSign = driver.findElement(By.xpath(cust.getProperty("NameOnSignature")));
        waitForElement(NameSign, ElementsName.Customer_Name_Signature);
        waitFor(5000);
        sendKeys(NameSign, customerName, ElementsName.Customer_Name_Signature);
        addLog(Status.INFO, "Entered Customer Name on Sign Form");
        waitFor(5000);
    }

    public void clickYardName() throws Exception {
        waitFor(5000);
        WebElement YardOption = driver.findElement(By.xpath(cust.getProperty("yardTab")));
        waitForElement(YardOption, ElementsName.YardNameSign);
        waitFor(5000);
        clickOn(YardOption, ElementsName.YardNameSign);
        addLog(Status.INFO, "Clicked Yard Name on Sign Form");

    }

    public void enterYardName(String yardName) throws Exception {
        waitFor(5000);
        WebElement NameSign = driver.findElement(By.xpath(cust.getProperty("NameOnSignature")));
        waitForElement(NameSign, ElementsName.YardName);
        waitFor(5000);
        sendKeys(NameSign, yardName, ElementsName.YardName);
        addLog(Status.INFO, "Entered Yard Name on Sign Form");
        waitFor(5000);
    }

    public void performSign() throws Exception {
        WebElement signaturePad = driver.findElement(By.xpath(cust.getProperty("signaturePad")));
        waitForElement(signaturePad, ElementsName.Signature_Pad);
        dragAndDrop(signaturePad, -300, 0, 300, 0);
    }


    public void clickSubmitSignatureButton() throws Exception {
        waitFor(5000);
        WebElement signatureSubmitButton = driver.findElement(By.xpath(cust.getProperty("signatureSubmitButton")));
        waitForElement(signatureSubmitButton, ElementsName.Submit_Signature_Name);
        clickOn(signatureSubmitButton, ElementsName.Submit_Signature_Name);
        addLog(Status.INFO, "Clicked on Signature Submit button");
        waitFor(10000);
    }

    public void clickYesButtonForServiceOrder() throws Exception {
        waitFor(5000);
        WebElement yesButtonOfServiceOrder = driver.findElement(By.xpath(cust.getProperty("yesButtonOfServiceOrder")));
        waitForElement(yesButtonOfServiceOrder, ElementsName.yesButtonOfServiceOrder);
        clickOn(yesButtonOfServiceOrder, ElementsName.yesButtonOfServiceOrder);
        addLog(Status.INFO, "Clicked on yes Button of ServiceOrder ");
        waitFor(10000);
    }

    public void clickNoButtonForServiceOrder() throws Exception {
        waitFor(5000);
        WebElement NoButtonOfServiceOrder = driver.findElement(By.xpath(cust.getProperty("NoButtonOfServiceOrder")));
        waitForElement(NoButtonOfServiceOrder, ElementsName.NoButtonOfServiceOrder);
        clickOn(NoButtonOfServiceOrder, ElementsName.NoButtonOfServiceOrder);
        addLog(Status.INFO, "Clicked on No Button of ServiceOrder");
        waitFor(10000);
    }

    public void clickOkButtonForNoActivity() throws Exception {
        waitFor(10000);
        WebElement okButtonForNoActivity = driver.findElement(By.xpath(cust.getProperty("okButtonForNoActivity")));
        waitForElement(okButtonForNoActivity, ElementsName.NoButtonOfServiceOrder);
        clickOn(okButtonForNoActivity, ElementsName.NoButtonOfServiceOrder);
        addLog(Status.INFO, "Clicked on Ok button for not creating Service order");
        waitFor(5000);
    }

    public boolean isServiceOrderSuccessMessageDisplayed() throws Exception {

        waitFor(5000);
        WebElement successServiceOrderMessage = driver.findElement(By.xpath(cust.getProperty("successServiceOrderMessage")));
        waitForElement(successServiceOrderMessage, ElementsName.SuccessServiceOrderMessage);
        addLog(Status.INFO, "Success Service order Popup is displayed");
        return successServiceOrderMessage.isDisplayed();
    }

    public String getServiceOrderNumber() throws Exception {
        waitFor(5000);
        WebElement successServiceOrderMessage = driver.findElement(By.xpath(cust.getProperty("successServiceOrderMessage")));
        waitForElement(successServiceOrderMessage, ElementsName.SuccessServiceOrderMessage);
        String successServiceOrderMessageFullString = successServiceOrderMessage.getText();
        int startIndex = successServiceOrderMessageFullString.indexOf("SWO"); // Get the start index of "SWO"
        String serviceOrder = successServiceOrderMessageFullString.substring(startIndex, startIndex + 9);
        System.out.println(serviceOrder);
        return serviceOrder;
    }

    public void clickMeterReadingOption() throws Exception {
        waitFor(15000);
        scrollGesture("Meter Reading");
        waitFor(5000);
        WebElement meterReadingOption = driver.findElement(By.xpath(cust.getProperty("meterReadingOption")));
        waitForElement(meterReadingOption, ElementsName.meterReadingOption);
        waitFor(5000);
        clickOn(meterReadingOption, ElementsName.meterReadingOption);
        addLog(Status.INFO, "Clicked on Meter Reading form option");
        waitFor(3000);
    }

    public Boolean checkMeterReadingIsDisplayed() throws Exception {
        int maxScrollAttempts = 2;
        int attempt = 0;

        while (attempt < maxScrollAttempts) {
            try {
                WebElement meterReadingOption = driver.findElement(By.xpath(cust.getProperty("meterReadingOption")));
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
        waitFor(10000);
        WebElement currentMeterReadingOption = driver.findElement(By.xpath(cust.getProperty("currentMeterReadingOption")));
        if (currentMeterReadingOption.isEnabled()) {
            // Tap to focus using W3C Actions
            clickUsingAction(currentMeterReadingOption);
            // Clear existing text
            currentMeterReadingOption.clear();
            // Enter new value
            currentMeterReadingOption.sendKeys(meterReading);
            // Optionally, hide the keyboard
            driver.hideKeyboard();
            addLog(Status.INFO, "Entered Current Meter Reading Option on Inspection Default Form");
            waitFor(5000);
        } else {
            System.out.println("element not available");
        }
    }

    public double getMeterReadingUpdatedValue(String locator) throws Exception {
        waitFor(5000);
        scrollGesture("Current Meter Reading");
        waitFor(10000);
        WebElement currentMeterReadingOption = driver.findElement(By.xpath(locator));
        String meterCurrentMeterReading = currentMeterReadingOption.getText();
        double currentReading = Double.parseDouble(meterCurrentMeterReading);
        double updatedMeterReading = currentReading + 1.00;
        System.out.println("updated Meter Reading: " + updatedMeterReading);
        return updatedMeterReading;
    }

    public String getLastMeterReadingValue() throws Exception {
        waitFor(5000);
        scrollGesture("Last Meter Reading");
        waitFor(10000);
        WebElement currentMeterReadingOption = driver.findElement(By.xpath(cust.getProperty("currentMeterReadingOption")));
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

        waitFor(5000);
        WebElement meterReadingUpdatedSuccessOption = driver.findElement(By.xpath(cust.getProperty("meterReadingUpdatedSuccessOption")));
        waitForElement(meterReadingUpdatedSuccessOption, ElementsName.SuccessServiceOrderMessage);
        String successString = meterReadingUpdatedSuccessOption.getText();
        addLog(Status.INFO, "Success message is displayed");
        return successString;
    }

    public Boolean checkMeterReadingUpdateSuccessMsgDisplayed() throws Exception {
        try {
            WebElement meterReadingUpdatedSuccessOption = driver.findElement(By.xpath(cust.getProperty("meterReadingUpdatedSuccessOption")));
            waitForElement(meterReadingUpdatedSuccessOption, ElementsName.SuccessServiceOrderMessage);
            if (meterReadingUpdatedSuccessOption.isDisplayed()) {
                addLog(Status.FAIL, "Meter reading updated message is displayed");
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
        waitFor(4000);
        WebElement yesOptionForMeterReadingOption = driver.findElement(By.xpath(cust.getProperty("yesOptionForMeterReadingOption")));
        waitForElement(yesOptionForMeterReadingOption, ElementsName.yesOptionForMeterReadingOption);
        clickOn(yesOptionForMeterReadingOption, ElementsName.yesOptionForMeterReadingOption);
        addLog(Status.INFO, "Clicked on Yes for Meter Reading form option");
        waitFor(3000);
    }

    public void scrollToMeterReading() throws Exception {
        waitFor(5000);
        scrollGesture("Current Meter Reading");
    }

    public void enterLastMeterReading(String meterReading, String lastMeterReading) throws Exception {
        waitFor(5000);
        //scrollGesture("Last Meter Reading : "+lastMeterReading+".00");
        waitFor(2000);
        WebElement lastMeterReadingOption = driver.findElement(By.xpath(cust.getProperty("lastMeterReadingOption")));
        waitFor(5000);

        if (lastMeterReadingOption.isEnabled()) {
            clickUsingAction(lastMeterReadingOption);
            waitFor(5000);
            lastMeterReadingOption.clear();
            waitFor(3000);
            lastMeterReadingOption.sendKeys(meterReading);
            waitFor(3000);
            driver.hideKeyboard();
        } else {
            System.out.println("element not available to click");
        }
        addLog(Status.INFO, "Entered Last Meter Reading Option on Inspection Default Form");
        waitFor(5000);
    }

    public int getMeterSequence() throws Exception {
        waitFor(5000);
        WebElement meterSequenceLabel = driver.findElement(By.xpath(cust.getProperty("meterSequenceLabel")));
        waitFor(5000);
        String meterSequence = meterSequenceLabel.getText();
        System.out.println("meterSequence value: " + meterSequence);
        int colonIndex = meterSequence.indexOf(':');
        // Extract the substring starting after the colon and trim any whitespace
        int meterSequenceValue = Integer.parseInt(meterSequence.substring(colonIndex + 1).trim());
        waitFor(2000);
        return meterSequenceValue;
    }


    public void clickOnBackButton() throws Exception {

        waitFor(5000);
        WebElement backButtonDashBoard = driver.findElement(By.xpath(cust.getProperty("backButtonDashBoard")));
        waitFor(5000);
        backButtonDashBoard.click();
        addLog(Status.INFO, "Clicked on back button from Equipment History screen");

    }

}
