package com.eInspection.mobileAndroid.screens;

import java.io.File;

public class Constants extends BaseScreen {
    public static final long EXPLICIT_WAIT = 50;
        public static final String OUTPUT_FOLDER = "./Reports/";
    public static final String ConfigFile_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + "com" + File.separator + "eInspection" + File.separator + "mobileAndroid" + File.separator + "config" + File.separator + "config.properties";
    public static final String Customer_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + "com" + File.separator + "eInspection" + File.separator + "mobileAndroid" + File.separator + "config" + File.separator + "proxima.properties";
    public static final String Client_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + "com" + File.separator + "eInspection" + File.separator + "mobileAndroid" + File.separator + "config"+ File.separator + "client.properties";
    public static final String Mobiuso_Path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java" + File.separator + "com" + File.separator + "eInspection" + File.separator + "mobileAndroid" + File.separator + "config"+ File.separator + "mobiuso.properties";

    //public static final String Apk_Path = "D:\\eInspectionPlus.apk";
    public static final String Apk_Path =  "C:" + File.separator + "Automation" + File.separator + "eInspectionAndroidApk" + File.separator + "eInspectionPlus.apk";
    public static final String appDataPath = System.getenv("APPDATA");
    public static final String AppiumJs_Path = appDataPath + File.separator + "npm" + File.separator + "node_modules" + File.separator +
            "appium" + File.separator + "build" + File.separator + "lib" + File.separator + "main.js";

    //MobiusoChanges
// public static final String CustomerDetailsFile = "D:\\Mobiuso Repo\\eInspectionAndroid\\Excels\\eInspectionPlus_Customer_Details.xlsx";
    public static final String CustomerDetailsFile ="./Excels" + File.separator + "eInspectionAndroidPlus_Customer_Details.xlsx";
//    public static final String CustomerDetailsFile = user.getProperty("customerDetailsFile");

    public static String ErrorMessage = "Testcase has been failed due to some Exception in the Application or the Page is not loaded correctly, or the Web Element is non editable or non-clickable";
    //MobiusoChanges
    public static String Email_USERNAME = "testmobiuso151@gmail.com";
    public static String Email_PASSWORD = "wxwrwmcygsesvyjl";

//    public static String Login_USERNAME = "spangale";
//    public static String Login_PASSWORD = "NrCyM653875$%+!";


    //test
}
