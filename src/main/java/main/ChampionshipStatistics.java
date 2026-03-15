package main;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

/**
 * Utility class providing statistical calculations
 * for the championship.
 */

public class ChampionshipStatistics {

    //Average points per driver claculation
    public static double calculateAveragePointsPerDriver(List<Driver> drivers){

        if (drivers.isEmpty()) return 0;

        int total = 0;

        for (Driver d: drivers){
            total += d.getPoints();
        }

        return (double) total/drivers.size(); 
    }

    //Country with the most points
    public static String findMostSuccessfulCountry(List<Driver> drivers){

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : drivers){
            countryPoints.put(d.getCountry(), 
            countryPoints.getOrDefault(d.getCountry(), 0) + d.getPoints());
        }

        String bestCountry = "";
        int maxPoints = 0;

        for (String country: countryPoints.keySet()) {
            if (countryPoints.get(country) > maxPoints){
                maxPoints = countryPoints.get(country);
                bestCountry = country;
            }
        }

        return bestCountry;
    }

    //Returns all the races held
    public static int getTotalRacesHeld(){
        return ChampionshipManager.totalRaces;
    }
    
}
