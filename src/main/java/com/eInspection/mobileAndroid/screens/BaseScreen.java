package com.eInspection.mobileAndroid.screens;


import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.eInspection.mobileAndroid.utils.ExcelReader;
import com.eInspection.mobileAndroid.utils.ExtentReportListener;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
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
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;
import java.util.Properties;


public class BaseScreen {
    public static AndroidDriver driver;
    public static AppiumDriverLocalService appiumService;
    public static Properties prop;
    public static Properties cust;
    public static String deviceName;
    public static String customerName;
    public static String environment;
    public static Boolean invokeByClient = false;

    public static String failureMessage;
    static ExcelReader reader;
    static WebDriverWait wait;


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
                deviceName = System.getProperty("device", prop.getProperty("device"));
            } else {
                customerName = "Proxima";
                deviceName = "estAndroid";
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @SneakyThrows
    public void initialization() {

        AppiumServiceBuilder appiumBuilder = new AppiumServiceBuilder();
//      System.out.println("This is apppiumJs path ="+Constants.AppiumJs_Path);
        appiumBuilder.withAppiumJS(new File(Constants.AppiumJs_Path)).withIPAddress("127.0.0.1").usingPort(4723).build();
        appiumService = AppiumDriverLocalService.buildService(appiumBuilder.withAppiumJS(new File(Constants.AppiumJs_Path)).withIPAddress("127.0.0.1").usingPort(4723));
        appiumService.start();

        //initializing driver
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(deviceName);

        options.setApp(Constants.getApkPath());
        options.setCapability("autoGrantPermissions", "true");
        options.setCapability("ignoreHiddenApiPolicyError", true);
        options.setCapability("–session-override", true);
        options.setCapability("appWaitActivity", "com.eemphasys.einspectionplus.view.activity.Login");
        options.setCapability("appWaitPackage", "com.eemphasys.einspectionplus");
        options.setCapability("ignoreHiddenApiPolicyError", true);
        options.setCapability("user", "10");
        options.setCapability("no-reset", false);

        try {
            driver = new AndroidDriver(new URL(" http://127.0.0.1:4723/"), options);
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Constants.IMPLICIT_WAIT));
//            wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT));
        } catch (MalformedURLException e) {
            e.printStackTrace(); // Or handle the exception in a meaningful way
        }

        if (driver == null) {
            System.out.println("Driver is null");
        } else {
            System.out.println("Driver got initialized successfully");
        }


    }

    public void longPressAction(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 5000));
    }

//    public void clickOn(WebElement element) {
//        try {
//            element.click();
//        } catch (Exception e) {
////            addLog(Status.FAIL, Constants.ErrorMessage);
//            throw e;
//        }
//    }

    public void clickOn(WebElement element, String elementName) throws Exception {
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
            driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + text + "\"));"));


        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }
    }

    public void scrollToTextPartialMatch(String partialText) {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + partialText + "\"));"));

        } catch (Exception e) {
            throw e;
        }
    }

    public void scrollToTextPartialMatchWithTextInCenter(String partialText) {
        try {
            // Scroll to the element with partial text
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + partialText + "\"));"
            ));
            waitFor(1000);

            // Center the text in the viewport
            int screenHeight = driver.manage().window().getSize().height;
            int screenWidth = driver.manage().window().getSize().width;

            // Perform a small scroll down to bring the element closer to the center
            TouchAction action = new TouchAction(driver);
            action
                    .press(PointOption.point(screenWidth / 2, screenHeight / 2)) // Start from the center
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))) // Smooth transition
                    .moveTo(PointOption.point(screenWidth / 2, screenHeight / 2 - 200)) // Move down by 50 pixels
                    .release()
                    .perform();

        } catch (Exception e) {
            System.err.println("Error while scrolling to text: " + partialText);
            e.printStackTrace();
            throw new RuntimeException("Failed to scroll to the partial text: " + partialText, e);
        }
    }
