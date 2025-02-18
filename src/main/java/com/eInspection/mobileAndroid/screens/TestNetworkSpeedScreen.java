package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class TestNetworkSpeedScreen extends BaseScreen {

    public TestNetworkSpeedScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickSendReportBtn() throws Exception {
        WebElement sendReportBtn = waitForElementWithID(cust.getProperty("sendReportBtn"), ElementsName.Send_Report_Btn);
//        waitForElement(sendReportBtn, ElementsName.Send_Report_Btn);
        clickOn(sendReportBtn, ElementsName.Send_Report_Btn);
        addLog(Status.INFO, "Clicked on send report btn.");
//        waitFor(3000);
    }

    public void clickTestAgainBtn() throws Exception {
        WebElement testAgainBtn = waitForElementWithXPATH(cust.getProperty("testAgainBtn"), ElementsName.Test_Again_Btn);
//        waitForElement(testAgainBtn, ElementsName.Test_Again_Btn);
        clickOn(testAgainBtn, ElementsName.Test_Again_Btn);
        addLog(Status.INFO, "Clicked on Test again btn.");
//        waitFor(3000);
    }

    public String getTestCompletedText() {
        WebElement testCompletedText = waitForElementWithXPATH(cust.getProperty("testCompletedText"), ElementsName.Test_Completed_Text);
//        waitForElement(testCompletedText, ElementsName.Test_Completed_Text);
        return testCompletedText.getText();

    }

    public Boolean checkTestCompletedText() {
        WebElement testCompletedText = waitForElementWithXPATH(cust.getProperty("testCompletedText"), ElementsName.Test_Completed_Text);
//        waitForElement(testCompletedText, ElementsName.Test_Completed_Text);
        return testCompletedText.isDisplayed();

    }

    public boolean checkDiagnosticsZipAttachment() {
        WebElement diagnosticsZipAttachment = waitForElementWithXPATH(cust.getProperty("diagnosticsZipAttachment"), ElementsName.Diagnostics_Attachment_zip);
//        waitForElement(diagnosticsZipAttachment, ElementsName.Diagnostics_Attachment_zip);
        return diagnosticsZipAttachment.isDisplayed();

    }

}

