package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Singleton class responsible for managing the rally championship.
 * It stores drivers and race results.
 */

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private RallyRaceResult raceResults;

    public static int totalDrivers = 0;
    public static int totalRaces = 0;

    //Private constructor for singleton pattern
    private ChampionshipManager(){
        drivers = new ArrayList<>();
        raceResults = new RallyRaceResult();
    }

    //Returns the single instance of ChampionshipManager
    public static ChampionshipManager getInstance(){
        if (instance == null){
            instance = new ChampionshipManager();
        }
        return instance;
    }

    //Registers a new driver
    public void registerDriver(Driver driver){
        drivers.add(driver);
        totalDrivers++;
    }

    //Returns all drivers
    public List<Driver> getDrivers(){
        return drivers;
    }

    //Returns the results of the race
    public RallyRaceResult getRaceResults(){
        return raceResults;
    }

    //Returns the leading driver
    public static Driver getLeadingDriver(List<Driver> drivers){
        Driver leader = null;
        for (Driver d:drivers){
            if (leader == null || d.getPoints() > leader.getPoints()){
                leader = d;
            }
        }
        return leader;
    }

    //Returns the total championship points
    public static int getTotalChampionshipPoints(List<Driver> drivers){
        int total = 0;

        for (Driver d: drivers){
            total += d.getPoints();
        }
        return total;
    }
    
}
