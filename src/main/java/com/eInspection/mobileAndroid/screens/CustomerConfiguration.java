package com.eInspection.mobileAndroid.screens;

import com.eInspection.mobileAndroid.utils.ExcelReader;

public class CustomerConfiguration extends BaseScreen {
    static String serviceURL;
    static String environment;
    static String tenant_code;
    static String ad_login_username;
    static String ad_login_password;
    static String version;
    static ExcelReader reader;
    static String serialNumber;
    static String customerUnitNumber;
    static String customerNameEquipment;
    static String modelName;
    static String modelOption;
    static String lineOfBusiness;
    static String unitNumber;
    static String linkedIdUnitNumber;
    static String unitNumberSO;
    static String barcodeNumber;
    static String yardName;
    static String inprogressTransactionId;
    static String isDefaultFormPresentStatus;
    static String currentMeterReadingValue;
    static String lastMeterReadingValue;
    static String autoUpdateRentReady;
    static String rentReady;
    static String updateRentContractLine;
    static String defaultCheckInForm;
    static String defaultCheckOutForm;
    static String defaultInspectionForm;
    static String meterUpdateToggle;
    static String restrictActivityStatus;
    static String showExpiredUnitStatus;
    static String meterUpdateWoSOToggle;
    static String rentalUnitNumber;
    static String rentalUnitNumberPurposeValue;
    static String rentalUnitNumberUpdateContractStatus;
    static String rentalUnitNumberShowRentalUnit;
    static String showRentalDetailsStatus;
    static String expiredUnitNumber;
    static String serviceOrder;
    static String barcode_edited;
    static String manufacturerName;
    static String APP_LINK;
    static String driverName;
    static String login_username;
    static String login_password;
    static String auth_type;
    static String azure_username;
    static String azure_password;
    static String serviceOrderForm;
    static String sheetName=prop.getProperty("sheetName");


    public CustomerConfiguration() {
        reader = new ExcelReader(Constants.getCustomerDetailsFile(),sheetName);
        System.out.println("File read");
    }

    public String getVersion() {
        this.version = reader.getCellData(customerName, "version*", 2);
        return version;
    }

    public String getServiceURL() {
        this.serviceURL = reader.getCellData(customerName, "service_url*", 2);
        return serviceURL;
    }

    public String getAPPurl() {
        this.APP_LINK = reader.getCellData(customerName, "app_link*", 2);
        return APP_LINK;
    }

    public String getTenant_code() {
        this.tenant_code = reader.getCellData(customerName, "tenant_code*", 2);
        return tenant_code;
    }


    public String getADLoginUsername() {
        this.ad_login_username = reader.getCellData(customerName, "ad_login_username*", 2);
        return ad_login_username;
    }

    public String getADLoginPassword() {
        this.ad_login_password = reader.getCellData(customerName, "ad_login_password*", 2);
        return ad_login_password;
    }

    public String getAzureUsername() {
        this.azure_username = reader.getCellData(customerName, "azure_username*", 2);
        return azure_username;
    }


    public String getAzurePassword() {
        this.azure_password = reader.getCellData(customerName, "azure_password*", 2);
        return azure_password;
    }

    public String getAuth_type() {
        this.auth_type = reader.getCellData(customerName, "auth_type*", 2);
        return auth_type;
    }

    public String getSerialNumber() {
        this.serialNumber = reader.getCellData(customerName, "serial_number", 2);
        return serialNumber;
    }

    public String getRandomSerialNumber() {
        this.serialNumber = reader.getCellData(customerName, "random_serial_number", 2);
        return serialNumber;
    }

    public String getCustomerUnitNumber() {
        this.customerUnitNumber = reader.getCellData(customerName, "customer_unit_number", 2);
        return customerUnitNumber;
    }

    public void setSerialNumber() {
        reader.setCellData(customerName, "serial_number", 2, getRandomString());
    }

    public void setRandomSerialNumber() {
        reader.setCellData(customerName, "random_serial_number", 2, getRandomString());
    }

    public void setCustomerUnitNumber() {
        reader.setCellData(customerName, "customer_unit_number", 2, getRandomString());
    }

    public String getCustomerNameEquipment() {
        this.customerNameEquipment = reader.getCellData(customerName, "customer_name_equipment*", 2);
        return customerNameEquipment;
    }

    public String getModelName() {
        this.modelName = reader.getCellData(customerName, "model_name*", 2);
        return modelName;
    }

    public String getModelOption() {
        this.modelOption = reader.getCellData(customerName, "model_option*", 2);
        return modelOption;
    }

    public String getLineOfBusiness() {
        this.lineOfBusiness = reader.getCellData(customerName, "line_of_business*", 2);
        return lineOfBusiness;
    }

    public String getUnitNumber() {
        this.unitNumber = reader.getCellData(customerName, "unit_number*", 2);
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        reader.setCellData(customerName, "unit_number", 2, unitNumber);
    }

    public String getExpiredUnitNumber() {
        this.expiredUnitNumber = reader.getCellData(customerName, "expired_unit_number*", 2);
        return expiredUnitNumber;
    }

    public String getLoginUsername() {
        this.login_username = reader.getCellData(customerName, "login_username*", 2);
        return login_username;
    }

    public String getLoginPassword() {
        this.login_password = reader.getCellData(customerName, "login_password*", 2);
        return login_password;
    }

