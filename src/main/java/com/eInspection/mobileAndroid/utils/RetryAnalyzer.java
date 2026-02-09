package com.eInspection.mobileAndroid.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.ArrayList;
import java.util.List;

public class RetryAnalyzer implements IRetryAnalyzer {

    public static int retryCount = 0;
    private int maxRetryCount = 1; // You can set your desired max retry count here

    public static int retries = 0;
    public static List<String> retriedMethodList = new ArrayList<>();



    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess() && retryCount < maxRetryCount) {
            retryCount++;
            ExtentReportListener.retries++;
            ExtentReportListener.retriedMethodList.add(result.getMethod().getMethodName());
            return true;
        }
        return false;
    }
}


