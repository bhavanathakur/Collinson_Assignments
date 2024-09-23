package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckinSelectFormScreen extends BaseScreen{

    public CheckinSelectFormScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void clickCheckinTab() throws Exception{
        WebElement checkinTab = driver.findElement(By.xpath(cust.getProperty("checkinTab")));
        waitForElement(checkinTab);
        clickOn(checkinTab,ElementsName.Checkin_Tab);
        addLog(Status.INFO,"Clicked on checkin Tab");
        waitFor(2000);
    }

    public void searchCheckinDefaultForm(String defaultForm) throws Exception{
        WebElement searchBoxCheckin = driver.findElement(By.id(cust.getProperty("searchByFormNameBox")));
        waitForElement(searchBoxCheckin);
        System.out.println("Clicked search");
        clickOn(searchBoxCheckin,ElementsName.Search_Box_Checkin);
        waitFor(2000);
        sendKeys(searchBoxCheckin,defaultForm,ElementsName.Search_Box_Checkin);
        //sendKeys(searchBoxCheckin,defaultForm,ElementsName.Search_Box_Checkin);
        addLog(Status.INFO,"Entered search text for checkin form");
        System.out.println("Entered search text for checkin form");
        waitFor(2000);
    }

    public void clickCheckinDefaultForm() throws Exception{
        WebElement checkingDefaultForm = driver.findElement(By.xpath(cust.getProperty("checkinForm")));
        waitForElement(checkingDefaultForm);
        clickOn(checkingDefaultForm,ElementsName.Checkin_Default_Form);
        addLog(Status.INFO,"Clicked on Checkin default form");
        waitFor(5000);
    }

    public void clickStartNewDialog() throws Exception{
        try{
        WebElement startNewDialog = driver.findElement(By.id(cust.getProperty("startNew")));
        waitForElement(startNewDialog);
        clickOn(startNewDialog,ElementsName.startNewDialog);
        addLog(Status.INFO,"Clicked Start new dialog");
        waitFor(5000);}
        catch (Exception e){
            addLog(Status.INFO,"Start new dialog not displayed.");
        }
    }






}
