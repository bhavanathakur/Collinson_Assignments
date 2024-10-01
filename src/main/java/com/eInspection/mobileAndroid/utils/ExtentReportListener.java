package com.eInspection.mobileAndroid.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;
import com.eInspection.mobileAndroid.screens.BaseScreen;
import com.eInspection.mobileAndroid.screens.Constants;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;


public class ExtentReportListener extends BaseScreen implements ITestListener {

    public static String testSuiteName;
    public static int total_tests;
    public static int pass_tests;
    public static int fail_tests;
    public static int skip_tests;
    public static String startTime;
    public static String endTime;
    public static int retries = 0;
    public static String test_status;
    public static List<String> retriedMethodList = new ArrayList<>();
    public static ArrayList<String> fail_testList = new ArrayList<String>();
    public static String date;
    public static String FILE_NAME = new Date().getTime() + "__" + customerName + "__" + "eInspection_Android_Test.html";
    public static String destination;
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
    public static ArrayList<String> test_testList = new ArrayList<String>();
    public static ArrayList<String> test_statusList = new ArrayList<String>();
    public static ArrayList<String> pass_testList = new ArrayList<String>();
    public static ArrayList<String> fail_reasonList = new ArrayList<String>();
    public static ArrayList<String> screenshot_List = new ArrayList<String>();

    ExtentReportListener extentReportListener;

    public ExtentReportListener() throws IOException {
    }

    private static ExtentReports init() {

        Path path = Paths.get(Constants.OUTPUT_FOLDER);
        // if directory exists?
        if (!Files.exists(path)) {
            try {
                Files.createDirectories(path);
            } catch (IOException e) {
                // fail to create directory
                e.printStackTrace();
            }
        }
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(Constants.OUTPUT_FOLDER + FILE_NAME);
        htmlReporter.config().setDocumentTitle("eInspectionAndroid Automation Test Results");
        htmlReporter.config().setReportName("eInspectionAndroid Automation Test Results");
        htmlReporter.config().setTheme(Theme.STANDARD);
        htmlReporter.viewConfigurer().viewOrder().as(
                new ViewName[]{ViewName.DASHBOARD, ViewName.TEST, ViewName.LOG}
        ).apply();

        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setReportUsesManualConfiguration(true);

        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Customer", customerName);
        extent.setSystemInfo("Environment", environment);

        return extent;
    }

    public static synchronized ExtentTest getTest() {
        return (ExtentTest) test.get();
    }

    public synchronized void onStart(ITestContext context) {

        System.out.println("Test Suite started!");

    }

    public synchronized void onFinish(ITestContext context) {

        try {
            extentReportListener = new ExtentReportListener();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        total_tests = context.getAllTestMethods().length;
        pass_tests = context.getPassedTests().size();
        fail_tests = context.getFailedTests().size();
        skip_tests = context.getSkippedTests().size() - ExtentReportListener.retries;

        System.out.println("Total tests run: " + total_tests);
        System.out.println("Passes: " + pass_tests);
        System.out.println("Failures: " + fail_tests);
        System.out.println("Skips: " + skip_tests);
        System.out.println("retries: " + retries);
        extent.flush();

        endTime = test.get().getModel().getEndTime().toString();
        System.out.println("end" + endTime);

        extentReportListener.sendMail();

        test.remove();
    }

    public synchronized void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        testSuiteName = result.getTestContext().getSuite().getName();
        System.out.println(methodName + " started!");
        ExtentTest extentTest = extent.createTest(result.getMethod().getDescription(),
                result.getMethod().getDescription());

        if (startTime == null) {
            // Set the start time for the test
            extentTest.getModel().setStartTime(getTime(result.getStartMillis()));
            // Get the start time as a string and assign it to startTime
            startTime = getTime(result.getStartMillis()).toString();
        }

//p    extentTest.assignCategory(result.getTestContext().getSuite().getName());
        //       extentTest.assignCategory(result.getMethod().getGroups());

        /*
         * methodName = StringUtils.capitalize(StringUtils.join(StringUtils.
         * splitByCharacterTypeCamelCase(methodName), StringUtils.SPACE));
         */

        test.set(extentTest);
        test.get().getModel().setStartTime(getTime(result.getStartMillis()));
        date = getTime(result.getStartMillis()).toString();
        test_testList.add(result.getMethod().getDescription());


        if (result.getTestContext().getSkippedTests().getResults(result.getMethod()).size() > 0) {


        } else {
            total_tests += 1;
        }

    }

    public synchronized void onTestSuccess(ITestResult result) {
        System.out.println((result.getMethod().getMethodName() + " passed!"));
//p    test = extent.createTest(result.getName(), "This test case is passed");
        test.get().pass("Test Passed");
        test.get().getModel().setEndTime(getTime(result.getEndMillis()));

        if (result.getStatus() == ITestResult.SUCCESS) {
            pass_tests += 1;
        }

        test_status = String.valueOf(test.get().getStatus());
        test_statusList.add(test_status);
        fail_reasonList.add("NA");
        screenshot_List.add("NA");
        pass_testList.add(result.getMethod().getDescription());
        System.out.println(test_statusList.toString());
    }    private static ExtentReports extent = init();

