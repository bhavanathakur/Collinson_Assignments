package com.eInspection.mobileAndroid.screens;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.utils.AppleModelSplitter;
import com.eInspection.mobileAndroid.utils.ExcelReader;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import lombok.SneakyThrows;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.io.*;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Properties;

public class BaseScreen {
    protected static ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();
    public static AppiumDriverLocalService appiumService;
    public static Properties prop;
    public static Properties cust;
    public static String deviceName;
    public static String customerName;
    public static String environment;
    public static Boolean invokeByClient = true;
    public static String failureMessage;
    static ExcelReader reader;
    static WebDriverWait wait;
    public String APP_URL;
    public static String IMAGE_URL = "lt://MEDIA1e7fe08c8ec94394a29d7106d286b1a4";
    public static String PDF_URL = "lt://MEDIA0bf5fdc3eedc4481b5f6053580d824e7";
    public static String VIDEO_URL = "lt://MEDIA2801838ae6b24b7286fe2e20336bdda3";
    CustomerConfiguration customerConfiguration;
    public static String userName = "xapps_lambda8%40e-emphasys.com";
    public static String accessKey = "LT_lTv5kdPaPobwBe2Vgq3qJlZIgmp1M8a047Fle0HAVYEP146";

    public BaseScreen() {
        try {
            prop = new Properties();
            cust = new Properties();
            FileInputStream ip = new FileInputStream(Constants.ConfigFile_Path);
            prop.load(ip);
            FileInputStream cu = new FileInputStream(Constants.Customer_Path);
            cust.load(cu);
            if (invokeByClient) {
                customerName = System.getProperty("customer", prop.getProperty("customer"));
                deviceName = AppleModelSplitter.splitModelName(deviceName);
                deviceName = System.getProperty("device", prop.getProperty("device"));
            } else {
                customerName = "Alpha_3.5";
                deviceName = "Galaxy S23";
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @SneakyThrows
    public void initialization(Method testMethod) {

        customerConfiguration = new CustomerConfiguration();
        APP_URL = customerConfiguration.getAPPurl();
        System.out.println("App URL : " + APP_URL);

        // -------- Test Name --------
        String testName = "EET Android Test";
        if (testMethod != null) {
            testName = testMethod.getDeclaringClass().getSimpleName()
                    + " - " + testMethod.getName();
        }

        // -------- LambdaTest Options --------
        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("user", userName);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("build", "EET - Android eInspection");
        ltOptions.put("name", testName);
        ltOptions.put("isRealMobile", true);
        ltOptions.put("devicelog", true);
        ltOptions.put("network", false);
        ltOptions.put("visual", false);
        ltOptions.put("autoGrantPermissions", true);
        ltOptions.put("uploadMedia", Arrays.asList(IMAGE_URL, VIDEO_URL, PDF_URL));

        // -------- Android Options --------
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(deviceName);          // From Jenkins / config
        options.setPlatformVersion("13"); // Example: "13"
        options.setApp(APP_URL);                    // lt://APPxxxxx
        options.setCapability("appWaitPackage", "com.eemphasys.einspectionplus");
        options.setCapability("appWaitActivity",
                "com.eemphasys.einspectionplus.view.activity.Login");
        options.setCapability("noReset", false);
        options.setCapability("newCommandTimeout", 300);

        // Attach LambdaTest options
        options.setCapability("lt:options", ltOptions);

        // -------- Driver Initialization --------
        AndroidDriver driverInstance = null;
        try {
            driverInstance = new AndroidDriver(
                    new URL("https://" + userName + ":" + accessKey + "@mobile-hub.lambdatest.com/wd/hub"),
                    options
            );
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid LambdaTest hub URL", e);
        }


        driver.set(driverInstance);

        addLog(Status.INFO, "LambdaTest Android Driver initialized successfully");
        System.out.println("LambdaTest Android Driver initialized successfully");
    }


    protected AndroidDriver getDriver() {
        return driver.get();
    }

    protected void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }

    public void longPressAction(WebElement element) {
        ((JavascriptExecutor) getDriver()).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 5000));
    }
//    public void clickOn(WebElement element) {
//        try {
//            element.click();
//        } catch (Exception e) {
////            addLog(Status.FAIL, Constants.ErrorMessage);
//            throw e;
//        }
//    }

