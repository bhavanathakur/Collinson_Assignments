package com.eInspection.mobileAndroid.screens;


import com.eInspection.mobileAndroid.utils.ExcelReader;

public class CustomerConfiguration extends BaseScreen {

    static String serviceURL;
    static String environment;
    static String tenant_code;
    static String version;
    static ExcelReader reader;
    public String abc;

    public CustomerConfiguration() {
        reader = new ExcelReader(Constants.CustomerDetailsFile);
        System.out.println("File read");

    }

    public String getVersion() {
        this.version = reader.getCellData(customerName, "version*", 2);
        return version;
    }

    public String getServiceURL() {
        this.abc = reader.getCellData(customerName, "service_url*", 2);
        return abc;
    }

    public String getTenant_code() {
        this.tenant_code = reader.getCellData(customerName, "tenant_code*", 2);
        return tenant_code;
    }
}