    public synchronized void onTestFailure(ITestResult result) {
        System.out.println((result.getMethod().getMethodName() + " failed!"));

        test.get().fail(result.getThrowable());
        test.get().fail("Test Failed");
        test.get().getModel().setEndTime(getTime(result.getEndMillis()));

        try {
            //System.out.println("Take Screenshot");
            test.get().addScreenCaptureFromPath(getScreenshot());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (result.getStatus() == ITestResult.FAILURE) {
            fail_tests += 1;
        }


//        fail_testList.add(result.getMethod().getDescription());
//        //outerArrayList.add((ArrayList<String>) fail_testList);
//        System.out.println(fail_testList.toString());

        test_status = String.valueOf(test.get().getStatus());
        test_statusList.add(test_status);
        System.out.println("test status is" + test_status);
        fail_testList.add(result.getMethod().getDescription());
        fail_reasonList.add(failureMessage);
        try {
            screenshot_List.add(getScreenshot());
        } catch
        (IOException e) {
            throw new RuntimeException(e);
        }
        //outerArrayList.add((ArrayList<String>) fail_testList);
        System.out.println(test_statusList.toString());

    }

    public synchronized void onTestSkipped(ITestResult result) {
        System.out.println((result.getMethod().getMethodName() + " Skipped!"));
        test.get().getModel().setEndTime(getTime(result.getEndMillis()));


        if (result.getStatus() == ITestResult.SKIP && ExtentReportListener.retriedMethodList.contains(result.getMethod().getMethodName())) {
            System.out.println("test is removed");
            extent.removeTest(test.get());
            test_testList.remove(result.getMethod().getDescription());

        } else {
            skip_tests += 1;
        }

        test.get().skip(result.getThrowable());
        test.get().skip("Test Skipped");

    }

    private Date getTime(long millis) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(millis);
        return calendar.getTime();
    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }

    public String getScreenshot() throws IOException {

        String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String destination = System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator + dateName + ".png";
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);
        return destination;

//        String screenshotfileName = "E:" + File.separator + "EETRoot" + File.separator + "Automation" + File.separator + "Project" + File.separator + "MobiusoReport" + File.separator + "Images" + File.separator + dateName + ".jpeg";;
//        System.out.println(screenshotfileName);
//        File finalDestination = new File(screenshotfileName);
//        FileUtils.copyFile(source, finalDestination);
//        String destination = "https://automation2.e-emphasys.com:8081/" + "MobiusoReport/" + "Images/" + dateName + ".jpeg";
//        System.out.println(destination);
//        return destination;
    }

    public String generateFailedTestsTable() {
        StringBuilder html = new StringBuilder();
        html.append("<table border='1'>");
        html.append("<tr><th>Failed Tests</th></tr>");
        for (String failTests : fail_testList) {
            html.append("<tr>");
            html.append("<td style='width:auto'>").append(failTests).append("</td>");
            html.append("</tr>");
        }
        html.append("</table>");
        String htmlTable = html.toString();
        ;
        return htmlTable;
    }

    public String generateTestsResultTable() {
        StringBuilder html = new StringBuilder();
        html.append("<table border='1'>");
        html.append("<tr><th>Tests</th><th>Status</th><th>Actual Result</th><th>Screenshot</th></tr>");
        for (int i = 0; i < test_testList.size(); i++) {
            html.append("<tr>");
            html.append("<td style='width:auto'>").append(test_testList.get(i)).append("</td>");
            for (int j = 0; j < test_statusList.size(); j++) {
                if (i == j) {


                    if (test_statusList.get(j).equals("Pass")) {
                        html.append("<td style='width:auto;background-color:#77DD77;'>").append(test_statusList.get(j)).append("</td>");

                    } else {
                        html.append("<td style='width:auto;background-color:#ED1C24'>").append(test_statusList.get(j)).append("</td>");
                    }
                }

            }
            for (int k = 0; k < fail_reasonList.size(); k++) {
                if (i == k) {
                    html.append("<td style='width:auto'>").append(fail_reasonList.get(k)).append("</td>");
                }
            }
            for (int l = 0; l < screenshot_List.size(); l++) {
                if (i == l) {
                    html.append("<td style='width:auto'>").append(screenshot_List.get(l)).append("</td>");
                }
            }
        }
        html.append("</table>");
        String htmlTable = html.toString();
        return htmlTable;
    }

    @AfterSuite(alwaysRun = true)
    public void sendMail() {

        Properties props = new Properties();

        props.put("mail.smtp.auth", true);
        props.put("mail.smtp.ssl.enable", true);
        props.put("mail.smtp.port", "465");
        props.put("mail.smtp.host", "smtp.gmail.com");

//        props.put("mail.smtp.auth", "true");
//        props.put("mail.smtp.starttls.enable", "true");
//        props.put("mail.smtp.host", "outlook.office365.com");
//        props.put("mail.smtp.port", "25");
//        props.put("java.net.preferIPv4Stack", "true");
//        props.put("mail.smtp.starttls.required", "true");
//        props.put("mail.smtp.ssl.protocols", "TLSv1.2");


        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(Constants.Email_USERNAME, Constants.Email_PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(Constants.Email_USERNAME));

            Date dNow = new Date();
            SimpleDateFormat ftFile = new SimpleDateFormat("yyyy-MM-dd_hh.mm.ss");

            message.setRecipients(Message.RecipientType.TO,
//                                  InternetAddress.parse("nmasekar@e-emphasys.com,akshay@mobiuso.com,agangan@vitaledge.com,spathare@e-emphasys.com,rani@mobiuso.com,sagar@mobiuso.com,lsabat@e-emphasys.com,rjoseph@e-emphasys.com,admello@e-emphasys.com"));

<<<<<<< HEAD
                    InternetAddress.parse
                            ("sagar@mobiuso.com"));

=======
                    InternetAddress.parse("rani@mobiuso.com"));
