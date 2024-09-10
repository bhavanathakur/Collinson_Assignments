package com.eInspection.mobileAndroid.screens;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HomeScreen extends BaseScreen {


    public HomeScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public String getScreenTitle() {
        WebElement screenTitle = driver.findElement(By.id("com.eemphasys.einspectionplus:id/txtTitleForms"));
        waitForElement(screenTitle);
        System.out.println(screenTitle);
        return screenTitle.getText();

    }
}
