package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class AttachMediaScreen extends BaseScreen {
    public AttachMediaScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickGalleryIcon() throws Exception {
        WebElement galleryIcon = waitForElementWithID(cust.getProperty("galleryIcon"), ElementsName.Gallery_Icon);
        clickOn(galleryIcon, ElementsName.Gallery_Icon);
        addLog(Status.INFO, "Clicked on Gallery icon");
    }

    public void clickImageTab() throws Exception {
        WebElement imageTab = waitForElementWithXPATH(cust.getProperty("imageTab"), ElementsName.Image_Tab);
        clickOn(imageTab, ElementsName.Image_Tab);
        addLog(Status.INFO, "Clicked on Image icon");
    }

    public void clickAllowFullAccess() throws Exception {
        try {
            WebElement allowBtn = waitForElementWithXPATH(cust.getProperty("imageTab"), ElementsName.Image_Tab);

            if (allowBtn != null && allowBtn.isDisplayed()) {
                clickOn(allowBtn, "allow Full access Button");
                addLog(Status.INFO, "Clicked Allow Full access button");
            } else {
                System.out.println("Allow Full access button is not displayed");
                addLog(Status.INFO, "Allow Full access button is not displayed");
            }

        } catch (TimeoutException e) {
            System.out.println("Allow Full access button is not displayed (TimeoutException)");
            addLog(Status.INFO, "Allow Full access is not displayed (TimeoutException)");
        } catch (NoSuchElementException e) {
            System.out.println("Allow Full access is not displayed (NoSuchElementException)");
            addLog(Status.INFO, "Allow Full access is not displayed (NoSuchElementException)");
        }
    }

    public void clickVideoTab() throws Exception {
        WebElement videoTab = waitForElementWithXPATH(cust.getProperty("videoTab"), ElementsName.Video_Tab);
        clickOn(videoTab, ElementsName.Video_Tab);
        addLog(Status.INFO, "Clicked on Video icon");
    }

    public void selectFile() throws Exception {
        WebElement videoFile = waitForElementWithXPATH(cust.getProperty("selectFile"), ElementsName.Selected_File);
        waitForElement(videoFile, ElementsName.Selected_File);
        clickOn(videoFile, ElementsName.Selected_File);
        addLog(Status.INFO, "Selected file from gallery");
    }


    public void syncButton() throws Exception {
        WebElement syncButton = waitForElementWithID(cust.getProperty("syncButton"), ElementsName.Selected_File);
        waitForElement(syncButton, ElementsName.Selected_File);
        clickOn(syncButton, ElementsName.Selected_File);
        addLog(Status.INFO, "Selected file from gallery");
    }

    public boolean verifySyncedIcon() throws Exception {
        WebElement syncedIcon = waitForElementWithXPATH(cust.getProperty("syncedIcon"), ElementsName.Selected_File);
        waitForElement(syncedIcon, ElementsName.Selected_File);
        return syncedIcon.isDisplayed();
    }

    public void uploadImageAndVideo() throws Exception {
       clickImageTab();
     clickGalleryIcon();
     selectFile();
     clickAddButton();
     clickGalleryIcon();
     selectFile();
     clickAddButton();
     clickVideoTab();
     clickGalleryIcon();
     selectFile();
     clickAddButton();

    }

    public void longPressSelectedFile(){
        WebElement videoFile = waitForElementWithXPATH(cust.getProperty("firstImage"), ElementsName.Selected_File);

        longPressAction(videoFile);

    }

    public void clickDoneButton() throws Exception {
        WebElement doneButton = waitForElementWithID(cust.getProperty("doneButton"), ElementsName.Done_Button);
        clickOn(doneButton, ElementsName.Done_Button);
        addLog(Status.INFO, "Clicked on Done button");
    }

    public void clickAddButton() throws Exception {
        WebElement addButton = waitForElementWithXPATH(cust.getProperty("addButton"), ElementsName.Add_Button);
        clickOn(addButton, ElementsName.Add_Button);
        addLog(Status.INFO, "Clicked on Add button");
    }
}
