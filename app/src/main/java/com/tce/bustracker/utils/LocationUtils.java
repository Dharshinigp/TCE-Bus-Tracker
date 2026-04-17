package com.tce.bustracker.utils;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class LocationUtils {

    public static String getAddressFromCoords(Context context, double lat, double lng) {
        // Simulated Geocoder response for demo purposes
        if (lat == 9.9410 && lng == 78.1200) return "Pudur, Madurai";
        if (lat == 9.9450 && lng == 78.1250) return "Thallakulam, Madurai";
        if (lat == 9.9500 && lng == 78.1300) return "Anna Nagar, Madurai";
        
        // Actual Geocoder usage (might fail without internet/backend)
        Geocoder geocoder = new Geocoder(context, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(lat, lng, 1);
            if (addresses != null && !addresses.isEmpty()) {
                return addresses.get(0).getAddressLine(0);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "Unknown Location (" + lat + ", " + lng + ")";
    }
}