package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class InspectionSelectFormScreen extends BaseScreen{

    public InspectionSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickInspectionTab() throws Exception{
        WebElement inspectionTab = driver.findElement(By.xpath(cust.getProperty("inspectionTab")));
        waitForElement(inspectionTab);
        clickOn(inspectionTab,ElementsName.Checkin_Tab);
        addLog(Status.INFO,"Clicked on inspection Tab");
        waitFor(2000);
    }

    public void searchInspectionDefaultForm(String defaultForm) throws Exception{
        WebElement searchBoxInspection = driver.findElement(By.id(cust.getProperty("searchByFormNameBox")));
        waitForElement(searchBoxInspection);
        clickOn(searchBoxInspection,ElementsName.Search_By_Form_Name_Box);
        waitFor(2000);
        sendKeys(searchBoxInspection,defaultForm,ElementsName.Search_By_Form_Name_Box);
        addLog(Status.INFO,"Entered search text for inspection form");
        waitFor(2000);
    }

    public void clickInspectionDefaultForm() throws Exception{
        WebElement inspectionDefaultForm = driver.findElement(By.xpath(cust.getProperty("inspectionForm")));
        waitForElement(inspectionDefaultForm);
        clickOn(inspectionDefaultForm,ElementsName.Inspection_Default_Form);
        addLog(Status.INFO,"Clicked on Inspection default form");
        waitFor(5000);
    }

    public void clickStartNewDialog() throws Exception{
        try{
            WebElement startNewDialog = driver.findElement(By.id(cust.getProperty("startNewDialog")));
            waitForElement(startNewDialog);
            clickOn(startNewDialog,ElementsName.Start_New_Dialog);
            addLog(Status.INFO,"Clicked Start new dialog");
            waitFor(5000);}
        catch (Exception e){
            addLog(Status.INFO,"Start new dialog not displayed.");
        }
    }
}