    public void clickOn(WebElement element, String elementName)  {
        try {
            element.click();
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public void sendKeysWithKeyPress(WebElement element, String keys, Enum key) {
        try {
            element.sendKeys(keys);
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }
//    public void sendKeys(WebElement element, String keys) {
//        try {
//            element.sendKeys(keys);
//        } catch (Exception e) {
////            addLog(Status.FAIL, Constants.ErrorMessage);
//            throw e;
//        }
//    }

    public void sendKeys(WebElement element, String keys, String elementName) throws Exception {
        try {
            element.sendKeys(keys);
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public void scrollToText(String text) {
        try {
            //driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"));
            getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + text + "\"));"));
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }

    public void scrollToTextPartialMatch(String partialText) {
        try {
            getDriver().findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + partialText + "\"));"));
        } catch (Exception e) {
            throw e;
        }
    }

    public void scrollToTextPartialMatchWithTextInCenter(String partialText) {
        try {
            // Scroll to the element with partial text
            getDriver().findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + partialText + "\"));"
            ));
//            waitFor(1000);
            // Center the text in the viewport
            int screenHeight = getDriver().manage().window().getSize().height;
            int screenWidth = getDriver().manage().window().getSize().width;
            // Perform a small scroll down to bring the element closer to the center
            TouchAction action = new TouchAction(getDriver());
            action
                    .press(PointOption.point(screenWidth / 2, screenHeight / 2)) // Start from the center
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))) // Smooth transition
                    .moveTo(PointOption.point(screenWidth / 2, screenHeight / 2 - 200)) // Move down by 50 pixels
                    .release()
                    .perform();
        } catch (RuntimeException e) {
            System.err.println("Error while scrolling to text: " + partialText);
            e.printStackTrace();
//            throw new RuntimeException("Failed to scroll to the partial text: " + partialText, e);
            System.out.println("Failed to scroll to the partial text: " + partialText);
        }
    }

    @SneakyThrows
    public void scrollGesture(String text) throws Exception {
        try {
            getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + text + "\"));"));
            waitFor(2000);
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Element is not displayed on screen");
        } catch (Exception e) {
            throw e;
        }
    }

    public void scrollToLastElement() throws Exception {
        // Scroll until the last element in android.widget.ScrollView
        getDriver().findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\")).scrollToEnd(1)"));
        waitFor(1000);
    }

    @SneakyThrows
    public void scrollGestureByElement(WebElement element, String elementName) throws Exception {
        try {
            // Scroll to the WebElement using UiScrollable
            getDriver().findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().resourceId(\""
                            + element.getAttribute("resourceId") + "\"));"
            ));
            waitFor(2000);
        } catch (Exception e) {
            // Log failure message and throw the exception
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public void scrollTo(String textToFind) {



        getDriver().findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().textContains(\"" + textToFind + "\"))"
                )
        );
    }

    @SneakyThrows
    public void waitFor(int timeInmiliSeconds) throws Exception {
        try {
            Thread.sleep(timeInmiliSeconds);
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }

    public boolean isLoadingIconPresent(By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForElement(WebElement element, String elementName) {
        try {
            wait = new WebDriverWait(getDriver(), Duration.ofSeconds(Constants.EXPLICIT_WAIT));
//            wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(element)));
//            wait.until(ExpectedConditions.elementToBeClickable(element));
//            wait.until(ExpectedConditions.elementToBeClickable(element));
            wait.until(ExpectedConditions.and(ExpectedConditions.visibilityOf(element), ExpectedConditions.elementToBeClickable(element)));
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public WebElement waitForElementWithID(String element, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(Constants.EXPLICIT_WAIT));
            WebElement Ele = wait.until(ExpectedConditions.elementToBeClickable(By.id(element)));
            return Ele;
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public WebElement waitForElementWithXPATH(String element, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(Constants.EXPLICIT_WAIT));
            WebElement Ele = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(element)));
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(element)));
            return Ele;
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public boolean isElementPresent(String locatorType, String elementName, String locatorProperty) {

        try {

            String locator = cust.getProperty(locatorProperty);
            WebElement element = null;

            switch (locatorType.toLowerCase()) {

                case "id":
                    element = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id(locator)));
                    break;

                case "accessibilityid":
                    element = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId(locator)));
                    break;

                case "xpath":
                    element = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath(locator)));
                    break;

                case "androiduiautomator":
                    element = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.androidUIAutomator(locator)));
                    break;

                case "classname":
                    element = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className(locator)));
                    break;

                default:
                    addLog(Status.FAIL, "Unsupported locator type: " + locatorType);
                    return false;
            }

            if (element.isDisplayed()) {
                addLog(Status.PASS, elementName + " is displayed");
                return true;
            }

        } catch (Exception e) {
            addLog(Status.FAIL, elementName + " is not present");
        }

        return false;
    }

    public void waitForPageLoadAndClick(By loaderLocator, WebElement elementToClick, int timeoutSeconds) {

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutSeconds));

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loaderLocator));
        } catch (Exception e) {
            System.out.println("Loader not found or already disappeared");
        }

        wait.until(ExpectedConditions.elementToBeClickable(elementToClick)).click();
    }
    // Method to tap on text
    public void tapOnText(WebElement driver, String text) {
        // Find the element with the specified text and perform a tap action
        try {
            WebElement element = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")"));
            element.click();
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }


    public boolean isElementPresent(WebElement element, String elementName) {
        try {
            waitForElement(element, elementName);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void tapUsingCoordinates(int x, int y) {
        try {
            PointerInput pointerInput = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence sequence = new Sequence(pointerInput, 1)
                    .addAction(pointerInput.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                    .addAction(pointerInput.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(new Pause(pointerInput, Duration.ofMillis(150)))
                    .addAction(pointerInput.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Collections.singletonList(sequence));
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }

    public void dragAndDrop(WebElement element, int startX, int startY, int endX, int endY) throws Exception {
        try {
            Actions actions = new Actions(getDriver());
            waitFor(5000);
            actions.moveToElement(element, startX, startY)
                    .clickAndHold()
                    .moveByOffset(endX - startX, endY - startY)
                    .release()
                    .perform();
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }

    public String getRandomString() {
        return RandomStringUtils.random(6, "ABCDEFGHI123456789JKLMNOPQRSTUVWXYZ");
    }

    public String getRandomNumberString() {
        return RandomStringUtils.random(6, "123456789ABCDEabcde");
    }

    public void executeADBCommand(String command) throws IOException, InterruptedException {
        try {
            Process process = Runtime.getRuntime().exec(command);
            // Read output stream
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                // Parse output for progress information
                if (line.contains("%")) {
                    // Progress information found
                    System.out.println("File transfer progress: " + line.trim());
                }
            }
            // Wait for process to finish
            int exitCode = process.waitFor();
            if (exitCode == 0) {
                System.out.println("File transfer completed successfully.");
            } else {
                System.out.println("File transfer failed. Exit code: " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
//    public void addLog(Status status, String message) {
//        ExtentReportListener.getTest().log(status, message);
//    }

    public void addLog(Status status, String message) {
        ExtentTest test = ExtentReportListener.getTest();
        if (test != null) {
            test.log(status, message);
        } else {
            System.out.println("ExtentTest is not initialized: " + message);
        }
    }

    public void assertion(String actual, String expected, String passMessage, String failMessage) {
        if (actual.equals(expected)) {
//            addLog(Status.PASS, passMessage);
        } else {
//            addLog(Status.FAIL, failMessage);
            Assert.fail("Test failed because actual value does not match expected value");
        }
    }

    public void scrollUpAfterExitFromField() throws Exception {

        // 1️⃣ Exit from field
        try {
            getDriver().hideKeyboard();
        } catch (Exception ignored) {}
        waitFor(7000);
        JavascriptExecutor js = (JavascriptExecutor) getDriver();

        boolean canScrollMore = true;
        int maxScrolls = 8;

        while (canScrollMore && maxScrolls-- > 0) {

            canScrollMore = (Boolean) js.executeScript(
                    "mobile: scrollGesture",
                    ImmutableMap.of(
                            "left", 100,
                            "top", 200,
                            "width", 800,
                            "height", 1200,
                            "direction", "up",
                            "percent", 0.7
                    )
            );
        }
    }


    public void assertTrue(boolean condition, String passMessage, String failMessage) {
        if (condition) {
            addLog(Status.PASS, passMessage);
        } else {
            addLog(Status.FAIL, failMessage);
        }
    }

    public boolean isEndOfPage(String pageSource) {
        return pageSource.equals(getDriver().getPageSource());
    }


    public void scrollTillEndOfScreen() {

        boolean canScrollMore = true;

        while (canScrollMore) {

            canScrollMore = (Boolean) ((JavascriptExecutor) getDriver()).executeScript(
                    "mobile: scrollGesture",
                    ImmutableMap.of(
                            "left", 100,
                            "top", 100,
                            "width", 800,
                            "height", 1200,
                            "direction", "down",
                            "percent", 0.8
                    )
            );
        }
    }


    public boolean isStartOfPage(String pageSource) {
        return pageSource.equals(getDriver().getPageSource());
    }


    public void scrollTillTopOfScreen() {

        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        Dimension size = getDriver().manage().window().getSize();

        int maxSwipes = 6; // adjust if page is long

        for (int i = 0; i < maxSwipes; i++) {

            js.executeScript(
                    "mobile: swipeGesture",
                    ImmutableMap.of(
                            "left", size.getWidth() / 2,
                            "top", size.getHeight() / 4,
                            "width", 0,
                            "height", size.getHeight() / 2,
                            "direction", "down",   // finger moves down → content moves up
                            "percent", 1.0
                    )
            );
        }
    }

    //public void addLog(Status status, String message){ ExtentReportListener.getTest().log(status ,message );}

    public void clickUsingAction(WebElement element) {
        Actions actions = new Actions(getDriver());
        actions.moveToElement(element).click().perform();
    }

    public void softAssertion(String actual, String expected, String passMessage, String failMessage, SoftAssert softAssert) {
        if (actual.equals(expected)) {
            addLog(Status.PASS, passMessage);
        } else {
//        addLog(Status.FAIL, failMessage);
            softAssert.fail("Test failed because actual value [" + actual + "] does not match expected value [" + expected + "]");
            addLog(Status.FAIL, "Test failed because actual value [" + actual + "] does not match expected value [" + expected + "]," + failMessage + "");
        }
    }
    public WebElement waitForDisplayedElement(String locator, String elementName, String element) {

        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(Constants.EXPLICIT_WAIT));
            WebElement ele = null;

            if (locator.equals("accessibility id")) {
                ele = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(element)));

            } else if (locator.equals("iOSClassChain")) {
                ele = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSClassChain(element)));

            } else if (locator.equals("xpath")) {
                ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element)));

            } else if (locator.equals("name")) {
                ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(element)));

            } else if (locator.equals("predicate string")) {
                ele = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString(element)));

            } else if (locator.equals("Class name")) {
                ele = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.className(element)));
            }

            addLog(Status.PASS, elementName + " is displayed");
            return ele;

        } catch (TimeoutException e) {

            addLog(Status.INFO, elementName + " is NOT displayed (timeout reached)");

            // do not throw exception so execution continues
            return null;
        }
    }
    public void scrollBySmallAmount() {
        ((JavascriptExecutor) getDriver()).executeScript(
                "mobile: scrollGesture",
                ImmutableMap.of(
                        "left", 390,
                        "top", 600,
                        "width", 200,
                        "height", 200,
                        "direction", "down",
                        "percent", 0.05
                )
        );
    }

}



