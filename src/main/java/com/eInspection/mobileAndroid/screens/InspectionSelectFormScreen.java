package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class InspectionSelectFormScreen extends BaseScreen {

    public InspectionSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickInspectionTab() throws Exception {
        WebElement inspectionTab = waitForElementWithXPATH(cust.getProperty("inspectionTab"), ElementsName.Inspection_Tab);
//        waitForElement(inspectionTab, ElementsName.Inspection_Tab);
        clickOn(inspectionTab, ElementsName.Inspection_Tab);
        addLog(Status.INFO, "Clicked on inspection Tab");
//        waitFor(2000);
    }

    public void searchInspectionDefaultForm(String defaultForm) throws Exception {
//        WebElement searchBoxInspection = waitForElementWithID(cust.getProperty("searchByFormNameBox")));
        WebElement searchBoxInspection = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Search_By_Form_Name_Box);
        waitForElement(searchBoxInspection, ElementsName.Search_By_Form_Name_Box);
        System.out.println("Clicked search");
        clickOn(searchBoxInspection, ElementsName.Search_By_Form_Name_Box);
//        waitFor(2000);
        sendKeys(searchBoxInspection, defaultForm, ElementsName.Search_By_Form_Name_Box);
        System.out.println("entered text");
        addLog(Status.INFO, "Entered search text for inspection form");
//        waitFor(2000);
    }

    public void clickInspectionDefaultForm() throws Exception {
        WebElement inspectionDefaultForm = waitForElementWithXPATH(cust.getProperty("inspectionForm"), ElementsName.Inspection_Default_Form);
//        waitForElement(inspectionDefaultForm, ElementsName.Inspection_Default_Form);
        clickOn(inspectionDefaultForm, ElementsName.Inspection_Default_Form);
        addLog(Status.INFO, "Clicked on Inspection default form");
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
