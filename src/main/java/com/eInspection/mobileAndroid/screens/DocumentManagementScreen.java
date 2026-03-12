package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class DocumentManagementScreen extends BaseScreen{

    CustomerConfiguration customerConfiguration;


    public DocumentManagementScreen(){
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
        customerConfiguration = new CustomerConfiguration();

    }

    public void selectFilter()
    {
        WebElement selectFilter = waitForElementWithID(cust.getProperty("selectFilter"), ElementsName.Select_Filter);
        clickOn(selectFilter, ElementsName.Select_Filter);
        addLog(Status.INFO, "Clicked on Select Filter Option");
    }
//
//    public void applyAttributes(){
//
//        WebElement selectFilter = waitForElementWithID(cust.getProperty("selectFilter"), ElementsName.Select_Filter);
//
//        WebElement editAttributes= waitForElement(Constants.ByClassChain, ElementsName.Apply_Attributes, cust.getProperty("applyAttributes"));
//        clickOn(editAttributes, ElementsName.Apply_Attributes);
//        addLog(Status.INFO, "Clicked on Apply Attributes Option");
//
//    }
//
//    public void clickIDMFilter()
//    {
//        WebElement idmFilter= waitForElement(Constants.ByAccessibilityID, ElementsName.Idm_Filter, cust.getProperty("idmFilter"));
//        clickOn(idmFilter, ElementsName.Idm_Filter);
//        addLog(Status.INFO, "Clicked on IDM Filter Option");
//
//    }
//
//    public void selectDocumentTypes()
//    {
//        WebElement idmFilter= waitForElement(Constants.ByClassChain, ElementsName.Idm_Filter, cust.getProperty("documentType"));
//        clickOn(idmFilter, ElementsName.Idm_Filter);
//        addLog(Status.INFO, "Clicked on document Type Option");
//    }


    public void selectAll(){
        WebElement selectAllElement = waitForElementWithXPATH(cust.getProperty("allSelect"), ElementsName.selectAllElement);
        clickOn(selectAllElement, ElementsName.selectAllElement);
        addLog(Status.INFO, "Clicked on All Option");
    }

    public void selectSales(){
        WebElement selectSalesElement = waitForElementWithXPATH(cust.getProperty("sales"), ElementsName.selectSalesElement);
        clickOn(selectSalesElement, ElementsName.selectSalesElement);
        addLog(Status.INFO, "Clicked on All Option");
    }


//    public void enterDocumentType(String documentType) throws Exception {
//        WebElement documentTypeElement = waitForElement(Constants.ByClassChain, ElementsName.documentType,cust.getProperty("documentType") );
//        clickOn(documentTypeElement, ElementsName.documentType);
//        waitFor(8000);
//        sendKeys(documentTypeElement,documentType, ElementsName.documentType);
//        waitFor(5000);
//        addLog(Status.INFO, "Entered on Document Type");
//        WebElement documentTypeOption = waitForElement(Constants.ByPredicateString, ElementsName.documentType, "name =='" + documentType + "'");;
//        clickOn(documentTypeOption, ElementsName.documentType);
//
//        addLog(Status.INFO,"Selected Document Type option");
//
//    }
//
    public void clickApplyButton()
    {
        WebElement applyButtonElement = waitForElementWithXPATH(cust.getProperty("applyButton"), ElementsName.Apply_Button);
        clickOn(applyButtonElement, ElementsName.Apply_Button);
        addLog(Status.INFO, "Clicked on Apply Filter Button");

    }

public boolean isPencilIconDisplayed(){

    try {
        WebElement pencilIconElement = waitForElementWithXPATH(cust.getProperty("editButton"), ElementsName.Pencil_Icon);
        return pencilIconElement.isDisplayed();
    } catch (TimeoutException | NoSuchElementException e) {
        return false; // return false instead of throwing
    }
}


//
//
//    public void selectRadioButton()
//    {
//        WebElement radioButton= waitForElement(Constants.ByAccessibilityID, ElementsName.Radio_Button_Synced, cust.getProperty("radioButtonUnselected"));
//        clickOn(radioButton, ElementsName.Radio_Button_Synced);
//        addLog(Status.INFO, "Clicked on Radio Button");
//
//    }
//
//    public void clickPencilIcon()
//    {
//        WebElement pencilIconElement= waitForElement(Constants.ByAccessibilityID, ElementsName.Pencil_Icon, cust.getProperty("pencil"));
//        clickOn(pencilIconElement, ElementsName.Pencil_Icon);
//        addLog(Status.INFO, "Clicked on Pencil Icon");
//
//    }
//
//    public boolean isPencilIconDisplayed()
//    {
//        try {
//            WebElement pencilIconElement = waitForElement(
//                    Constants.ByAccessibilityID,
//                    ElementsName.Pencil_Icon,
//                    cust.getProperty("pencil"));
//            return pencilIconElement.isDisplayed();
//        } catch (TimeoutException | NoSuchElementException e) {
//            return false; // return false instead of throwing
//        }
//
//    }
//
//
//    public boolean isAlertPopupDisplayed()
//    {
//        WebElement alertPopUpElement= waitForElement(Constants.ByAccessibilityID, ElementsName.Pencil_Icon, cust.getProperty("alertPopup"));
//        return alertPopUpElement.isDisplayed();
//
//    }




//
//    public void clickTickIcon()
//    {
//        WebElement tickIconElement= waitForElement(Constants.ByXpath, ElementsName.Tick_Icon, cust.getProperty("tick"));
//        clickOn(tickIconElement, ElementsName.Tick_Icon);
//        addLog(Status.INFO, "Clicked on Pencil Icon");
//
//    }
//
//
//
//    public void clickSyncButton()
//    {
//        WebElement syncButton= waitForElement(Constants.ByClassChain, ElementsName.Sync_Button, cust.getProperty("syncButton"));
//        clickOn(syncButton, ElementsName.Sync_Button);
//        addLog(Status.INFO, "Clicked on Sync Button");
//
//    }
//
//    public boolean clickOkButton()
//    {
//        try {
//            WebElement okButton= waitForElement(Constants.ByClassChain, ElementsName.Warning_Okay_Button, cust.getProperty("warningOkBtn"));
//            if (okButton.isDisplayed()) {
//                okButton.click();
//                addLog(Status.INFO, "Clicked on Ok warning Button");
//                return true;
//
//            }
//        } catch (Exception e) {
//            // no such button → return false
//        }
//        return false;
//
//    }
//
//    public boolean isIconSynced() throws Exception{
//
//        try {
//            WebElement iconSynced= waitForElement(Constants.ByAccessibilityID, ElementsName.Icon_Synced, cust.getProperty("iconSynced"));
//            if (iconSynced.isDisplayed()) {
//                addLog(Status.INFO, "Icon synced is shown");
//                return true;
//
//            }
//        } catch (Exception e) {
//
//        }
//        return false;
//    }

//    public boolean isImageSynced() throws Exception{
//
//        try {
//            WebElement isImageSyncedElement= waitForElement(Constants.ByPredicateString, ElementsName.Image_Synced, cust.getProperty("SyncedName"));
//            if (isImageSyncedElement.isDisplayed()) {
//                addLog(Status.INFO, "Image synced is shown");
//                return true;
//
//            }
//        } catch (Exception e) {
//
//        }
//        return false;
//    }
//
//    public void selectFirstImage() throws Exception {
//        WebElement imageFile = waitForElement(Constants.ByXpath, ElementsName.Selected_File, cust.getProperty("firstImage"));
//        clickOn(imageFile, ElementsName.Selected_File);
//        waitFor(2000);
//        addLog(Status.INFO, "Selected file from gallery");
//    }
//
//
//
//    public void retryUploadMedia() throws Exception {
//        final int maxAttempts = 5;
//        boolean isSuccess = false;
//
//        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
//            // 1. Try selecting image
//            selectFirstImage();
//            waitFor(2000); // small wait for dialog/UI update
//
//            if (isPencilIconDisplayed()) {
//                System.out.println("✅ Success on attempt " + attempt);
//                isSuccess = true;
//                break;
//            }
//            else if (isAlertPopupDisplayed()) {
//                System.out.println("⚠️ Warning on attempt " + attempt + " — retrying...");
//                clickOkButton(); // dismiss alert
//            }
//            else {
//                System.out.println("❌ Neither success nor warning on attempt " + attempt);
//            }
//
//            // 3. Wait before next retry (if not last attempt)
//            if (attempt < maxAttempts) {
//                Thread.sleep(60_000); // wait 1 minute before retry
//            }
//        }
//
//        // 4. Final failure check
//        if (!isSuccess) {
//            throw new AssertionError("Failed to upload media even after " + maxAttempts + " attempts.");
//        }
//    }
//
//
//
//
//    public void performPencil()
//    {
//        WebElement imageElement = waitForElement(Constants.ByClassChain, ElementsName.Image_Tab, cust.getProperty("image"));
//
//        Point loc = imageElement.getLocation();
//        Dimension size = imageElement.getSize();
//
//        int startX = loc.getX() + 20;                  // little inside from left
//        int startY = loc.getY() + size.getHeight() / 2; // vertically centered
//        int endX   = loc.getX() + size.getWidth() - 20; // little inside from right
//        int endY   = startY;                           // same Y → straight line
//
//        TouchAction action = new TouchAction(this.getDriver());
//        action
//                .press(PointOption.point(startX, startY))
//                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500))) // keep pressed
//                .moveTo(PointOption.point(endX, endY))  // draw line to the right
//                .release()
//                .perform();
//    }
}
