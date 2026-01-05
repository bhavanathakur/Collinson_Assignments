package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckinSelectFormScreen extends BaseScreen {
    public CheckinSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickCheckinTab() throws Exception {
        WebElement checkinTab = waitForElementWithXPATH(cust.getProperty("checkinTab"), ElementsName.Checkin_Tab);
        clickOn(checkinTab, ElementsName.Checkin_Tab);
        addLog(Status.INFO, "Clicked on checkin Tab");
    }

    public void searchCheckinDefaultForm(String defaultForm) throws Exception {
        WebElement searchBoxCheckin = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Search_By_Form_Name_Box);
        System.out.println("Clicked search");
        clickOn(searchBoxCheckin, ElementsName.Search_By_Form_Name_Box);
        System.out.println("Form type" + defaultForm);
        sendKeys(searchBoxCheckin, defaultForm, ElementsName.Search_By_Form_Name_Box);
        addLog(Status.INFO, "Entered search text for checkin form");
        System.out.println("Entered search text for checkin form");
    }

    public void clickCheckinDefaultForm() throws Exception {
        WebElement checkingDefaultForm = waitForElementWithXPATH(cust.getProperty("checkinForm"), ElementsName.Checkin_Default_Form);
        clickOn(checkingDefaultForm, ElementsName.Checkin_Default_Form);
        addLog(Status.INFO, "Clicked on Checkin default form");
    }

    public void clickStartNewDialog() throws Exception {
        try {
            WebElement startNewDialog = waitForElementWithID(cust.getProperty("startNewDialog"), ElementsName.Start_New_Dialog);
            clickOn(startNewDialog, ElementsName.Start_New_Dialog);
            addLog(Status.INFO, "Clicked Start new dialog");
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Start new dialog not displayed. Element not found.");
        } catch (Exception e) {
            addLog(Status.INFO, "Start new dialog not displayed.");
        }
    }

    public void clickHeaderTab() throws Exception {
        WebElement headerTab = waitForElementWithXPATH("//android.widget.TextView[@text='Header']", ElementsName.Click_Header_Tab);
        clickOn(headerTab, ElementsName.Click_Header_Tab);
        addLog(Status.INFO, "Clicked on header tab form");
    }

    public String getMakeText() {
        WebElement makeText = getDriver().findElement(By.xpath(cust.getProperty("makeFieldText")));
        return makeText.getText();
    }

    public String getSerialNoText() {
        WebElement serialNumber = getDriver().findElement(By.xpath(cust.getProperty("serialNumberFieldText")));
        return serialNumber.getText();
    }
}
