package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AttachMediaScreen extends BaseScreen{
    public AttachMediaScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickGalleryIcon() throws Exception {
        WebElement galleryIcon = driver.findElement(By.id(cust.getProperty("gallery")));
        waitForElement(galleryIcon);
        clickOn(galleryIcon, ElementsName.galleryIcon);
        waitFor(3000);
    }

    public void clickImageTab() throws Exception{
        WebElement imageTab = driver.findElement(By.xpath(cust.getProperty("imageTab")));
        waitForElement(imageTab);
        clickOn(imageTab,ElementsName.imageTab);
        waitFor(2000);
    }

    public void clickVideoTab() throws Exception{
        WebElement videoTab = driver.findElement(By.xpath(cust.getProperty("videoTab")));
        waitForElement(videoTab);
        clickOn(videoTab,ElementsName.videoTab);
        waitFor(2000);
    }

    public void selectFile() throws Exception {
        WebElement videoFile = driver.findElement(By.id(cust.getProperty("selectFile")));
        waitForElement(videoFile);
        clickOn(videoFile,ElementsName.Video_File);
        waitFor(2000);
        addLog(Status.INFO,"Selected video file");
    }

    public void clickDoneButton() throws Exception{
        WebElement doneButton = driver.findElement(By.id(cust.getProperty("doneButton")));
        waitForElement(doneButton);
        clickOn(doneButton,ElementsName.doneButton);
        waitFor(4000);
        addLog(Status.INFO,"Clicked on Done button");
    }
}
