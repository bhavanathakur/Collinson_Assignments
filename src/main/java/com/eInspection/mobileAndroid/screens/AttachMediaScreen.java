package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AttachMediaScreen extends BaseScreen {
    public AttachMediaScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickGalleryIcon() throws Exception {
        WebElement galleryIcon = waitForElementWithID(cust.getProperty("galleryIcon"), ElementsName.Gallery_Icon);
//        waitForElement(galleryIcon, ElementsName.Gallery_Icon);
        clickOn(galleryIcon, ElementsName.Gallery_Icon);
        addLog(Status.INFO, "Clicked on Gallery icon");
//        waitFor(5000);

    }

    public void clickImageTab() throws Exception {
//        WebElement imageTab = waitForElementWithXPATH(cust.getProperty("imageTab")));
//        waitForElement(imageTab, ElementsName.Image_Tab);
        WebElement imageTab = waitForElementWithXPATH(cust.getProperty("imageTab"), ElementsName.Image_Tab);
        clickOn(imageTab, ElementsName.Image_Tab);
        addLog(Status.INFO, "Clicked on Image icon");
//        waitFor(3000);

    }

    public void clickVideoTab() throws Exception {
        WebElement videoTab = waitForElementWithXPATH(cust.getProperty("videoTab"), ElementsName.Video_Tab);
//        waitForElement(videoTab, ElementsName.Video_Tab);
        clickOn(videoTab, ElementsName.Video_Tab);
        addLog(Status.INFO, "Clicked on Video icon");
//        waitFor(4000);

    }

    public void selectFile() throws Exception {
        WebElement videoFile = waitForElementWithID(cust.getProperty("selectFile"), ElementsName.Selected_File);
        waitForElement(videoFile, ElementsName.Selected_File);
        clickOn(videoFile, ElementsName.Selected_File);
//        waitFor(2000);
        addLog(Status.INFO, "Selected file from gallery");
    }

    public void clickDoneButton() throws Exception {
        WebElement doneButton = waitForElementWithID(cust.getProperty("doneButton"), ElementsName.Done_Button);
//        waitForElement(doneButton, ElementsName.Done_Button);
        clickOn(doneButton, ElementsName.Done_Button);
//        waitFor(4000);
        addLog(Status.INFO, "Clicked on Done button");
    }
}
