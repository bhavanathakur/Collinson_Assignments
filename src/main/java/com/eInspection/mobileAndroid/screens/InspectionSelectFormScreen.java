package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class InspectionSelectFormScreen extends BaseScreen {
    public InspectionSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickInspectionTab() throws Exception {
        WebElement inspectionTab = waitForElementWithXPATH(cust.getProperty("inspectionTab"), ElementsName.Inspection_Tab);
        clickOn(inspectionTab, ElementsName.Inspection_Tab);
        addLog(Status.INFO, "Clicked on inspection Tab");
    }

    public void searchInspectionDefaultForm(String defaultForm) throws Exception {
        WebElement searchBoxInspection = waitForElementWithID(cust.getProperty("searchByFormNameBox"), ElementsName.Search_By_Form_Name_Box);
        waitForElement(searchBoxInspection, ElementsName.Search_By_Form_Name_Box);
        System.out.println("Clicked search");
        clickOn(searchBoxInspection, ElementsName.Search_By_Form_Name_Box);
        sendKeys(searchBoxInspection, defaultForm, ElementsName.Search_By_Form_Name_Box);
        System.out.println("entered text");
        addLog(Status.INFO, "Entered search text for inspection form");
    }


    public void clickInspectionDefaultForm(String defaultForm) throws Exception {
        WebElement serviceOrderForm = waitForElementWithXPATH("//android.widget.TextView[@resource-id=\"com.eemphasys.einspectionpluscontainerapp:id/templateListName\" and @text=\""+defaultForm+"\"]",ElementsName.Inspection_Default_Form);
        waitFor(1000);
        clickOn(serviceOrderForm, ElementsName.Inspection_Default_Form);
        addLog(Status.INFO, "Clicked on Inspection default form");
    }

    public void clickInspectionDefaultForm() throws Exception {
        WebElement inspectionDefaultForm = waitForElementWithXPATH(cust.getProperty("inspectionForm"), ElementsName.Inspection_Default_Form);
        clickOn(inspectionDefaultForm, ElementsName.Inspection_Default_Form);
        addLog(Status.INFO, "Clicked on Inspection default form");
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
