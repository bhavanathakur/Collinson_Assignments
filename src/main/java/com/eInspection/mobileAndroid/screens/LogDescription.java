package com.eInspection.mobileAndroid.screens;

public class LogDescription {
    public class CheckInActivityUnknownSerialNo {
        public final String CHECKIN_ACTIVITY_UNKNOWN_SERIAL_NO_PASS = "Check-in activity unknown serial matches.";
        public final String CHECKIN_ACTIVITY_UNKNOWN_SERIAL_NO_FAIL = "Check-in activity unknown serial does not match.";
        public final String CHECKIN_ACTIVITY_MANUFACTURER_PASS = "Check-in activity manufacturer matches.";
        public final String CHECKIN_ACTIVITY_MANUFACTURER_FAIL = "Check-in activity manufacturer does not matches.";
    }

    public class AddEquipmentTestLogs {
        public final String VERIFY_ADD_EQUIPMENT_TEST_START = "Verify add new equipment test started";
        public final String VERIFY_ADD_EQUIPMENT_RANDOM_SERIAL_NUMBER_TEST_START = "Verify add new equipment with random serial number test started";


    }

    public class LoginTestLogs {
        public final String VERIFY_LOGIN_TEST_START = "Verify user is logged in test started";
        public final String LOGIN_SUCCESSFUL = "User logged in successfully";
        public final String LOGIN_FAILED = "User failed to login";
        public final String APP_VERSION_SUCCESS = "Successfully verified application version.";
        public final String APP_VERSION_FAILED = "Failed to verify application version";
    }

    public class CheckinActivityTestLogs {
        public static final String DELETE_ACTIVITY_FORM_SUCCESSFUL ="Activity form deleted successfully";
        public static final String DELETE_ACTIVITY_FORM_FAILED = "Failed to delete activity form";

        public final String VERIFY_CHECKIN_ACTIVITY_TEST_START = "Verify Checkin Activity Test started";
        public final String ACTIVITY_FORM_SUCCESSFUL = "Activity form submitted successfully";
        public final String ACTIVITY_FORM_FAILED = "Failed to submit activity";
        public final String ACTIVITY_DOCUMENT_SUCCESSFUL = "Activity document is displayed successfully";
        public final String ACTIVITY_DOCUMENT_FAILED = "Failed to display activity document";
    }

    public class CycleCountScreenLogs {
        public final String CYCLE_COUNT_SUCCESS_MESSAGE = "Item counted successfully";
        public final String CYCLE_COUNT_FAIL_MESSAGE = "Item counted message not displayed.";
        public final String CYCLE_COUNT_SUCCESS_MESSAGE_MULTI = "Items submitted successfully";
        public final String CYCLE_COUNT_FAIL_MESSAGE_MULTI = "Item submission message not displayed.";
    }

    public class CheckOutActivityTestLogs {
        public final String VERIFY_CHECKOUT_ACTIVITY_TEST_START = "Verify CheckOut Activity Test started";
    }

    public class InspectionActivityTestLogs {
        public final String VERIFY_INSPECTION_ACTIVITY_TEST_START = "Verify Inspection Activity Test started";
    }

    public class BarcodeScanLogs {
        public final String BARCODE_SCAN_SUCCESS_MESSAGE = "Barcode number matches with expected value.";
        public final String BARCODE_SCAN_FAIL_MESSAGE = "Barcode number does not match with expected value.";

    }

    public class InprogressActivityTestLogs {
        public final String VERIFY_INPROGRESS_ACTIVITY_CONTINUE_TEST_START = "Verify Checkin Activity Test started";

        public final String VERIFY_INPROGRESS_ACTIVITY_SUBMIT_TEST_START = "Verify Checkin Activity Test started";

        public final String VERIFY_INPROGRESS_ACTIVITY_DELETE_TEST_START = "Verify Checkin Activity Test started";

    }

    public class CreateServiceOrderTestLogs {
        public final String VERIFY_SERVICE_ORDER_TEST_START = "Verify Create Service Order Test Started";
    }

    public class CreateRegenerateServiceOrderTestLogs {
        public final String VERIFY_REGENERATE_SERVICE_ORDER_TEST_START = "Verify Regenerate Create Service Order Test Started";
    }

    public class VerifyMeterUpdateAndReplaceTestLogs {
        public final String VERIFY_METER_UPDATE_REPLACE_TEST_START = "Verify Meter Update and Replace Test Started";
        public final String VERIFY_METER_UPDATE_WO_SO_TEST_START = "Verify Meter Update and Replace Test without Service order Started";
        public final String METER_UPDATE_SUCCESSFUL = "Meter reading updated successfully";

        public final String METER_UPDATE_Failed = "Meter reading failed to update";
        public final String METER_REPLACE_SUCCESSFUL = "Meter sequence count is increased, Meter Replaced successful";
        public final String METER_REPLACE_FAILED = "Meter sequence count is not increased, Meter Replaced is failed";


    }

    public class TestNetworkSpeedLogs {
        public final String COLLECT_DIAGNOSTICS_SUCCESS_MESSAGE = "Collect Diagnostics test ran success message matches with expected value.";
        public final String COLLECT_DIAGNOSTICS_FAIL_MESSAGE = "Collect Diagnostics test didn't ran. Test failed.";
    }

    public class VerifyOfflineCheckInInspectionCheckOutTestLogs {
        public final String VERIFY_OFFLINE_CHECKIn_INSPECTION_CHECKOUT_TEST_START = "Verify Offline CheckIn, Inspection and Checkout Test Started";

        public final String SUCCESS_DOWNLOAD_OFFLINE = "Unit configurations are saved for offline use.";

        public final String SUCCESS_OFFLINE_Mode = "Offline Mode is Activated";

        public final String SUCCESS_ONLINE_Mode = "Switched to Online mode successfully";

        public final String Failed_ONLINE_Mode = "Failed to Switch to Online mode successfully";

    }

    public class AutoUpdateRentReady {
        public final String RENT_READY_TOGGLE_PRESENT_SUCCESS = "Rent Ready toggle is displayed.";
        public final String RENT_READY_TOGGLE_FAIL = "Rent Ready toggle is not displayed.";


    }

    public class ValidateBarcodeFromUnitConfigTest {
        public final String BARCODE_UPDATE_SUCCESS_MSG = "Barcode number has been updated successfully.";
        public final String BARCODE_UPDATE_FAIL_MSG = "Barcode number update failed.";
    }


}


