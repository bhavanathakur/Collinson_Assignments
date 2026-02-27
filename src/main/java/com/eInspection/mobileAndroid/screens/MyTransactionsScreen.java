package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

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
        WebElement verticalIcon = waitForElementWithID(cust.getProperty("verticalIcon"), ElementsName.Vertical_Icon);
        waitForPageLoadAndClick(By.xpath(cust.getProperty("loadingIcon")), verticalIcon, 20);

        addLog(Status.INFO, "Clicked on vertical icon");
    }

    public void clickDeleteBtn() throws Exception {
        WebElement deleteBtn = waitForElementWithID(cust.getProperty("deleteBtn"), ElementsName.Delete_Btn);
        clickOn(deleteBtn, ElementsName.Delete_Btn);
        addLog(Status.INFO, "Clicked on delete button");
    }




}

