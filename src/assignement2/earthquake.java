/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 * Represents a single earthquake event with location and magnitude.
 * @author Haytham
 */
public class earthquake {
    // instance variables for earthquake details
    private int id;
    private int time;
    private String place;
    private Double magnitude, Latitude, Longitude;

    // Constructor to initialize all fields
    public earthquake(int id, int time, String place, Double magnitude, Double Latitude, Double Longitude) {
        this.id = id;
        this.time = time;
        this.place = place;
        this.Latitude = Latitude;
        this.Longitude = Longitude;
        this.magnitude = magnitude;
    }

    // Getters
    public int getId() { return id; }
    public int getTime() { return time; }
    public String getPlace() { return place; }
    public Double getMagnitude() { return magnitude; }
    public Double getLatitude() { return Latitude; }
    public Double getLongitude() { return Longitude; }
    
    /**
     * Helper function to calcualte distance between this earthquake and a watcher [TYPO 2]
     * Uses the standard distance formula: sqrt((x2-x1)^2 + (y2-y1)^2)
     */
    public double distanceTo(double wLat, double wLon) {
        return Math.sqrt(Math.pow(this.Latitude - wLat, 2) + Math.pow(this.Longitude - wLon, 2));
    }

    // printing format
    @Override
    public String toString() {
        return "earthquake{" + "id=" + id + ", time=" + time + ", place=" + place + ", magnitude=" + magnitude + ", Latitude=" + Latitude + ", Longitude=" + Longitude + '}';
    }
}