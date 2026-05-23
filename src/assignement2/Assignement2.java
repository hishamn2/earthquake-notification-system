/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Main class to run the earthquake simulation.
 * It reads from two files and processes events in chronological order.
 * @author Haytham
 */
public class Assignement2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // Create the two lists we need: one for watchers, one for earthquakes
        DoublyLinkedList<watcher> watcher_list = new DoublyLinkedList<>();
        DoublyLinkedList<earthquake> earthquake_list = new DoublyLinkedList<>();
        
        // Setup scanner for user input
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the earthquake file name");
        String eqFileName = input.next();
        
        System.out.println("enter the watcher file name");
        String watcherFile = input.next();
        
        // Create file scanners to read the actual data
        Scanner eqScanner = new Scanner(new File(eqFileName));
        Scanner watcherScanner = new Scanner(new File(watcherFile));
        
        // Load the very first earthquake to start the comparison
        earthquake currentEq = getNextEq(eqScanner);
        
        // Variables to hold the current watcher command and its timestamp
        String currentWatcherLine = null;
        double watcherTime = 999999.0; // use a huge number to represent "infinity"
        
        // Check if the watcher file is not emtpy and read the first line
        if (watcherScanner.hasNextLine()) {
            currentWatcherLine = watcherScanner.nextLine();
            
            // parsing the time from the first part of the string
            if (currentWatcherLine.length() > 0) {
                String[] parts = currentWatcherLine.split(" ");
                watcherTime = Double.parseDouble(parts[0]);
            }
        }

      
        // MAIN SIMULATION LOOP
       
        while (currentEq != null || currentWatcherLine != null) {
            
            // determine the time of the current earthquake (if one exists)
            double eqTime = 999999.0;
            if (currentEq != null) {
                eqTime = currentEq.getTime();
            }

            // Compare times: Does the earthquake happen before the watcher command?
            if (eqTime <= watcherTime) {
               
                // CASE A: Processing an Earthquake Event
               
                
                // 1. Add the new earthquake to our history list
                earthquake_list.addLast(currentEq);
                System.out.println("Earthquake " + currentEq.getPlace() + " is inserted into the earthquake-list");

                // 2. Remove earthquakes that happened more than 6 hours ago
                while (!earthquake_list.isEmpty()) {
                    earthquake oldest = (earthquake) earthquake_list.first();
                    
                    if (eqTime - oldest.getTime() > 6) {
                        earthquake_list.removeFirst();
                    } else {
                        break; 
                    }
                }

                // 3. Check if this specific earthquake triggers any watchers
                watcher_list.findCloseWatchers(currentEq);

                // 4. Load the next earthquake from the file
                currentEq = getNextEq(eqScanner);

            } else {
               
                // CASE B: Processing a Watcher Command
               
                
                String[] parts = currentWatcherLine.split(" ");
                String action = parts[1]; 

                if (action.equals("add")) {
                    double lat = Double.parseDouble(parts[2]);
                    double lon = Double.parseDouble(parts[3]);
                    String name = parts[4];
                    
                    watcher w = new watcher(name, lat, lon);
                    watcher_list.addLast(w);
                    System.out.println(name + " is added to the watcher-list");
                } 
                else if (action.equals("delete")) {
                    String name = parts[2];
                    watcher_list.deleteWatcher(name);
                } 
                else if (action.equals("query-largest")) {
                    // Pass the current time so the list can clean itself before printing
                    earthquake_list.printLargestEq(watcherTime);
                }

                // Load the NEXT line from the watcher file
                if (watcherScanner.hasNextLine()) {
                    currentWatcherLine = watcherScanner.nextLine();
                    
                    if (currentWatcherLine.trim().length() > 0) {
                        String[] p = currentWatcherLine.split(" ");
                        watcherTime = Double.parseDouble(p[0]);
                    } else {
                        currentWatcherLine = null;
                        watcherTime = 999999.0;
                    }
                } else {
                    currentWatcherLine = null;
                    watcherTime = 999999.0;
                }
            }
        }
    }

    /**
     * Helper method to parse the XML-like format of the earthquake file.
     */
    public static earthquake getNextEq(Scanner s) {
        if (!s.hasNext()) return null;

        int id = 0;
        int time = 0;
        String place = "";
        double lat = 0, lon = 0, mag = 0;

        while (s.hasNextLine()) {
            String line = s.nextLine().trim();
            
            if (line.startsWith("<id>")) {
                id = Integer.parseInt(getSimpleData(line));
            } else if (line.startsWith("<time>")) {
                time = Integer.parseInt(getSimpleData(line));
            } else if (line.startsWith("<place>")) {
                place = getSimpleData(line);
            } else if (line.startsWith("<coordinates>")) {
                String val = getSimpleData(line);
                String[] nums = val.split(",");
                lat = Double.parseDouble(nums[0]);
                lon = Double.parseDouble(nums[1]);
            } else if (line.startsWith("<magnitude>")) {
                mag = Double.parseDouble(getSimpleData(line));
            } else if (line.startsWith("</earthquake>")) {
                return new earthquake(id, time, place, mag, lat, lon);
            }
        }
        return null;
    }

    public static String getSimpleData(String str) {
        int idx1 = str.indexOf(">");
        int idx2 = str.indexOf("</");
        if (idx1 == -1 || idx2 == -1) return "";
        return str.substring(idx1 + 1, idx2).trim();
    }
}