package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ResetPasswordScreen extends BaseScreen {
    CustomerConfiguration customerConfiguration;


    public ResetPasswordScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
        customerConfiguration = new CustomerConfiguration();
    }

    public void enterUsername(String username) throws Exception {
        //com.eemphasys.einspectionpluscontainerappcontainerapp:id/username
        WebElement enterUsernameTextBox = waitForElementWithID(cust.getProperty("username"), ElementsName.Enter_Username_TextBox);
        sendKeys(enterUsernameTextBox, username, ElementsName.Enter_Username_TextBox);
        addLog(Status.INFO, "Entered Username");
    }

    public void enterEmailId(String emailId) throws Exception {
        //com.eemphasys.einspectionpluscontainerappcontainerapp:id/username
        WebElement enterEmailIdTextBox = waitForElementWithID(cust.getProperty("enterEmailId"), ElementsName.Enter_EmailId_TextBox);
        sendKeys(enterEmailIdTextBox, emailId, ElementsName.Enter_EmailId_TextBox);
        addLog(Status.INFO, "Entered Email Id");
    }

    public void clickResetPasswordButton() throws Exception {
        WebElement resetPasswordBtn = waitForElementWithID(cust.getProperty("resetPasswordButton"), ElementsName.Enter_EmailId_TextBox);
        clickOn(resetPasswordBtn, ElementsName.Reset_Password_Button);
        addLog(Status.INFO, "Clicked Reset Password button");
    }


    public String getForgotPasswordAlertText(){
        WebElement customerWarningMessage=waitForElementWithXPATH(cust.getProperty("forgotMessage"),ElementsName.forgotPasswordAlertMessage);
        return customerWarningMessage.getText();

    }


}
