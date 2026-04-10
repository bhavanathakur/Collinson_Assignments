package com.eInspection.mobileAndroid.screens;

import java.io.File;

public class Constants extends BaseScreen {
    public static final long EXPLICIT_WAIT = 60;
    public static final long IMPLICIT_WAIT = 5;
    public static String ById = "id";
    public static String ByXpath = "xpath";
    public static String ByAccessibilityID = "accessibilityId";
    public static String ByUiAutomator = "uiAutomator";

    public static final String OUTPUT_FOLDER = "./Reports/";
    public static final String ConfigFile_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + "com" + File.separator + "eInspection" + File.separator + "mobileAndroid" + File.separator + "config" + File.separator + "config.properties";
    public static final String Customer_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + "com" + File.separator + "eInspection" + File.separator + "mobileAndroid" + File.separator + "config" + File.separator + "locatorlist.properties";
    public static final String appDataPath = System.getenv("APPDATA");
    public static final String AppiumJs_Path = appDataPath + File.separator + "npm" + File.separator + "node_modules" + File.separator +
            "appium" + File.separator + "build" + File.separator + "lib" + File.separator + "main.js";
    public static String ErrorMessage = " is not loaded correctly, or the Element is non editable or non-clickable";

    public static String getApkPath() {
        if (invokeByClient) {
            return "C:" + File.separator + "Automation" + File.separator + "eInspectionAndroidApk" + File.separator + "eInspectionPlus.apk";
        } else {
            return "C:" + File.separator + "Automation" + File.separator + "eInspectionAndroidApk" + File.separator + "eInspectionPlus.apk";
//            return "D:\\eInspectionPlus.apk";
        }
    }



    public static String getEmailUsername() {
        if (invokeByClient) {
            return "xappsautomation@e-emphasys.com";
        } else {
            return "testmobiuso151@gmail.com";
        }
    }

    public static String getEmailPassword() {
        if (invokeByClient) {
            return "DxTjA714322$%+!";
        } else {
            return "wxwrwmcygsesvyjl";
        }
    }


    public static String getCustomerDetailsFile() {
        if (invokeByClient) {
//            return "E:" + File.separator + "EETRoot" + File.separator + "Automation" + File.separator + "Project" + File.separator + "eServiceTechiOS" + File.separator + "eServiceTech_Customer_Details.xlsx";
            return "C:" + File.separator + "EETRoot" + File.separator + "Automation" + File.separator + "Project" + File.separator + "eInspectioniOS" + File.separator + "eInspectioniOSPlus_Customer_Details.xlsx";
        } else {
            return "./Excels" + File.separator + "eInspectionAndroidPlus_Customer_Details.xlsx";
        }
    }
    public static String getRecepientList() {
        if (invokeByClient) {
            return "nmasekar@e-emphasys.com, smarge@vitaledge.com, sshrirame@vitaledge.com,bhavana.thakur@mobiuso.com";
           // return "bhavana.thakur@mobiuso.com";
        } else {
            return "bhavana.thakur@mobiuso.com";
        }
    }

}
