package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class EquipmentDetailScreen extends BaseScreen {

    public EquipmentDetailScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }


    public void clickActionButton() throws Exception {
        WebElement actionButton = driver.findElement(By.id(cust.getProperty("actionButton")));
        waitForElement(actionButton, ElementsName.Action_button);
        clickOn(actionButton, ElementsName.Action_button);
        addLog(Status.INFO, "Clicked on action button.");
        waitFor(3000);
    }

    public String getOwnershipStatus() {
        WebElement ownerShipStatusText = driver.findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return ownerShipStatusText.getText();

    }

    public boolean checkRentReadyToggle() {
        try {
            WebElement rentReadyToggle = driver.findElement(By.id(cust.getProperty("rentReadyToggle")));
            return rentReadyToggle.isDisplayed();
        } catch (Exception e) {
            System.out.println("Auto rent ready toggle is not present");
            return false;
        }


    }

    public String getRentalLineStatus() {
        WebElement rentalLineStatusText = driver.findElement(By.id(cust.getProperty("ownerShipStatusText")));
        return rentalLineStatusText.getText();

    }


}
