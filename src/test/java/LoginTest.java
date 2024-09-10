import com.eInspection.mobileAndroid.screens.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.nio.channels.Channels;


public class LoginTest extends BaseScreen {

    SettingsStartScreen settingsStartScreen;
    LoginScreen loginScreen;
    SoftAssert softAssert;
    CustomerConfiguration customerConfiguration;
    HomeScreen homeScreen;

    public LoginTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization();
        customerConfiguration = new CustomerConfiguration();
        settingsStartScreen = new SettingsStartScreen();
        loginScreen = new LoginScreen();
        softAssert = new SoftAssert();
        homeScreen = new HomeScreen();
    }


    @Test
    public void verifyLoginTest() throws Exception {

        settingsStartScreen.clickSettingsBtn();
        waitFor(3000);
        settingsStartScreen.enterServiceURL(customerConfiguration.getServiceURL());
        waitFor(3000);
        settingsStartScreen.enterTenantCode(customerConfiguration.getTenant_code());
        waitFor(3000);
        settingsStartScreen.clickSaveBtn();
        waitFor(3000);
        settingsStartScreen.clickPopupYesBtn();
        waitFor(4000);
        softAssert.assertEquals(loginScreen.getAppVersion(), customerConfiguration.getVersion());
        loginScreen.enterUsername();
        waitFor(3000);
        loginScreen.enterPassword();
        waitFor(3000);
        loginScreen.clickSignInBtn();
        waitFor(3000);
        softAssert.assertEquals(homeScreen.getScreenTitle(), "Home");
        waitFor(2000);


    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
        appiumService.stop();
    }


}
