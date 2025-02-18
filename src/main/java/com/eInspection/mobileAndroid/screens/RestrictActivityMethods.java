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
        //Check-in activity
        addLog(Status.INFO, "Starting Check-in activity");
        actionScreen.clickCheckinTab();
//        waitFor(8000);
        checkinSelectFormScreen.searchCheckinDefaultForm(customerConfiguration.getDefaultCheckInForm());
        checkinSelectFormScreen.clickCheckinDefaultForm();
        driver.hideKeyboard();
//        waitFor(3000);
        checkinSelectFormScreen.clickStartNewDialog();
//        waitFor(2000);

        defaultFormScreen.clickLinkedIdHeader();
        defaultFormScreen.clickLinkedIdToggleSwitch();

    }

    public void restrictCheckoutActivity() throws Exception {
        //Check-out activity
        addLog(Status.INFO, "Starting Check-out activity");
        actionScreen.clickCheckoutTab();
//        waitFor(2000);
        checkoutSelectFormScreen.searchCheckoutDefaultForm(prop.getProperty("checkout_form"));
        checkoutSelectFormScreen.clickCheckoutDefaultForm();
        driver.hideKeyboard();
//        waitFor(3000);
        checkoutSelectFormScreen.clickStartNewDialog();
//        waitFor(2000);

        defaultFormScreen.clickLinkedIdHeader();
        defaultFormScreen.clickLinkedIdToggleSwitch();

    }


}
