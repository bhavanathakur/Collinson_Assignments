package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckoutSelectFormScreen extends BaseScreen {
    public CheckoutSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickCheckoutTab() throws Exception {
        WebElement checkoutTab = waitForElementWithXPATH(cust.getProperty("checkoutTab"), ElementsName.Checkin_Tab);
        clickOn(checkoutTab, ElementsName.Checkin_Tab);
        addLog(Status.INFO, "Clicked on checkout Tab");
    }

    public void searchCheckoutDefaultForm(String defaultForm) throws Exception {
        WebElement searchBoxCheckout = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Search_By_Form_Name_Box);
        System.out.println("Clicked search");
        clickOn(searchBoxCheckout, ElementsName.Search_By_Form_Name_Box);
        sendKeys(searchBoxCheckout, defaultForm, ElementsName.Search_By_Form_Name_Box);
        addLog(Status.INFO, "Entered search text for checkout form");
    }

    public void clickCheckoutDefaultForm() throws Exception {
        WebElement checkoutDefaultForm = getDriver().findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Checkout Default\").instance(0)"));
        clickOn(checkoutDefaultForm, ElementsName.Checkout_Default_Form);
        addLog(Status.INFO, "Clicked on checkout default form");
    }

    public void clickStartNewDialog() throws Exception {
        try {
            WebElement startNewDialog = waitForElementWithID(cust.getProperty("startNewDialog"), ElementsName.Start_New_Dialog);
            clickOn(startNewDialog, ElementsName.Start_New_Dialog);
            addLog(Status.INFO, "Clicked Start new dialog");
        } catch (Exception e) {
            addLog(Status.INFO, "Start new dialog not displayed.");
        }
    }
}