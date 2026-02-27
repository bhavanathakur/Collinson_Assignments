package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginScreen extends BaseScreen {


    public LoginScreen() {
        super();
    }

    public void clickShowPasswordBtn() throws Exception {
        WebElement showPasswordBtn = waitForElementWithID("com.eemphasys.einspectionpluscontainerapp:id/text_input_end_icon", ElementsName.Show_Password_Btn);
        clickOn(showPasswordBtn, ElementsName.Show_Password_Btn);
        addLog(Status.INFO, "Clicked Show Password button");
    }

    public void clickForgotPasswordBtn() throws Exception {
        WebElement forgotPasswordBtn = waitForElementWithID("com.eemphasys.einspectionpluscontainerapp:id/forgotPass", ElementsName.Forgot_Password_Btn);
        clickOn(forgotPasswordBtn, ElementsName.Forgot_Password_Btn);
        addLog(Status.INFO, "Clicked Forgot Password button");
    }

    public void clickSignInBtn() throws Exception {
        WebElement signInBtn = waitForElementWithID("com.eemphasys.einspectionpluscontainerapp:id/signInBtn", ElementsName.SignIn_Btn);
        clickOn(signInBtn, ElementsName.SignIn_Btn);
        addLog(Status.INFO, "Clicked SignIn button");
    }

    public void clickADSignInBtn() throws Exception {
        WebElement signInBtn = waitForElementWithID(cust.getProperty("signInBtn"), ElementsName.SignIn_Btn);
        clickOn(signInBtn, ElementsName.SignIn_Btn);
        addLog(Status.INFO, "Clicked SignIn button");
    }

    public String getVersionPart(String fullText, int index) {
        if (fullText == null || fullText.isEmpty()) {
            return "";
        }

        // Remove "VERSION:" and split by any number of spaces
        String[] parts = fullText.replace("VERSION:", "")
                .trim()
                .split("\\s+"); // handles multiple spaces

        if (index >= 0 && index < parts.length) {
            return parts[index];
        }
        return "";
    }



    public void clickNextBtn() throws Exception {
        WebElement nextBtn = waitForElementWithXPATH(cust.getProperty("nextButton"), ElementsName.Next_Button);
        clickOn(nextBtn, ElementsName.Next_Button);
        addLog(Status.INFO, "Clicked Next button");
    }

    public void clickAzureSignInBtn() throws Exception {
        WebElement signInBtn = waitForElementWithXPATH(cust.getProperty("nextButton"), ElementsName.Next_Button);
        clickOn(signInBtn, ElementsName.SignIn_Btn);
        addLog(Status.INFO, "Clicked SignIn button");
    }


    public void clickTroubleSignInBtn() throws Exception {
        WebElement troubleSignInBtn = waitForElementWithID("com.eemphasys.einspectionpluscontainerapp:id/troubleSign", ElementsName.Trouble_SignInBtn);
        clickOn(troubleSignInBtn, ElementsName.Trouble_SignInBtn);
        addLog(Status.INFO, "Clicked Trouble SignIn button");
    }

    public void clickOk() throws Exception {
        WebElement warningDialog = waitForElementWithID(cust.getProperty("okWarningDialog"), ElementsName.Warning_Dialog);
        clickOn(warningDialog, ElementsName.Warning_Dialog);
        waitFor(2000);
    }

    public void enterUsername(String username) throws Exception {
       //com.eemphasys.einspectionpluscontainerappcontainerapp:id/username
        WebElement enterUsernameTextBox = waitForElementWithID("com.eemphasys.einspectionpluscontainerapp:id/username", ElementsName.Enter_Username_TextBox);
        sendKeys(enterUsernameTextBox, username, ElementsName.Enter_Username_TextBox);
        addLog(Status.INFO, "Entered Enter Username");
    }

    public void enterPassword(String password) throws Exception {
        WebElement enterPasswordTextBox = waitForElementWithID("com.eemphasys.einspectionpluscontainerapp:id/password", ElementsName.Enter_Password_TextBox);
        sendKeys(enterPasswordTextBox, password, ElementsName.Enter_Password_TextBox);
        addLog(Status.INFO, "Entered Password");

    }

    public String getAppVersion() throws Exception {
        WebElement appVersion = getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'VERSION:')]"));
        System.out.println("app version" + appVersion);
        return appVersion.getText();
    }
    public void enterAzureUsername(String username) throws Exception {
        WebElement enterAzureUsernameTextBox = waitForElementWithXPATH(cust.getProperty("enterUsernameTextBox"), ElementsName.Enter_Username_TextBox);
        sendKeys(enterAzureUsernameTextBox, username, ElementsName.Enter_Username_TextBox);
        addLog(Status.INFO, "Entered Enter Username");
    }
    public void enterAzurePassword(String password) throws Exception {
        WebElement enterAzurePasswordTextBox = waitForElementWithXPATH(cust.getProperty("enterPasswordTextBox"), ElementsName.Enter_Password_TextBox);
        sendKeys(enterAzurePasswordTextBox, password, ElementsName.Enter_Password_TextBox);
        addLog(Status.INFO, "Entered Password");

    }

    public void enterADUsername(String username) throws Exception {
        WebElement enterAzureUsernameTextBox = waitForElementWithID(cust.getProperty("aDUsername"), ElementsName.Enter_Username_TextBox);
        sendKeys(enterAzureUsernameTextBox, username, ElementsName.Enter_Username_TextBox);
        addLog(Status.INFO, "Entered Enter Username");
    }
    public void enterADPassword(String password) throws Exception {
        WebElement enterAzurePasswordTextBox = waitForElementWithID(cust.getProperty("aDPassword"), ElementsName.Enter_Password_TextBox);
        sendKeys(enterAzurePasswordTextBox, password, ElementsName.Enter_Password_TextBox);
        addLog(Status.INFO, "Entered Password");

    }

    public void performLogin(String username, String password) throws Exception {
        enterUsername(username);
        enterPassword(password);
        clickSignInBtn();
        clickOk();
    }

}