//        try {
//            // Locate the element by scrolling into view
//            WebElement element = driver.findElement(AppiumBy.androidUIAutomator(
//                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + partialText + "\"));"));
//
//            // Get screen dimensions
//            Dimension screenSize = driver.manage().window().getSize();
//            int screenHeight = screenSize.getHeight();
//            int screenCenterY = screenHeight / 2;
//
//            // Get the element's position and height
//            int elementY = element.getRect().y;
//            int elementHeight = element.getSize().height;
//            int elementCenterY = elementY + (elementHeight / 2);
//
//            // Calculate the swipe distance needed to center the element
//            int swipeDistance = elementCenterY - screenCenterY;
//
//            // Perform swipe only if necessary
//            if (swipeDistance != 0) {
//                TouchAction<?> touchAction = new TouchAction<>(driver);
//                touchAction
//                        .press(PointOption.point(0, elementCenterY))
//                        .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
//                        .moveTo(PointOption.point(0, elementCenterY - swipeDistance))
//                        .release()
//                        .perform();
//            }
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to scroll to text: " + partialText, e);
//        }}

    @SneakyThrows
    public void scrollGesture(String text) throws Exception {
        try {

            driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + text + "\"));"));

            waitFor(2000);
        } catch (NoSuchElementException e) {
            addLog(Status.INFO, "Element is not displayed on screen");
        } catch (Exception e) {
            throw e;
        }
    }

    public void scrollToLastElement() {
        // Scroll until the last element in android.widget.ScrollView
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\")).scrollToEnd(1)"));
    }

    @SneakyThrows
    public void scrollGestureByElement(WebElement element, String elementName) throws Exception {
        try {
            // Scroll to the WebElement using UiScrollable
            driver.findElement(AppiumBy.androidUIAutomator(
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }


    public void waitForElement(WebElement element, String elementName) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT));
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
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement Ele = wait.until(ExpectedConditions.elementToBeClickable(By.id(element)));
            System.out.println("Clicked on element");

            return Ele;
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
    }

    public WebElement waitForElementWithXPATH(String element, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement Ele = wait.until(ExpectedConditions.elementToBeClickable(By.id(element)));
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(element)));
            return Ele;
        } catch (Exception e) {
            failureMessage = elementName + Constants.ErrorMessage;
            addLog(Status.FAIL, failureMessage);
            throw e;
        }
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

    public void tapUsingCoordinates(int x, int y) {
        try {
            PointerInput pointerInput = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence sequence = new Sequence(pointerInput, 1)
                    .addAction(pointerInput.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                    .addAction(pointerInput.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(new Pause(pointerInput, Duration.ofMillis(150)))
                    .addAction(pointerInput.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(sequence));
        } catch (Exception e) {
//            addLog(Status.FAIL, Constants.ErrorMessage);
            throw e;
        }

    }

    public void dragAndDrop(WebElement element, int startX, int startY, int endX, int endY) throws Exception {

        try {
            Actions actions = new Actions(driver);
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

    public void assertTrue(boolean condition, String passMessage, String failMessage) {
        if (condition) {
            addLog(Status.PASS, passMessage);
        } else {
            addLog(Status.FAIL, failMessage);
        }
    }

    public boolean isEndOfPage(String pageSource) {
        return pageSource.equals(driver.getPageSource());
    }

    public void scrollTillEndOfScreen() {
        String pageSource = "";
        while (!isEndOfPage(pageSource)) {
            pageSource = driver.getPageSource();
            boolean canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "left", 390, "top", 600, "width", 200, "height", 200,
                    "direction", "down",
                    "percent", 1.0
            ));

        }
    }

    public boolean isStartOfPage(String pageSource) {
        return pageSource.equals(driver.getPageSource());
    }

    public void scrollTillTopOfScreen() {
        String pageSource = "";
        while (!isStartOfPage(pageSource)) {
            pageSource = driver.getPageSource();
            boolean canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "left", 390, "top", 600, "width", 200, "height", 1500,
                    "direction", "up",
                    "percent", 1.0
            ));
        }
    }

    //public void addLog(Status status, String message){ ExtentReportListener.getTest().log(status ,message );}


    public void clickUsingAction(WebElement element) {
        Actions actions = new Actions(driver);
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

    public void scrollBySmallAmount() {
        boolean canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                "left", 390, "top", 600, "width", 200, "height", 200,
                "direction", "down",
                "percent", 5.0
        ));
    }


}



