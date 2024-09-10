package com.eInspection.mobileAndroid.screens;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginScreen extends BaseScreen {


    public LoginScreen() {
        super();
    }

    public void clickShowPasswordBtn() {
        WebElement showPasswordBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/text_input_end_icon"));
        waitForElement(showPasswordBtn);
        clickOn(showPasswordBtn);
    }

    public void clickForgotPasswordBtn() {
        WebElement forgotPasswordBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/forgotPass"));
        waitForElement(forgotPasswordBtn);
        clickOn(forgotPasswordBtn);
    }

    public void clickSignInBtn() {
        WebElement signInBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/signInBtn"));
        waitForElement(signInBtn);
        clickOn(signInBtn);
    }

    public void clickTroubleSignInBtn() {
        WebElement troubleSignInBtn = driver.findElement(By.id("com.eemphasys.einspectionplus:id/troubleSign"));
        waitForElement(troubleSignInBtn);
        clickOn(troubleSignInBtn);
    }

    public void enterUsername() {
        WebElement enterUsernameTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/username"));
        waitForElement(enterUsernameTextBox);
        sendKeys(enterUsernameTextBox, Constants.Login_USERNAME);
    }

    public void enterPassword() {
        WebElement enterPasswordTextBox = driver.findElement(By.id("com.eemphasys.einspectionplus:id/password"));
        waitForElement(enterPasswordTextBox);
        sendKeys(enterPasswordTextBox, Constants.Login_PASSWORD);
    }

    public String getAppVersion() {
        WebElement appVersion = driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'VERSION:')]"));
        waitForElement(appVersion);
        System.out.println(appVersion);
        return appVersion.getText();

    }
}
