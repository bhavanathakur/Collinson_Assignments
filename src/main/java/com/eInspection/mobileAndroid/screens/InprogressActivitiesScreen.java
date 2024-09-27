package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class InprogressActivitiesScreen extends BaseScreen{
    public InprogressActivitiesScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public String getInprogressTractionId() throws Exception{
        WebElement transactionId = driver.findElement(By.xpath(cust.getProperty("transactionId")));
        waitForElement(transactionId, ElementsName.Transaction_id);
        waitFor(2000);
        String tid;
        tid = transactionId.getText();
        String[] result = parseTransaction(tid);
        String transactionIdNumber;
        return transactionIdNumber = result[0];
    }

    public String getInprogressActivityName() throws Exception{
        WebElement transactionId = driver.findElement(By.xpath(cust.getProperty("transactionId")));
        waitForElement(transactionId, ElementsName.Transaction_id);
        waitFor(2000);
        String tid;
        tid = transactionId.getText();
        String[] result = parseTransaction(tid);
        String transactionIdNumber;
        return transactionIdNumber = result[1];
    }

    public void clickThreeDotMenu() throws Exception{
        WebElement inprogressActivityMenu = driver.findElement(By.id(cust.getProperty("inprogressActivityMenu")));
        waitForElement(inprogressActivityMenu, ElementsName.Inprogress_Activity_Menu);
        waitFor(2000);
        clickOn(inprogressActivityMenu, ElementsName.Inprogress_Activity_Menu);
        addLog(Status.INFO,"Clicked on Inprogress activity first record menu icon");
        waitFor(2000);
    }

    public void clickContinueOption() throws Exception{
        WebElement continueOption = driver.findElement(By.id(cust.getProperty("continueOption")));
        waitForElement(continueOption, ElementsName.Continue_Option);
        waitFor(2000);
        clickOn(continueOption, ElementsName.Continue_Option);
        addLog(Status.INFO,"Clicked on continueOption first record menu icon");
        waitFor(4000);
    }

    public void clickSubmitOption() throws Exception{
        WebElement submitOption = driver.findElement(By.id(cust.getProperty("submitOption")));
        waitForElement(submitOption, ElementsName.Submit_Option);
        waitFor(2000);
        clickOn(submitOption, ElementsName.Submit_Option);
        addLog(Status.INFO,"Clicked on submitOption first record menu icon");
    }

    public void clickDeleteOption() throws Exception{
        WebElement deleteOption = driver.findElement(By.id(cust.getProperty("deleteOption")));
        waitForElement(deleteOption, ElementsName.Delete_Option);
        waitFor(2000);
        clickOn(deleteOption, ElementsName.Delete_Option);
        addLog(Status.INFO,"Clicked on deleteOption first record menu icon");
    }

    public static String[] parseTransaction(String input) {
        // Split the input string by " / "
        String[] parts = input.split(" / ");

        // parts[0] is the transaction ID, parts[1] is the activity name
        String transactionId = parts[0].trim();
        String activityName = parts[1].trim();

        return new String[]{transactionId, activityName};
    }


}
