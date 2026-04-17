package com.tce.bustracker.models;

public class Route {
    private String name;
    private int stopsCount;
    private String distance;

    public Route(String name, int stopsCount, String distance) {
        this.name = name;
        this.stopsCount = stopsCount;
        this.distance = distance;
    }

    public String getName() { return name; }
    public int getStopsCount() { return stopsCount; }
    public String getDistance() { return distance; }
}