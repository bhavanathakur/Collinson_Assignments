package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class InprogressActivitiesScreen extends BaseScreen {
    public InprogressActivitiesScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public static String[] parseTransaction(String input) {
        String[] parts = input.split(" / ");
        String transactionId = parts[0].trim();
        String activityName = parts[1].trim();
        return new String[]{transactionId, activityName};
    }

    public String getInprogressTractionId() throws Exception {
        WebElement transactionId = waitForElementWithXPATH(cust.getProperty("transactionId"), ElementsName.Transaction_id);
//        waitForElement(transactionId, ElementsName.Transaction_id);
//        waitFor(2000);
        String tid;
        tid = transactionId.getText();
        String[] result = parseTransaction(tid);
        return result[0];
    }

    public String getInprogressActivityName() throws Exception {
        WebElement transactionId = waitForElementWithXPATH(cust.getProperty("transactionId"), ElementsName.Transaction_id);
//        waitForElement(transactionId, ElementsName.Transaction_id);
//        waitFor(2000);
        String tid;
        tid = transactionId.getText();
        String[] result = parseTransaction(tid);
        return result[1];
    }

    public void clickThreeDotMenu() throws Exception {
        WebElement inprogressActivityMenu = waitForElementWithID(cust.getProperty("inprogressActivityMenu"), ElementsName.Inprogress_Activity_Menu);
//        waitForElement(inprogressActivityMenu, ElementsName.Inprogress_Activity_Menu);
//        waitFor(2000);
        clickOn(inprogressActivityMenu, ElementsName.Inprogress_Activity_Menu);
        addLog(Status.INFO, "Clicked on Inprogress activity first record menu icon");
//        waitFor(2000);
    }

    public void checkThreeDotMenuDisplayed() {
        WebElement inprogressActivityMenu = waitForElementWithID(cust.getProperty("inprogressActivityMenu"), ElementsName.Inprogress_Activity_Menu);
        System.out.println("Three dot menu displayed: " + inprogressActivityMenu.isDisplayed());
        ;

    }

    public void clickContinueOption() throws Exception {
        WebElement continueOption = waitForElementWithID(cust.getProperty("continueOption"), ElementsName.Continue_Option);
//        waitForElement(continueOption, ElementsName.Continue_Option);
//        waitFor(2000);
        clickOn(continueOption, ElementsName.Continue_Option);
        addLog(Status.INFO, "Clicked on continueOption first record menu icon");
//        waitFor(4000);
    }

    public void clickSubmitOption() throws Exception {
        WebElement submitOption = waitForElementWithID(cust.getProperty("submitOption"), ElementsName.Submit_Option);
//        waitForElement(submitOption, ElementsName.Submit_Option);
//        waitFor(2000);
        clickOn(submitOption, ElementsName.Submit_Option);
        addLog(Status.INFO, "Clicked on submitOption first record menu icon");
    }

    public void clickDeleteOption() throws Exception {
        WebElement deleteOption = waitForElementWithID(cust.getProperty("deleteOption"), ElementsName.Delete_Option);
//        waitForElement(deleteOption, ElementsName.Delete_Option);
//        waitFor(2000);
        clickOn(deleteOption, ElementsName.Delete_Option);
        addLog(Status.INFO, "Clicked on deleteOption first record menu icon");
    }

    public Integer getInProgressActivitiesCount() throws Exception {
        checkThreeDotMenuDisplayed();
        boolean isScrollLeft = true;
        HashSet<String> uniqueTransactionIds = new HashSet<String>();
        while (isScrollLeft) {
            waitFor(1000);
            List<WebElement> list = driver.findElements(AppiumBy.xpath("//android.widget.TextView[@resource-id='com.eemphasys.einspectionplus:id/tvEquipmentVal']"));
            System.out.println(list);
            for (WebElement element : list) {
                System.out.println(element.getText());
                uniqueTransactionIds.add(element.getText());
            }
            String intialPageSource = driver.getPageSource();
            scrollBySmallAmount();
            String endPageSource = driver.getPageSource();
            if (intialPageSource.equals(endPageSource)) {
                isScrollLeft = false;
            }
        }
        System.out.println("unique elements" + uniqueTransactionIds);

        return uniqueTransactionIds.size();

    }

}
