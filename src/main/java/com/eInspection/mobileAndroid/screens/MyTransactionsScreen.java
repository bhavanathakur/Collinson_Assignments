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




}

