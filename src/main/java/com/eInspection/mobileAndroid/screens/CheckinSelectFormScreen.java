package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckinSelectFormScreen extends BaseScreen {

    public CheckinSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickCheckinTab() throws Exception {
        WebElement checkinTab = waitForElementWithXPATH(cust.getProperty("checkinTab"), ElementsName.Checkin_Tab);
//        waitForElement(checkinTab, ElementsName.Checkin_Tab);
        clickOn(checkinTab, ElementsName.Checkin_Tab);
        addLog(Status.INFO, "Clicked on checkin Tab");
//        waitFor(2000);
    }

    public void searchCheckinDefaultForm(String defaultForm) throws Exception {
        WebElement searchBoxCheckin = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Search_By_Form_Name_Box);
//        waitForElement(searchBoxCheckin, ElementsName.Search_By_Form_Name_Box);
        System.out.println("Clicked search");
        clickOn(searchBoxCheckin, ElementsName.Search_By_Form_Name_Box);
//        waitFor(2000);
        System.out.println("Form type" + defaultForm);
        sendKeys(searchBoxCheckin, defaultForm, ElementsName.Search_By_Form_Name_Box);
        addLog(Status.INFO, "Entered search text for checkin form");
        System.out.println("Entered search text for checkin form");
//        waitFor(2000);
    }

    public void clickCheckinDefaultForm() throws Exception {
        WebElement checkingDefaultForm = waitForElementWithXPATH(cust.getProperty("checkinForm"), ElementsName.Checkin_Default_Form);
//        waitForElement(checkingDefaultForm, ElementsName.Checkin_Default_Form);
        clickOn(checkingDefaultForm, ElementsName.Checkin_Default_Form);
        addLog(Status.INFO, "Clicked on Checkin default form");
//        waitFor(5000);
    }

    public void clickStartNewDialog() throws Exception {
        try {
            WebElement startNewDialog = waitForElementWithID(cust.getProperty("startNewDialog"), ElementsName.Start_New_Dialog);
//            waitForElement(startNewDialog, ElementsName.Start_New_Dialog);
            clickOn(startNewDialog, ElementsName.Start_New_Dialog);
            addLog(Status.INFO, "Clicked Start new dialog");
//            waitFor(5000);
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Start new dialog not displayed. Element not found.");
        } catch (Exception e) {
            addLog(Status.INFO, "Start new dialog not displayed.");
        }
    }

    //    public void clickStartNewDialog() throws Exception{
//        try{
//        WebElement startNewDialog = waitForElementWithID(cust.getProperty("startNewDialog")));
//        waitForElement(startNewDialog,ElementsName.Start_New_Dialog);
//        clickOn(startNewDialog,ElementsName.Start_New_Dialog);
//        addLog(Status.INFO,"Clicked Start new dialog");
//        waitFor(5000);}
//        catch (Exception e){
//            addLog(Status.INFO,"Start new dialog not displayed.");
//        }
//    }
    public void clickHeaderTab() throws Exception {
        WebElement headerTab = waitForElementWithXPATH("//android.widget.TextView[@text='Header']", ElementsName.Click_Header_Tab);
//        waitForElement(headerTab, ElementsName.Click_Header_Tab);
        clickOn(headerTab, ElementsName.Click_Header_Tab);
        addLog(Status.INFO, "Clicked on header tab form");
//        waitFor(5000);
    }

    public String getMakeText() {
        WebElement makeText = driver.findElement(By.xpath(cust.getProperty("makeFieldText")));
//        String text = "make";
//        WebElement makeText = (WebElement) driver.findElements(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + text + "\")"));
        return makeText.getText();

    }

    public String getSerialNoText() {
        WebElement serialNumber = driver.findElement(By.xpath(cust.getProperty("serialNumberFieldText")));
        return serialNumber.getText();

    }

}
