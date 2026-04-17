package com.tce.bustracker.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tce.bustracker.models.Bus;
import com.tce.bustracker.models.Route;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TCEBusTracker.db";
    private static final int DATABASE_VERSION = 5;

    // Table Names
    private static final String TABLE_BUSES = "buses";
    private static final String TABLE_ROUTES = "routes";
    private static final String TABLE_STOPS = "stops";
    private static final String TABLE_FEEDBACK = "feedback";
    private static final String TABLE_DRIVERS = "drivers";
    private static final String TABLE_USERS = "users";
    private static final String TABLE_BOOKINGS = "bookings";

    // Common column names
    private static final String KEY_ID = "id";
    private static final String KEY_NAME = "name";

    // BUSES Table - column names
    private static final String KEY_BUS_ID = "bus_id";
    private static final String KEY_ROUTE_NAME = "route_name";
    private static final String KEY_DRIVER_NAME = "driver_name";
    private static final String KEY_STATUS = "status"; // On Time, Delayed, Breakdown

    // ROUTES Table - column names
    private static final String KEY_STOPS_COUNT = "stops_count";
    private static final String KEY_DISTANCE = "distance";

    // STOPS Table - column names
    private static final String KEY_ROUTE_ID = "route_id";
    private static final String KEY_LAT = "lat";
    private static final String KEY_LNG = "lng";

    // FEEDBACK Table - column names
    private static final String KEY_FEEDBACK_TEXT = "feedback_text";

    // DRIVERS Table - column names
    private static final String KEY_DRIVER_ID = "driver_id";
    private static final String KEY_PHONE = "phone";

    // USERS Table - column names
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_USER_TYPE = "user_type";

    // BOOKINGS Table - column names
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_STOP_NAME = "stop_name";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_BUSES + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_BUS_ID + " TEXT,"
                + KEY_ROUTE_NAME + " TEXT,"
                + KEY_DRIVER_NAME + " TEXT,"
                + KEY_STATUS + " TEXT DEFAULT 'On Time')");

        db.execSQL("CREATE TABLE " + TABLE_ROUTES + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NAME + " TEXT,"
                + KEY_STOPS_COUNT + " INTEGER,"
                + KEY_DISTANCE + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_STOPS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NAME + " TEXT,"
                + KEY_ROUTE_ID + " INTEGER,"
                + KEY_LAT + " REAL,"
                + KEY_LNG + " REAL)");

        db.execSQL("CREATE TABLE " + TABLE_FEEDBACK + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NAME + " TEXT,"
                + KEY_FEEDBACK_TEXT + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_DRIVERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_DRIVER_ID + " TEXT,"
                + KEY_NAME + " TEXT,"
                + KEY_PHONE + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_USERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NAME + " TEXT,"
                + KEY_EMAIL + " TEXT UNIQUE,"
                + KEY_PHONE + " TEXT,"
                + KEY_PASSWORD + " TEXT,"
                + KEY_USER_TYPE + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_BOOKINGS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USER_EMAIL + " TEXT,"
                + KEY_BUS_ID + " TEXT,"
                + KEY_ROUTE_NAME + " TEXT,"
                + KEY_STOP_NAME + " TEXT)");
        
        seedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUSES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROUTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STOPS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FEEDBACK);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DRIVERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        onCreate(db);
    }

    private void seedData(SQLiteDatabase db) {
        insertBus(db, "Bus 1", "Route A", "Driver D01", "Breakdown");
        insertBus(db, "Bus 2", "Route B", "Driver D02", "Delayed");
        insertBus(db, "Bus 3", "Route C", "Driver D03", "On Time");

        long r1 = insertRoute(db, "Route A", 6, "14.5 km");
        long r2 = insertRoute(db, "Route B", 5, "12.0 km");

        insertStop(db, "Pudur", r1, 9.9410, 78.1200);
        insertStop(db, "Thallakulam", r1, 9.9450, 78.1250);
        insertStop(db, "Anna Nagar", r1, 9.9500, 78.1300);

        insertDriver(db, "D01", "John Doe", "9876543210");
        insertDriver(db, "D02", "Alex Smith", "9876543211");
        insertDriver(db, "D03", "Mark Wilson", "9876543212");
    }

    public boolean registerUser(String name, String email, String phone, String password, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name);
        values.put(KEY_EMAIL, email);
        values.put(KEY_PHONE, phone);
        values.put(KEY_PASSWORD, password);
        values.put(KEY_USER_TYPE, type);
        long id = db.insert(TABLE_USERS, null, values);
        return id != -1;
    }

    public boolean validateLogin(String email, String password, String type) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + KEY_EMAIL + " = ? AND " + KEY_PASSWORD + " = ? AND " + KEY_USER_TYPE + " = ?", new String[]{email, password, type});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public void addBooking(String email, String busId, String route, String stop) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_USER_EMAIL, email);
        values.put(KEY_BUS_ID, busId);
        values.put(KEY_ROUTE_NAME, route);
        values.put(KEY_STOP_NAME, stop);
        db.insert(TABLE_BOOKINGS, null, values);
    }

    public Cursor getUserBooking(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS + " WHERE " + KEY_USER_EMAIL + " = ?", new String[]{email});
    }

    public long insertBus(SQLiteDatabase db, String busId, String routeName, String driverName, String status) {
        ContentValues values = new ContentValues();
        values.put(KEY_BUS_ID, busId);
        values.put(KEY_ROUTE_NAME, routeName);
        values.put(KEY_DRIVER_NAME, driverName);
        values.put(KEY_STATUS, status);
        return db.insert(TABLE_BUSES, null, values);
    }

    public long insertBus(String busId, String routeName, String driverName) {
        SQLiteDatabase db = this.getWritableDatabase();
        return insertBus(db, busId, routeName, driverName, "On Time");
    }

    public long insertRoute(SQLiteDatabase db, String name, int stops, String distance) {
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name);
        values.put(KEY_STOPS_COUNT, stops);
        values.put(KEY_DISTANCE, distance);
        return db.insert(TABLE_ROUTES, null, values);
    }

    public long insertRoute(String name, int stops, String distance) {
        SQLiteDatabase db = this.getWritableDatabase();
        return insertRoute(db, name, stops, distance);
    }

    public long insertDriver(SQLiteDatabase db, String driverId, String name, String phone) {
        ContentValues values = new ContentValues();
        values.put(KEY_DRIVER_ID, driverId);
        values.put(KEY_NAME, name);
        values.put(KEY_PHONE, phone);
        return db.insert(TABLE_DRIVERS, null, values);
    }

    public long insertDriver(String driverId, String name, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        return insertDriver(db, driverId, name, phone);
    }

    public long insertStop(SQLiteDatabase db, String name, long routeId, double lat, double lng) {
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name);
        values.put(KEY_ROUTE_ID, routeId);
        values.put(KEY_LAT, lat);
        values.put(KEY_LNG, lng);
        return db.insert(TABLE_STOPS, null, values);
    }

    public long insertStop(String name, long routeId, double lat, double lng) {
        SQLiteDatabase db = this.getWritableDatabase();
        return insertStop(db, name, routeId, lat, lng);
    }

    public void assignDriver(String busId, String driverName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_DRIVER_NAME, driverName);
        db.update(TABLE_BUSES, values, KEY_BUS_ID + " = ?", new String[]{busId});
    }

    public void insertFeedback(String name, String feedback) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name);
        values.put(KEY_FEEDBACK_TEXT, feedback);
        db.insert(TABLE_FEEDBACK, null, values);
    }

    public List<String> getAllFeedback() {
        List<String> feedbacks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FEEDBACK, null);
        if (cursor.moveToFirst()) {
            do {
                feedbacks.add(cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)) + ": " + 
                             cursor.getString(cursor.getColumnIndexOrThrow(KEY_FEEDBACK_TEXT)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return feedbacks;
    }

    public List<Bus> getAllBuses() {
        List<Bus> busList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BUSES, null);
        if (cursor.moveToFirst()) {
            do {
                busList.add(new Bus(
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_BUS_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_ROUTE_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_DRIVER_NAME))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return busList;
    }

    public List<Route> getAllRoutes() {
        List<Route> routeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ROUTES, null);
        if (cursor.moveToFirst()) {
            do {
                routeList.add(new Route(
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_NAME)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_STOPS_COUNT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_DISTANCE))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return routeList;
    }

    public List<String> getAllDriverNames() {
        List<String> names = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + KEY_NAME + " FROM " + TABLE_DRIVERS, null);
        if (cursor.moveToFirst()) {
            do {
                names.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return names;
    }

    public List<String> getAllBusIds() {
        List<String> ids = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + KEY_BUS_ID + " FROM " + TABLE_BUSES, null);
        if (cursor.moveToFirst()) {
            do {
                ids.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return ids;
    }

    public int getBusCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_BUSES, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getActiveBusCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_BUSES + " WHERE " + KEY_STATUS + " = 'On Time'", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getDelayedBusCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_BUSES + " WHERE " + KEY_STATUS + " = 'Delayed'", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getInactiveBusCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_BUSES + " WHERE " + KEY_STATUS + " = 'Breakdown'", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getRouteCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ROUTES, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public int getDriverCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_DRIVERS, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }
}