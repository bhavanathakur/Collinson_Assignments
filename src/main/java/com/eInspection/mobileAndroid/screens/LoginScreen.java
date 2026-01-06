package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginScreen extends BaseScreen {


    public LoginScreen() {
        super();
    }

    public void clickShowPasswordBtn() throws Exception {
        WebElement showPasswordBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/text_input_end_icon", ElementsName.Show_Password_Btn);
        clickOn(showPasswordBtn, ElementsName.Show_Password_Btn);
        addLog(Status.INFO, "Clicked Show Password button");
    }

    public void clickForgotPasswordBtn() throws Exception {
        WebElement forgotPasswordBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/forgotPass", ElementsName.Forgot_Password_Btn);
        clickOn(forgotPasswordBtn, ElementsName.Forgot_Password_Btn);
        addLog(Status.INFO, "Clicked Forgot Password button");
    }

    public void clickSignInBtn() throws Exception {
        WebElement signInBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/signInBtn", ElementsName.SignIn_Btn);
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

    public void clickTroubleSignInBtn() throws Exception {
        WebElement troubleSignInBtn = waitForElementWithID("com.eemphasys.einspectionplus:id/troubleSign", ElementsName.Trouble_SignInBtn);
        clickOn(troubleSignInBtn, ElementsName.Trouble_SignInBtn);
        addLog(Status.INFO, "Clicked Trouble SignIn button");
    }

    public void clickOk() throws Exception {
        WebElement warningDialog = waitForElementWithID(cust.getProperty("okWarningDialog"), ElementsName.Warning_Dialog);
        clickOn(warningDialog, ElementsName.Warning_Dialog);
        waitFor(2000);
    }

    public void enterUsername(String username) throws Exception {
        WebElement enterUsernameTextBox = waitForElementWithID("com.eemphasys.einspectionplus:id/username", ElementsName.Enter_Username_TextBox);
        sendKeys(enterUsernameTextBox, username, ElementsName.Enter_Username_TextBox);
        addLog(Status.INFO, "Entered Enter Username");
    }

    public void enterPassword(String password) throws Exception {
        WebElement enterPasswordTextBox = waitForElementWithID("com.eemphasys.einspectionplus:id/password", ElementsName.Enter_Password_TextBox);
        sendKeys(enterPasswordTextBox, password, ElementsName.Enter_Password_TextBox);
        addLog(Status.INFO, "Entered Password");

    }

    public String getAppVersion() throws Exception {
        WebElement appVersion = getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'VERSION:')]"));
        System.out.println("app version" + appVersion);
        return appVersion.getText();
    }

    public void performLogin(String username, String password) throws Exception {
        enterUsername(username);
        enterPassword(password);
        clickSignInBtn();
        clickOk();
    }

}
