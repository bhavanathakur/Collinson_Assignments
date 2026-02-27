package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class HamburgerMenuScreen extends BaseScreen {
    public HamburgerMenuScreen() {
        PageFactory.initElements(new AppiumFieldDecorator(this.getDriver()), this);
    }

    public void clickHamburgerMenu() throws Exception {
        WebElement hamburgerMenu = waitForElementWithID(cust.getProperty("hamburgerMenu"), ElementsName.Hamburger_Menu);
        clickOn(hamburgerMenu, ElementsName.Hamburger_Menu);
    }

    public void clickAddEquipmentTab() throws Exception {
        WebElement addEquipmentTab = waitForElementWithXPATH(cust.getProperty("addEquipmentTab"), ElementsName.Add_Equipment_Tab);
        clickOn(addEquipmentTab, ElementsName.Add_Equipment_Tab);
    }

    public void clickMyTransactionsTab() throws Exception {

        WebElement myTransactionsTab = waitForElementWithID(cust.getProperty("myTransactionsTab"), ElementsName.My_Transactions_Tab);
        clickOn(myTransactionsTab, ElementsName.My_Transactions_Tab);
        addLog(Status.INFO, "Clicked on My Transactions Tab");
    }


    public void clickInProgressTab() throws Exception {
        WebElement inProgressTab = waitForElementWithID(cust.getProperty("inProgressTab"), ElementsName.In_Progress_Tab);
        clickOn(inProgressTab, ElementsName.In_Progress_Tab);
        addLog(Status.INFO, "Clicked on inprogress tab");
    }

    public String getCompanyAndServicePlacement() throws Exception {
        WebElement companyAndServiceElement = waitForElementWithXPATH(cust.getProperty("companyAndServiceText"), ElementsName.Company_And_Service_Element);
        return companyAndServiceElement.getText();
    }

    public void clickCycleCountTab() throws Exception {
        WebElement cycleCountTab = waitForElementWithID(cust.getProperty("cycleCountTab"), ElementsName.Cycle_Count_Tab);
        clickOn(cycleCountTab, ElementsName.Cycle_Count_Tab);
    }

    public void clickHomeTab() throws Exception {
        WebElement homeTab = waitForElementWithID(cust.getProperty("homeTab"), ElementsName.Home_Tab);
        clickOn(homeTab, ElementsName.Home_Tab);
    }


    public void clickEditIcon() throws Exception {
        WebElement editIcon = waitForElementWithXPATH(cust.getProperty("editIcon"), ElementsName.Edit_Icon);
        clickOn(editIcon, ElementsName.Home_Tab);
    }

    public void clickServiceCentre() throws Exception {
        WebElement serviceCentre = waitForElementWithXPATH(cust.getProperty("serviceCentre"), ElementsName.Service_centre);
        clickOn(serviceCentre, ElementsName.Service_centre);
    }

    public void enterServiceSearchText(String searchText) throws Exception {
        WebElement searchServiceCentre = waitForElementWithXPATH(cust.getProperty("serviceCentreSearch"), ElementsName.Service_centre_Search);
        clickOn(searchServiceCentre, ElementsName.Service_centre_Search);
        sendKeys(searchServiceCentre, searchText, ElementsName.Service_centre_Search);
        addLog(Status.INFO, "Entered Search Text");
    }


    public void clickCollectDiagnosticsBtn() throws Exception {
        WebElement collectDiagnosticBtn = waitForElementWithXPATH(cust.getProperty("collectDiagnosticBtn"), ElementsName.Collect_Diagnostics_Btn);
        clickOn(collectDiagnosticBtn, ElementsName.Collect_Diagnostics_Btn);
    }

    public String getInprogressActivityCounter() throws Exception {
        try {
            WebElement inprogressActivityCounter = waitForElementWithID(cust.getProperty("inprogressActivityCounter"), ElementsName.In_Progress_Activity_Counter);
            return inprogressActivityCounter.getText();
        } catch (NoSuchElementException e) {
            return "0";
        }
    }

    public void clickServiceCentreSearch(String serviceCentre) {
        WebElement firstServiceCentre = waitForElementWithXPATH(cust.getProperty("firstserviceCentre"), ElementsName.Service_centre_Search);
        clickOn(firstServiceCentre, ElementsName.Service_centre_Search);
    }
}
