package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class EquipmentHistoryScreen extends BaseScreen{

    public EquipmentHistoryScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public String getEquipmentHistoryTitle() throws Exception{
        WebElement equipmentHistory = driver.findElement(By.xpath(cust.getProperty("equipmentHistory")));
        waitForElement(equipmentHistory);
        waitFor(2000);
        return equipmentHistory.getText();
    }

    public void clickFirstRecordMenu() throws Exception{
        WebElement firstRecordMenu = driver.findElement(By.id(cust.getProperty("firstRecordMenu")));
        waitForElement(firstRecordMenu);
        waitFor(2000);
        clickOn(firstRecordMenu,ElementsName.First_Record_Menu);
        addLog(Status.INFO,"Clicked on First Record Menu");
    }

    public void clickDownloadPdf() throws Exception{
        WebElement downloadPdf = driver.findElement(By.id(cust.getProperty("downloadPdf")));
        waitForElement(downloadPdf);
        waitFor(2000);
        clickOn(downloadPdf,ElementsName.Download_Pdf);
        addLog(Status.INFO,"Clicked on Download Pdf");
        waitFor(5000);
    }

    public Boolean getPdfDocTitle() throws Exception{
        WebElement pdfDocShareButton = driver.findElement(By.id(cust.getProperty("pdfDocShareButton")));
        waitForElement(pdfDocShareButton);
        waitFor(2000);
        return pdfDocShareButton.isDisplayed();
    }







}
