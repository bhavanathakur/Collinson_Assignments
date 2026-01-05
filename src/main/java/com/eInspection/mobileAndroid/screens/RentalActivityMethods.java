package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class RentalActivityMethods extends BaseScreen {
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

    public void rentalCheckoutActivity() throws Exception {
        addLog(Status.INFO, "Starting Check-out activity");
        scrollGesture("Model");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckoutTab();
        checkoutSelectFormScreen.searchCheckoutDefaultForm(customerConfiguration.getDefaultCheckOutForm());
        checkoutSelectFormScreen.clickCheckoutDefaultForm();
        getDriver().hideKeyboard();
        checkoutSelectFormScreen.clickStartNewDialog();
        defaultFormScreen.clickCameraIcon();
        attachMediaScreen.clickImageTab();
        attachMediaScreen.clickGalleryIcon();
        attachMediaScreen.selectFile();
        attachMediaScreen.clickDoneButton();
        waitFor(2000);
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        waitFor(2000);
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        defaultFormScreen.clickYesOnSOAlreadyGenerated();
        defaultFormScreen.clickOkButton();
        equipmentHistoryScreen.clickBackBtn();
    }

    public void rentalCheckinActivity() throws Exception {
        addLog(Status.INFO, "Starting Check-in activity");
        scrollGesture("Model");
        equipmentDetailScreen.clickActionButton();
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        getDriver().hideKeyboard();
        checkinSelectFormScreen.clickStartNewDialog();
        defaultFormScreen.clickCameraIcon();
        attachMediaScreen.clickImageTab();
        attachMediaScreen.clickGalleryIcon();
        attachMediaScreen.selectFile();
        attachMediaScreen.clickDoneButton();
        getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
        defaultFormScreen.clickSignatureTab();
        defaultFormScreen.performActivitySignature();
        defaultFormScreen.clickOkButton();
        equipmentHistoryScreen.clickBackBtn();
    }
}
