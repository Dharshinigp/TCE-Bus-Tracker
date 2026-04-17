package com.tce.bustracker.utils;

import android.content.Context;
import android.widget.Toast;

public class SmsUtils {

    public static void simulateSendSms(Context context, String phoneNumber, String message) {
        // In a real app, this would use SmsManager
        // For simulation, we show a Toast
        Toast.makeText(context, "SIMULATED SMS to " + phoneNumber + ": " + message, Toast.LENGTH_LONG).show();
    }
}