>>>>>>> ad887810321fec469092fa9c33a52ffccdd933b6
            //,sagar@mobiuso.com,bhavana.thakur@mobiuso.com,akshay@mobiuso.com

            String subject = "";
            if (fail_tests > 0) {
                subject = "Attention !!! Failed Test Automation Report Of eInspection Android";

            } else {
                subject = "Test Automation Report Of eInspection Android";
            }

            message.setSubject(subject + ftFile.format(dNow));


            Multipart multipart = new MimeMultipart();

            MimeBodyPart messageBodyPart = new MimeBodyPart();
            MimeBodyPart attachment = new MimeBodyPart();


            String final_Result = "";

            String failcount = "";
            String fail_Result = "";
            String pass_Result = "";
            if (fail_tests > 0) {
                failcount = "<TR align = center>"
                        + "<TD WIDTH=50%, BGCOLOR=#ED1C24><Strong>Failed</Strong></TD>"
                        + "<TD WIDTH=50%, BGCOLOR=#ED1C24>" + "<Strong>"
                        + fail_tests + "</Strong>" + "</TD>" + "</TR>";
            } else {
                failcount = "<TR align = center>"
                        + "<TD WIDTH=50%, BGCOLOR=#FFD1DC>FAIL</TD>"
                        + "<TD WIDTH=50%, BGCOLOR=#FFD1DC>" + fail_tests
                        + "</TD>" + "</TR>";
            }

            if (total_tests > 0) {
                fail_Result = "<body><div><strong>Following are the test cases of automation script for eInspection Android:</strong></div><br>"

                        + generateTestsResultTable() + "<br>";
            }
//            pass_Result =  "<body><div><strong>Following are the Passed test cases of automation script for eService Tech Web:</strong></div><br>"
//
//                    + generatePassedTestsTable() + "<br>";


            messageBodyPart
                    .setText("<html>" +
                                    "<body><div><br> " + "Hello,</br>"
                                    + "<br>  </br>"
                                    + "<strong>Here is the automation test case execution status: </strong></div><br>"
                                    + "<TABLE BORDER = 1, WIDTH = 50%>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>Product Name</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>"
                                    + "eInspection Android"
                                    + "</TD>"
                                    + "</TR>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>Customer</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>"
                                    + customerName
                                    + "</TD>"
                                    + "</TR>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>Device name</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>"
                                    + deviceName
                                    + "</TD>"
                                    + "</TR>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>Test Start Time</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>"
                                    + startTime
                                    + "</TD>"
                                    + "</TR>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>Test End Time</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>"
                                    + endTime
                                    + "</TD>"
                                    + "</TR>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>Total Test Cases</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR= #6ECFF6>"
                                    + total_tests
                                    + "</TD>"
                                    + "</TR>"
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR=#77DD77>Passed</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR=#77DD77>"
                                    + pass_tests
                                    + "</TD>"
                                    + "</TR>"
                                    + failcount
                                    + "<TR align = center>"
                                    + "<TD WIDTH=50%, BGCOLOR=#FDFD96>Skipped</TD>"
                                    + "<TD WIDTH=50%, BGCOLOR=#FDFD96>"
                                    + skip_tests
                                    + "</TD>"
                                    + "</TR>"
                                    + "</TABLE>"
                                    + "<div>"
                                    + fail_Result
                                    + "<div>Find the attached test execution result files. </div><br>"
                                    + "<div>Regards,<br>QA Team</div>"
                                    + "</body></html>", "ascii",
                            "html");


            try {

                File file = new File(Constants.OUTPUT_FOLDER + FILE_NAME);
                attachment.attachFile(file);

                multipart.addBodyPart(messageBodyPart);
                multipart.addBodyPart(attachment);
            } catch (Exception e) {

                e.printStackTrace();
            }

            message.setContent(multipart);

            System.out.println("Email Sending");
            Transport.send(message);


            System.out.println("Email Sent");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }




}
