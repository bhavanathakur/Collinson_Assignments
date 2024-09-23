package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckoutSelectFormScreen extends BaseScreen{
    public CheckoutSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickCheckoutTab() throws Exception{
        WebElement checkoutTab = driver.findElement(By.xpath(cust.getProperty("checkoutTab")));
        waitForElement(checkoutTab);
        clickOn(checkoutTab,ElementsName.Checkin_Tab);
        addLog(Status.INFO,"Clicked on checkout Tab");
        waitFor(2000);
    }

    public void searchCheckoutDefaultForm(String defaultForm) throws Exception{
        WebElement searchBoxCheckout = driver.findElement(By.id(cust.getProperty("searchByFormNameBox")));
        waitForElement(searchBoxCheckout);
        System.out.println("Clicked search");
        clickOn(searchBoxCheckout,ElementsName.Search_Box_Checkin);
        waitFor(2000);
        sendKeys(searchBoxCheckout,defaultForm,ElementsName.Search_Box_Checkin);
        addLog(Status.INFO,"Entered search text for checkin form");
        System.out.println("Entered search text for checkin form");
        waitFor(2000);
    }

    public void clickCheckoutDefaultForm() throws Exception{
        WebElement checkoutDefaultForm = driver.findElement(By.xpath(cust.getProperty("checkoutForm")));
        waitForElement(checkoutDefaultForm);
        clickOn(checkoutDefaultForm,ElementsName.Checkin_Default_Form);
        addLog(Status.INFO,"Clicked on checkout default form");
        waitFor(5000);
    }

    public void clickStartNewDialog() throws Exception {
        try {
            WebElement startNewDialog = driver.findElement(By.id(cust.getProperty("startNew")));
            waitForElement(startNewDialog);
            clickOn(startNewDialog, ElementsName.startNewDialog);
            addLog(Status.INFO, "Clicked Start new dialog");
            waitFor(5000);
        } catch (Exception e) {
            addLog(Status.INFO, "Start new dialog not displayed.");
        }

    }
}