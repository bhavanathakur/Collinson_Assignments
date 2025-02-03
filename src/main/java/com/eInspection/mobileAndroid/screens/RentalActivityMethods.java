package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class RentalActivityMethods extends BaseScreen{
    AddEquipmentScreen addEquipmentScreen;
    EquipmentDetailScreen equipmentDetailScreen;
    ActionScreen actionScreen;
    DefaultFormScreen defaultFormScreen;
    CheckinSelectFormScreen checkinSelectFormScreen;
    AttachMediaScreen attachMediaScreen;
    EquipmentHistoryScreen equipmentHistoryScreen;
    SearchResultScreen searchResultScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;
    CustomerConfiguration customerConfiguration;

    public RentalActivityMethods() {
        super();
        addEquipmentScreen = new AddEquipmentScreen();
        equipmentDetailScreen = new EquipmentDetailScreen();
        actionScreen = new ActionScreen();
        defaultFormScreen = new DefaultFormScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
        attachMediaScreen = new AttachMediaScreen();
        customerConfiguration = new CustomerConfiguration();
        equipmentHistoryScreen = new EquipmentHistoryScreen();
    }

    public void rentalCheckoutActivity() throws Exception{
        addLog(Status.INFO, "Starting Check-out activity");
        scrollGesture("Model");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckoutTab();
        waitFor(2000);
        checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckOutForm());
        checkoutSelectFormScreen.clickCheckoutDefaultForm();
        checkoutSelectFormScreen.clickStartNewDialog();

        waitFor(2000);
        defaultFormScreen.clickCameraIcon();
        waitFor(2000);
        attachMediaScreen.clickImageTab();
        waitFor(2000);
        attachMediaScreen.clickGalleryIcon();
        waitFor(5000);
        attachMediaScreen.selectFile();
        waitFor(2000);
        attachMediaScreen.clickDoneButton();
        waitFor(2000);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(3000);
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        waitFor(10000);

        defaultFormScreen.clickYesOnSOAlreadyGenerated();
        defaultFormScreen.clickOkButton();
        Thread.sleep(7000);
        equipmentHistoryScreen.clickBackBtn();
        waitFor(8000);

    }

    public void rentalCheckinActivity() throws Exception{

        //       Check-in activity
        addLog(Status.INFO, "Starting Check-in activity");
        scrollGesture("Model");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        waitFor(3000);
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        driver.hideKeyboard();
        waitFor(3000);
        checkinSelectFormScreen.clickStartNewDialog();
        waitFor(2000);
        waitFor(2000);
        defaultFormScreen.clickCameraIcon();
        waitFor(2000);
        attachMediaScreen.clickImageTab();
        waitFor(2000);
        attachMediaScreen.clickGalleryIcon();
        waitFor(5000);
        attachMediaScreen.selectFile();
        waitFor(2000);
        attachMediaScreen.clickDoneButton();
        waitFor(2000);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(5000);
        defaultFormScreen.clickSignatureTab();
        waitFor(2000);
        defaultFormScreen.performActivitySignature();
        waitFor(5000);
        defaultFormScreen.clickOkButton();
        Thread.sleep(15000);
        equipmentHistoryScreen.clickBackBtn();
    }


}
