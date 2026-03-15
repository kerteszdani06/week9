package main;

import java.util.Map;

/**
 * Interface defining methods for recording and retrieving race results.
 */

public interface RaceResult {

    /**
     * @param raceName
     * @param results
     */
    void recordResult(String raceName, Map<Driver, Integer> results);

    /**Retrieves result of the race
     * @param raceName
     * @return
     */
    Map<Driver, Integer> getResults(String raceName);
    
}
