package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DefaultFormScreen extends BaseScreen {
    public DefaultFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickCameraIcon() throws Exception {
        WebElement cameraIcon = waitForElementWithID(cust.getProperty("cameraIcon"), ElementsName.Camera_Icon_Activity_Form);
//        waitForElement(cameraIcon, ElementsName.Camera_Icon_Activity_Form);
        clickOn(cameraIcon, ElementsName.Camera_Icon_Activity_Form);
        addLog(Status.INFO, "Clicked on Camera icon");
//        waitFor(3000);
    }


    public void clickSubmitFormButton() throws Exception {
        WebElement submitFormButton = waitForElementWithID(cust.getProperty("submitFormButton"), ElementsName.Submit_Form_Button);
//        waitForElement(submitFormButton, ElementsName.Submit_Form_Button);
        clickOn(submitFormButton, ElementsName.Submit_Form_Button);
//        waitFor(2000);
        addLog(Status.INFO, "Clicked on Submit button");
    }

    public void clickSignatureTab() throws Exception {
        waitFor(10000);
//        scrollToLastElement();
        scrollToText("Signature *");
        waitFor(5000);
        WebElement signatureTab = waitForElementWithXPATH(cust.getProperty("signatureTab"), ElementsName.Signature_Tab);
//        waitForElement(signatureTab, ElementsName.Signature_Tab);
        clickOn(signatureTab, ElementsName.Signature_Tab);
        waitFor(5000);
        addLog(Status.INFO, "Clicked on Signature Tab");
    }

    public void clickHeaderTab() throws Exception {
        waitFor(10000);
        scrollToText("Header");
        waitFor(2000);
        WebElement headerTab = waitForElementWithXPATH(cust.getProperty("headerTab"), ElementsName.Header_Tab);
//        waitForElement(headerTab, ElementsName.Header_Tab);
        clickOn(headerTab, ElementsName.Header_Tab);
//        waitFor(3000);
        addLog(Status.INFO, "Clicked on Header Tab");
    }

    public void clickPurposeDropdown() throws Exception {
        waitFor(2000);
//        scrollToTextPartialMatchWithTextInCenter("Purpose");
        scrollToText("Purpose");
//        waitFor(5000);
        WebElement purposeDropdown = waitForElementWithID(cust.getProperty("purposeDropdown"), ElementsName.Purpose_Dropdown);
//        waitForElement(purposeDropdown, ElementsName.Purpose_Dropdown);
        clickOn(purposeDropdown, ElementsName.Purpose_Dropdown);
        waitFor(3000);
        addLog(Status.INFO, "Clicked on Purpose Dropdown");
    }

    public String getPurposeDropdownRentalValue() throws Exception {
        waitFor(2000);
        scrollToTextPartialMatchWithTextInCenter("Purpose");
//        scrollToText("Purpose");
//        waitFor(5000);
        WebElement purposeDropdownRentalValue = driver.findElement(By.id(cust.getProperty("purposeDropdownRentalValue")));
//        waitFor(3000);
        return purposeDropdownRentalValue.getText();
    }

    public String getDemoRentalDropdownText() throws Exception {
        waitFor(1000);
        WebElement demoRentalDropdown = driver.findElement(By.xpath(cust.getProperty("demoRentalDropdown")));
        return demoRentalDropdown.getText();
    }

    public String getSoldDropdownText() throws Exception {
        waitFor(1000);
        WebElement soldDropdown = driver.findElement(By.xpath(cust.getProperty("soldDropdown")));
        return soldDropdown.getText();
    }

    public String getPurchaseTradeDropdownText() throws Exception {
        waitFor(1000);
        WebElement purchaseTradeDropdown = driver.findElement(By.xpath(cust.getProperty("purchaseTradeDropdown")));
        return purchaseTradeDropdown.getText();
    }

    public String getTransferDropdownText() throws Exception {
        waitFor(1000);
        WebElement transferDropdown = driver.findElement(By.xpath(cust.getProperty("transferDropdown")));
        return transferDropdown.getText();
    }

    public String getOtherDropdownText() throws Exception {
        waitFor(1000);
        WebElement otherDropdown = driver.findElement(By.xpath(cust.getProperty("otherDropdown")));
        return otherDropdown.getText();
    }


    public void performActivitySignature() throws Exception {
        performSign();
        enterDriverName("DriverName");
        performSign();
        clickCustomerTab();
        performSign();
        enterCustomerName("CustomerName");
        performSign();
        clickYardName();
        performSign();
        enterYardName("YardName");
        performSign();
//        waitFor(8000);
        clickSubmitSignatureButton();
//        waitFor(8000);
    }

    public void enterDriverName(String dName) throws Exception {
        waitFor(2000);
        WebElement driverName = waitForElementWithXPATH(cust.getProperty("NameOnSignature"), ElementsName.Driver_Name);
//        waitForElement(driverName, ElementsName.Driver_Name);
//        waitFor(2000);
        sendKeys(driverName, dName, ElementsName.Driver_Name);
        addLog(Status.INFO, "Entered Driver Name on Sign Form");
//        waitFor(2000);
    }

    public void clickCustomerTab() throws Exception {
//        waitFor(2000);
        WebElement customerTabSign = waitForElementWithXPATH(cust.getProperty("customerNameSign"), ElementsName.Customer_Name_Signature);
//        waitForElement(customerTabSign, ElementsName.Customer_Name_Signature);
        clickOn(customerTabSign, ElementsName.Customer_Name_Signature);
//        waitFor(2000);
        addLog(Status.INFO, "Clicked Customer Tab on Sign Form");

    }

    public void enterCustomerName(String customerName) throws Exception {
//        waitFor(2000);
        WebElement nameSign = waitForElementWithXPATH(cust.getProperty("NameOnSignature"), ElementsName.Customer_Name_Signature);
//        waitForElement(nameSign, ElementsName.Customer_Name_Signature);
//        waitFor(2000);
        sendKeys(nameSign, customerName, ElementsName.Customer_Name_Signature);
        addLog(Status.INFO, "Entered Customer Name on Sign Form");
//        waitFor(2000);
    }

    public void clickYardName() throws Exception {
//        waitFor(2000);
        WebElement yardTab = waitForElementWithXPATH(cust.getProperty("yardTab"), ElementsName.Yard_Tab);
        waitForElement(yardTab, ElementsName.Yard_Tab);
//        waitFor(2000);
        clickOn(yardTab, ElementsName.Yard_Tab);
        addLog(Status.INFO, "Clicked Yard Name on Sign Form");

    }

    public void enterYardName(String yardName) throws Exception {
//        waitFor(2000);
        WebElement nameSign = waitForElementWithXPATH(cust.getProperty("NameOnSignature"), ElementsName.YardName);
//        waitForElement(nameSign, ElementsName.YardName);
//        waitFor(2000);
        sendKeys(nameSign, yardName, ElementsName.Yard_Name_Signature);
        addLog(Status.INFO, "Entered Yard Name on Sign Form");
//        waitFor(2000);
    }

    public void performSign() throws Exception {
//        waitFor(10000);
        WebElement signaturePad = waitForElementWithXPATH(cust.getProperty("signaturePad"), ElementsName.Signature_Pad);
//        waitForElement(signaturePad, ElementsName.Signature_Pad);
        dragAndDrop(signaturePad, -300, 0, 300, 0);
    }

    public void clickSubmitSignatureButton() throws Exception {
//        waitFor(5000);
        WebElement signatureSubmitButton = waitForElementWithXPATH(cust.getProperty("signatureSubmitButton"), ElementsName.Signature_Submit_Button);
//        waitForElement(signatureSubmitButton, ElementsName.Signature_Submit_Button);
        clickOn(signatureSubmitButton, ElementsName.Signature_Submit_Button);
        addLog(Status.INFO, "Clicked on Signature Submit button");
//        waitFor(10000);
    }

    public void clickYesButtonForServiceOrder() throws Exception {
        waitFor(5000);
        WebElement yesButtonOfServiceOrder = waitForElementWithXPATH(cust.getProperty("yesButtonOfServiceOrder"), ElementsName.Yes_Button_Service_Order);
//        waitForElement(yesButtonOfServiceOrder, ElementsName.Yes_Button_Service_Order);
        clickOn(yesButtonOfServiceOrder, ElementsName.Yes_Button_Service_Order);
        addLog(Status.INFO, "Clicked on Yes Button of ServiceOrder");
//        waitFor(10000);
    }


    public String getActivitySuccessPopUp() throws Exception {
        WebElement activitySuccessPopup = waitForElementWithXPATH(cust.getProperty("activitySuccessPopup"), ElementsName.Activity_Success_Button);
//        waitForElement(activitySuccessPopup, ElementsName.Activity_Success_Button);
        waitFor(8000);
        return activitySuccessPopup.getText();
    }

    public void clickSignatureOkButton() throws Exception {
//        waitFor(3000);
        WebElement activityOkButton = waitForElementWithID(cust.getProperty("signatureWarningOkButton"), ElementsName.Activity_Okay_Button);
//        waitForElement(activityOkButton, ElementsName.Activity_Okay_Button);
//        waitFor(5000);
        clickOn(activityOkButton, ElementsName.Activity_Okay_Button);
//        waitFor(5000);
        addLog(Status.INFO, "Clicked on Activity Okay button");
    }

    public void clickOkButton() throws Exception {
        waitFor(10000);
//        WebElement submitButton = waitForElementWithXPATH(cust.getProperty("OkButton")));
        WebElement submitButton = waitForElementWithXPATH("//android.widget.TextView[@text='Ok']", ElementsName.Ok_Button_Inspection_Form);
//        waitForElement(submitButton, ElementsName.Ok_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Ok_Button_Inspection_Form);

        addLog(Status.INFO, "Clicked on Ok button");
//                waitFor(5000);

    }

    public void signatureMissingPopupOKBtn() throws Exception {
//        waitFor(10000);
        WebElement submitButton = waitForElementWithXPATH(cust.getProperty("OkButton"), ElementsName.Ok_Button_Inspection_Form);
//        waitForElement(submitButton, ElementsName.Ok_Button_Inspection_Form);
        clickOn(submitButton, ElementsName.Ok_Button_Inspection_Form);
        addLog(Status.INFO, "Clicked on Ok button");
//        waitFor(5000);
    }

    public void clickYesOnSOAlreadyGenerated() throws Exception {
        try {
            waitFor(2000);
            WebElement yesButton = waitForElementWithXPATH(cust.getProperty("yesButtonSOAlreadyGenerated"), ElementsName.Yes_Button_S0_Already_Generated);
            yesButton.click();
            addLog(Status.INFO, "Clicked on Yes button on Service Order already generated dialog");
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Service Order generated dialog is not displayed");
        } catch (Exception e) {
            System.out.println("Exception:" + e);
        }
    }

    public void clickLinkedIdHeader() throws Exception {
        waitFor(2000);
        scrollToText("Linked ID");
//        waitFor(5000);
        WebElement linkedIdTab = waitForElementWithXPATH(cust.getProperty("linkedIdTab"), ElementsName.LinkedId_Tab);
//        waitForElement(linkedIdTab, ElementsName.LinkedId_Tab);
        clickOn(linkedIdTab, ElementsName.LinkedId_Tab);
//        waitFor(3000);
        addLog(Status.INFO, "Clicked on LinkedId Tab");

    }

    public void clickLinkedIdToggleSwitch() throws Exception {
//        waitFor(2000);
        WebElement linkedIdSwitch = waitForElementWithXPATH(cust.getProperty("linkedIdSwitch"), ElementsName.LinkedId_Switch_Toggle);
//        waitForElement(linkedIdSwitch, ElementsName.LinkedId_Switch_Toggle);
        clickOn(linkedIdSwitch, ElementsName.LinkedId_Switch_Toggle);
//        waitFor(3000);
        addLog(Status.INFO, "Clicked on LinkedId Switch");
    }

    public Boolean isRestrictDialogDisplayed() throws Exception {
        WebElement warningDialog = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(cust.getProperty("warningDialog"))));
//        waitFor(3000);
        return warningDialog.isDisplayed();
    }


    public void clickOk() throws Exception {
        WebElement warningDialog = waitForElementWithID(cust.getProperty("okWarningDialog"), ElementsName.Warning_Dialog);
//        waitForElement(warningDialog, ElementsName.Warning_Dialog);
        clickOn(warningDialog, ElementsName.Warning_Dialog);
        waitFor(2000);
    }

    public String getRestrictToggleText() throws Exception {
        WebElement restrictToggleText = driver.findElement(By.xpath(cust.getProperty("restrictToggle")));
        return restrictToggleText.getText();
    }
}
