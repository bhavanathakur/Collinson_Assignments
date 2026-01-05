package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ActionScreen extends BaseScreen {
    public ActionScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickCheckinTab() throws Exception {
        WebElement checkinTab = waitForElementWithXPATH(cust.getProperty("checkinTab"), ElementsName.Checkin_Tab);
        clickOn(checkinTab, ElementsName.Checkin_Tab);
        addLog(Status.INFO, "Clicked on checkin Tab.");
    }

    public void clickCheckoutTab() throws Exception {
        WebElement checkoutTab = waitForElementWithXPATH(cust.getProperty("checkoutTab"), ElementsName.Checkout_Tab);
        clickOn(checkoutTab, ElementsName.Checkout_Tab);
        addLog(Status.INFO, "Clicked on checkout Tab.");
    }

    public void clickInspectionTab() throws Exception {
        WebElement inspectionTab = waitForElementWithXPATH(cust.getProperty("inspectionTab"), ElementsName.Inspection_Tab);
        clickOn(inspectionTab, ElementsName.Inspection_Tab);
        addLog(Status.INFO, "Clicked on inspection Tab.");
    }
}

