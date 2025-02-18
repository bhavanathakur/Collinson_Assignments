package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckoutSelectFormScreen extends BaseScreen {
    public CheckoutSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickCheckoutTab() throws Exception {
        WebElement checkoutTab = waitForElementWithXPATH(cust.getProperty("checkoutTab"), ElementsName.Checkin_Tab);
//        waitForElement(checkoutTab, ElementsName.Checkin_Tab);
        clickOn(checkoutTab, ElementsName.Checkin_Tab);
        addLog(Status.INFO, "Clicked on checkout Tab");
//        waitFor(2000);
    }

    public void searchCheckoutDefaultForm(String defaultForm) throws Exception {
        WebElement searchBoxCheckout = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Search_By_Form_Name_Box);
//        waitForElement(searchBoxCheckout, ElementsName.Search_By_Form_Name_Box);
        System.out.println("Clicked search");
        clickOn(searchBoxCheckout, ElementsName.Search_By_Form_Name_Box);
//        waitFor(2000);
        sendKeys(searchBoxCheckout, defaultForm, ElementsName.Search_By_Form_Name_Box);
        addLog(Status.INFO, "Entered search text for checkout form");
//        waitFor(2000);
    }

    public void clickCheckoutDefaultForm() throws Exception {
        WebElement checkoutDefaultForm = waitForElementWithXPATH(cust.getProperty("checkoutForm"), ElementsName.Checkout_Default_Form);
//        waitForElement(checkoutDefaultForm, ElementsName.Checkout_Default_Form);
        clickOn(checkoutDefaultForm, ElementsName.Checkout_Default_Form);
        addLog(Status.INFO, "Clicked on checkout default form");
//        waitFor(5000);
    }

    public void clickStartNewDialog() throws Exception {
        try {
            WebElement startNewDialog = waitForElementWithID(cust.getProperty("startNewDialog"), ElementsName.Start_New_Dialog);
//            waitForElement(startNewDialog, ElementsName.Start_New_Dialog);
            clickOn(startNewDialog, ElementsName.Start_New_Dialog);
            addLog(Status.INFO, "Clicked Start new dialog");
//            waitFor(5000);
        } catch (Exception e) {
            addLog(Status.INFO, "Start new dialog not displayed.");
        }

    }
}