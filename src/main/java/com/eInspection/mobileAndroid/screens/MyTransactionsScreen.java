package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import com.google.gson.internal.bind.util.ISO8601Utils;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MyTransactionsScreen extends BaseScreen{
    public MyTransactionsScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

public void clickContinueBtn() throws Exception {
    WebElement continueBtn = waitForElementWithID(cust.getProperty("continueBtn"), ElementsName.Continue_Btn);
    clickOn(continueBtn, ElementsName.Continue_Btn);
    addLog(Status.INFO, "Clicked on continue button");
}

    public void clickVerticalIcon() throws Exception {
        WebElement verticalIcon = waitForElementWithXPATH(cust.getProperty("verticalIcon"), ElementsName.Vertical_Icon);
        waitForPageLoadAndClick(By.xpath(cust.getProperty("loadingIcon")), verticalIcon, 20);
        addLog(Status.INFO, "Clicked on vertical icon");
    }

    public static String[] parseTransaction(String input) {
        String[] parts = input.split(" / ");
        String transactionId = parts[0].trim(); String activityName = parts[1].trim();
        return new String[]{transactionId, activityName}; }


    public String getInprogressTractionId() throws Exception {
        List<WebElement> transactionId = getDriver().findElements(By.xpath(cust.getProperty("transactionID")));
        String tid = transactionId.get(1).getText(); String[] result = parseTransaction(tid);
        return result[0]; }

    public boolean isTransactionIdPresent(String transactionId) {

        List<WebElement> meters = getDriver().findElements(
                By.xpath("//android.widget.TextView[@resource-id='com.eemphasys.einspectionpluscontainerapp:id/tvEquipmentVal']")
        );

        for (WebElement meter : meters) {
            if (meter.getText().contains(transactionId)) {
                return true;   // transaction ID still present
            }
        }
        return false;  // transaction ID not present
    }
    public void clickDeleteBtn() throws Exception {
        WebElement deleteBtn = waitForElementWithID(cust.getProperty("deleteBtn"), ElementsName.Delete_Btn);
        clickOn(deleteBtn, ElementsName.Delete_Btn);
        addLog(Status.INFO, "Clicked on delete button");
    }

    public void clickIdmFilter() throws Exception {
        WebElement idmFilter = waitForElementWithID(cust.getProperty("idmFilter"), ElementsName.IDM_Filter);
        clickOn(idmFilter, ElementsName.IDM_Filter);
        addLog(Status.INFO, "Clicked on IDM filter");
    }

    public void clickFailedStatus() throws Exception {
        WebElement failedStatus = waitForElementWithXPATH(cust.getProperty("failedStatus"), ElementsName.Failed_Status);
        clickOn(failedStatus, ElementsName.Failed_Status);
        addLog(Status.INFO, "Clicked on Failed status");
    }

    public void clickDraftStatus() throws Exception {
        WebElement draftStatus = waitForElementWithXPATH(cust.getProperty("draftStatus"), ElementsName.Draft_Status);
        clickOn(draftStatus, ElementsName.Draft_Status);
        addLog(Status.INFO, "Clicked on Draft status");

    }

    public void clickApplyFilter() throws Exception {
        WebElement applyFilterBtn = waitForElementWithXPATH(cust.getProperty("applyFilterBtn"), ElementsName.Apply_Filter_Btn);
        clickOn(applyFilterBtn, ElementsName.Apply_Filter_Btn);
        addLog(Status.INFO, "Clicked on Apply Filter button");
    }

    public void clickYesBtnForFilter() throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement yesButtonForFilter = wait.until
                    (ExpectedConditions.visibilityOfElementLocated(
                            By.xpath(cust.getProperty("yesButtonForFilter"))));

            yesButtonForFilter.click();
            addLog(Status.INFO, "✅ Clicked Yes Button.");
        } catch (Exception e) {
            System.out.println("Yes button is not displayed: " + e.getMessage());
            addLog(Status.INFO, "Continuing without clicking Yes Button.");
        }
    }

    public void clickClearFilter() throws Exception {
        WebElement clearFilterBtn = waitForElementWithXPATH(cust.getProperty("clearAlBtn"), ElementsName.Clear_Filter_Btn);
        clickOn(clearFilterBtn, ElementsName.Clear_Filter_Btn);
        addLog(Status.INFO, "Clicked on Clear Filter button");
    }

    public void clickActivityStatus() throws Exception {
        WebElement activityStatus = waitForElementWithXPATH(cust.getProperty("activityStatus"), ElementsName.Activity_Status);
        clickOn(activityStatus, ElementsName.Activity_Status);
        addLog(Status.INFO, "Clicked on Activity status");
    }



}

