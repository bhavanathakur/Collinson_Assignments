package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;

public class RestrictActivityMethods extends BaseScreen {
    CustomerConfiguration customerConfiguration;
    ActionScreen actionScreen;
    CheckinSelectFormScreen checkinSelectFormScreen;
    DefaultFormScreen defaultFormScreen;
    CheckoutSelectFormScreen checkoutSelectFormScreen;

    public RestrictActivityMethods() {
        super();
        customerConfiguration = new CustomerConfiguration();
        actionScreen = new ActionScreen();
        checkinSelectFormScreen = new CheckinSelectFormScreen();
        defaultFormScreen = new DefaultFormScreen();
        checkoutSelectFormScreen = new CheckoutSelectFormScreen();
    }

    public void restrictCheckinActivity() throws Exception {
        addLog(Status.INFO, "Starting Check-in activity");
        actionScreen.clickCheckinTab();
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        getDriver().hideKeyboard();
        checkinSelectFormScreen.clickStartNewDialog();
        defaultFormScreen.clickLinkedIdHeader();
        defaultFormScreen.clickLinkedIdToggleSwitch();
    }

    public void restrictCheckoutActivity() throws Exception {
        addLog(Status.INFO, "Starting Check-out activity");
        actionScreen.clickCheckoutTab();
        checkoutSelectFormScreen.searchCheckoutDefaultForm(prop.getProperty("checkout_form"));
        checkoutSelectFormScreen.clickCheckoutDefaultForm();
        getDriver().hideKeyboard();
        checkoutSelectFormScreen.clickStartNewDialog();
        defaultFormScreen.clickLinkedIdHeader();
        defaultFormScreen.clickLinkedIdToggleSwitch();
    }
}
