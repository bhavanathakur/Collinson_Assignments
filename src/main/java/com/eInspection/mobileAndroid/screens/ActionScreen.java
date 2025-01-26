package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ActionScreen extends BaseScreen {

    public ActionScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickCheckinTab() throws Exception {
        WebElement checkinTab = driver.findElement(By.xpath(cust.getProperty("checkinTab")));
        waitForElement(checkinTab, ElementsName.Checkin_Tab);
        clickOn(checkinTab, ElementsName.Checkin_Tab);
        addLog(Status.INFO, "Clicked on checkin Tab.");
        waitFor(3000);
    }

    public void clickCheckoutTab() throws Exception {
        WebElement checkoutTab = driver.findElement(By.xpath(cust.getProperty("checkoutTab")));
        waitForElement(checkoutTab, ElementsName.Checkout_Tab);
        clickOn(checkoutTab, ElementsName.Checkout_Tab);
        addLog(Status.INFO, "Clicked on checkout Tab.");
        waitFor(3000);
    }

    public void clickInspectionTab() throws Exception {
        WebElement inspectionTab = driver.findElement(By.xpath(cust.getProperty("inspectionTab")));
        waitForElement(inspectionTab, ElementsName.Inspection_Tab);
        clickOn(inspectionTab, ElementsName.Inspection_Tab);
        addLog(Status.INFO, "Clicked on inspection Tab.");
        waitFor(3000);
    }


}