    public String getLinkedIdUnitNumber() {
        this.linkedIdUnitNumber = reader.getCellData(customerName, "linked_id_unit_number*", 2);
        return linkedIdUnitNumber;
    }

    public String getUnitNumberForSO() {
        this.unitNumberSO = reader.getCellData(customerName, "unit_number_SO*", 2);
        return unitNumberSO;
    }

    public String getdriverName() {
        this.driverName = reader.getCellData(customerName, "getDriver()_name*", 2);
        return driverName;
    }

    public String getCustomerName() {
        this.customerName = reader.getCellData(customerName, "customer_name*", 2);
        return customerName;
    }

    public String getYardName() {
        this.yardName = reader.getCellData(customerName, "yard_name*", 2);
        return yardName;
    }

    public String getServiceOrder() {
        this.serviceOrder = reader.getCellData(customerName, "service_order", 2);
        return serviceOrder;
    }

    public void setServiceOrder(String serviceOrder) {
        reader.setCellData(customerName, "service_order", 2, serviceOrder);
    }

    public String getBarcodeNumber() {
        this.barcodeNumber = reader.getCellData(customerName, "barcode_number*", 2);
        return barcodeNumber;
    }

    public void setBarcodeNumber(String barcodeNumber) {
        reader.setCellData(customerName, "barcode_number*", 2, barcodeNumber);
    }

    public String getInprogressTransactionId() {
        this.inprogressTransactionId = reader.getCellData(customerName, "inprogress_Transaction_Id", 2);
        return inprogressTransactionId;
    }

    public void setInprogressTransactionId(String inprogressTransactionId) {
        reader.setCellData(customerName, "inprogress_Transaction_Id", 2, inprogressTransactionId);
    }

    public String getDefaultFormPresentStatus() {
        this.isDefaultFormPresentStatus = reader.getCellData(customerName, "is_default_form_present_status_present*", 2);
        return isDefaultFormPresentStatus;
    }

    public String getRentalUnitNumber() {
        this.rentalUnitNumber = reader.getCellData(customerName, "rental_unit_number*", 2);
        return rentalUnitNumber;
    }

    public String getRentalUnitNumberPurposeValue() {
        this.rentalUnitNumberPurposeValue = reader.getCellData(customerName, "rental_unit_number_purpose_value*", 2);
        return rentalUnitNumberPurposeValue;
    }

    public String getRentalContractLineUnitNumber() {
        this.rentalUnitNumberUpdateContractStatus = reader.getCellData(customerName, "rental_contract_line_unit_number*", 2);
        return rentalUnitNumberUpdateContractStatus;
    }

    public String getRentalUnitNumberShowRentalUnit() {
        this.rentalUnitNumberShowRentalUnit = reader.getCellData(customerName, "rental_unit_number_show_rental_unit*", 2);
        return rentalUnitNumberShowRentalUnit;
    }

    public String getShowRentalUnitDetailsStatus() {
        this.showRentalDetailsStatus = reader.getCellData(customerName, "show_rental_details_status*", 2);
        return showRentalDetailsStatus;
    }

    public String autoRentReadyToggle() {
        this.autoUpdateRentReady = reader.getCellData(customerName, "auto_update_rent_ready*", 2);
        return autoUpdateRentReady;
    }

    public String rentReadyToggle() {
        this.rentReady = reader.getCellData(customerName, "rent_ready*", 2);
        return rentReady;
    }

    public String updateRentContractLineToggle() {
        this.updateRentContractLine = reader.getCellData(customerName, "update_rent_contract_line*", 2);
        return updateRentContractLine;
    }

    public String getDefaultCheckInForm() {
        this.defaultCheckInForm = reader.getCellData(customerName, "default_checkin_form_name*", 2);
        return defaultCheckInForm;
    }

    public String getDefaultCheckOutForm() {
        this.defaultCheckOutForm = reader.getCellData(customerName, "default_checkout_form_name*", 2);
        return defaultCheckOutForm;
    }

    public String getDefaultInspectionForm() {
        this.defaultInspectionForm = reader.getCellData(customerName, "default_inspection_form_name*", 2);
        return defaultInspectionForm;
    }

    public String getEditedBarcode() {
        this.barcode_edited = reader.getCellData(customerName, "edited_barcode_number*", 2);
        return barcode_edited;
    }

    public String getManufacturerName() {
        this.manufacturerName = reader.getCellData(customerName, "manufacturer_name*", 2);
        return manufacturerName;
    }

    public String meterUpdateToggle() {
        this.meterUpdateToggle = reader.getCellData(customerName, "meter_update_toggle*", 2);
        return meterUpdateToggle;
    }

    public String getRestrictActivityStatus() {
        this.restrictActivityStatus = reader.getCellData(customerName, "restrict_activity*", 2);
        return restrictActivityStatus;
    }

    public String meterUpdateWithoutSOToggle() {
        this.meterUpdateWoSOToggle = reader.getCellData(customerName, "meter_update_without_SO*", 2);
        return meterUpdateWoSOToggle;
    }

    public String getExpiredUnitStatus() {
        this.showExpiredUnitStatus = reader.getCellData(customerName, "show_expired_unit_status*", 2);
        return showExpiredUnitStatus;
    }

    public String getServiceOrderForm() {
        this.serviceOrderForm = reader.getCellData(customerName, "service_order_form_name*", 2);
        return serviceOrderForm;
    }
}
