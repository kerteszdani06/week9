package main;

import java.util.Map;
import java.util.HashMap;

/**
 * Concrete implementation of the RaceResult interface.
 * Stores rally race results in a map structure.
 */

public class RallyRaceResult implements RaceResult{

    private Map<String, Map<Driver, Integer>> raceResults = new HashMap<>();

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