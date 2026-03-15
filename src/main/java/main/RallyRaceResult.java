package main;

import java.util.Map;
import java.util.HashMap;

/**
 * Concrete implementation of the RaceResult interface.
 * Stores rally race results in a map structure.
 */

public class RallyRaceResult implements RaceResult{

    private Map<String, Map<Driver, Integer>> raceResults = new HashMap<>();
    private String location;
    private String raceName;

    //Constructor
    public void rallyRaceResult(String raceName, String location){
        this.raceName = raceName;
        this.location = location;
    }

    //Get the name of the care
    public String getRaceName(){
        return raceName;
    }

    //Get the location of the race
    public String getLocation(){
        return location;
    }

    //Records the result
    @Override
    public void recordResult(String raceName, Map<Driver, Integer> results){
        raceResults.put(raceName, results);
    }
    
    //Retrieves result from a specific race
    @Override
    public Map<Driver, Integer> getResults(String raceName){
        return raceResults.get(raceName);
    }

    public Map<String, Map<Driver, Integer>> getAllResults(){
        return raceResults;
    }
}