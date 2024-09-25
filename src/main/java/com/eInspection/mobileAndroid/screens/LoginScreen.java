package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginScreen extends BaseScreen {


    public LoginScreen() {
        super();
    }

    public void clickShowPasswordBtn() throws Exception {

        WebElement showPasswordBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/text_input_end_icon"));
        waitForElement(showPasswordBtn, ElementsName.Show_Password_Btn);
        clickOn(showPasswordBtn, ElementsName.Show_Password_Btn);
        addLog(Status.INFO, "Clicked Show Password button");
    }

    public void clickForgotPasswordBtn() throws Exception {
        WebElement forgotPasswordBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/forgotPass"));
        waitForElement(forgotPasswordBtn, ElementsName.Forgot_Password_Btn);
        clickOn(forgotPasswordBtn, ElementsName.Forgot_Password_Btn);
        addLog(Status.INFO, "Clicked Forgot Password button");
    }

    public void clickSignInBtn() throws Exception {
        WebElement signInBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/signInBtn"));
        waitForElement(signInBtn, ElementsName.SignIn_Btn);
        clickOn(signInBtn, ElementsName.SignIn_Btn);
        addLog(Status.INFO, "Clicked SignIn button");
    }

    public void clickTroubleSignInBtn() throws Exception {
        WebElement troubleSignInBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/troubleSign"));
        waitForElement(troubleSignInBtn, ElementsName.Trouble_SignInBtn);
        clickOn(troubleSignInBtn, ElementsName.Trouble_SignInBtn);
        addLog(Status.INFO, "Clicked Trouble SignIn button");
    }

    public void enterUsername(String username) throws Exception {
        WebElement enterUsernameTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/username"));
        waitForElement(enterUsernameTextBox, ElementsName.Enter_Username_TextBox);
        sendKeys(enterUsernameTextBox, username, ElementsName.Enter_Username_TextBox);
        addLog(Status.INFO, "Entered Enter Username");
    }

    public void enterPassword(String password) throws Exception {
        WebElement enterPasswordTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/password"));
        waitForElement(enterPasswordTextBox, ElementsName.Enter_Password_TextBox);
        sendKeys(enterPasswordTextBox, password, ElementsName.Enter_Password_TextBox);
        addLog(Status.INFO, "Entered Password");

    }

    public String getAppVersion() throws Exception {
        waitFor(10000);
        WebElement appVersion = driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'VERSION:')]"));
        waitForElement(appVersion, ElementsName.App_Version);
        System.out.println(appVersion);
        return appVersion.getText();
    }

    public void performLogin(String username, String password) throws Exception {
        enterUsername(username);
        waitFor(3000);
        enterPassword(password);
        waitFor(3000);
        clickSignInBtn();
        waitFor(5000);
    }

}
