/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 * Represents a person (watcher) who wants to be notified of earthquakes.
 * @author Haytham
 */
public class watcher {
    private String name;
    private Double latitude, longitude;
    
    // basic constructor
    public watcher(String name, Double latitude, Double longitude){
        this.name = name;
        this.longitude = longitude;
        this.latitude = latitude;
    }

    // Getters
    public String getName() { return name; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }
}