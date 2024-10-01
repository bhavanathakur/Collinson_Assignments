package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomeScreen extends BaseScreen {


    public HomeScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public String getScreenTitle() {
        WebElement screenTitle = driver.findElement(By.id(cust.getProperty("screenTitle")));
        waitForElement(screenTitle,ElementsName.Sreen_Title);
        System.out.println(screenTitle);
        return screenTitle.getText();

    }   

    public void clickSerialSearch() throws Exception {
        WebElement serialSearchTab = driver.findElement(By.xpath(cust.getProperty("serialSearchTab")));
        waitForElement(serialSearchTab,ElementsName.Serial_Search_Tab);
        clickOn(serialSearchTab,ElementsName.Serial_Search_Tab);
        addLog(Status.INFO,"Clicked Serial Search tab");
        waitFor(2000);
    }


    public void clickUnitSearch() throws Exception {
        WebElement unitSearchTab = driver.findElement(By.xpath(cust.getProperty("unitSearchTab")));
        waitForElement(unitSearchTab,ElementsName.Unit_Search_Tab);
        clickOn(unitSearchTab,ElementsName.Unit_Search_Tab);
        addLog(Status.INFO,"Clicked Unit Search tab");
        waitFor(2000);
    }


}
