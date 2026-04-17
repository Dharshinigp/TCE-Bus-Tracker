package com.tce.bustracker.models;

public class Bus {
    private String id;
    private String routeName;
    private String driverName;

    public Bus(String id, String routeName, String driverName) {
        this.id = id;
        this.routeName = routeName;
        this.driverName = driverName;
    }

    public String getId() { return id; }
    public String getRouteName() { return routeName; }
    public String getDriverName() { return driverName; }
}