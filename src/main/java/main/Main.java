package main;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

/**
 * Main class used to simulate the rally championship system.
 * It creates drivers, runs races, and prints results.
 */

public class Main 
{
    public static void main( String[] args ){

        ChampionshipManager manager = ChampionshipManager.getInstance();

        //Creating new drivers
        Driver ogier = new Driver("Sebastien Ogier", "France",
                new GravelCar("Toyota", "Yaris", 390, 350));

        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland",
                new GravelCar("Toyota", "Yaris", 390, 350));

        Driver tanak = new Driver("Ott Tanak", "Estonia",
                new GravelCar("Hyundai", "i20", 385, 355));

        Driver neuville = new Driver("Thierry Neuville", "Belgium",
                new GravelCar("Hyundai", "i20", 385, 355));
        
        //Registering drivers
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        //Simulating race 1
        Map<Driver, Integer> race1 = new HashMap<>();
        race1.put(ogier, 25);
        race1.put(rovanpera, 18);
        race1.put(tanak, 15);
        race1.put(neuville, 12);

        //Naming the race and recording points
        manager.getRaceResults().recordResult("Rally Finland", race1);

        ogier.addPoints(25);
        rovanpera.addPoints(18);
        tanak.addPoints(15);
        neuville.addPoints(12);

        ChampionshipManager.totalRaces++;
        //Original cars
        System.out.println("\n===== ORIGINAL CAR PERFORMANCE (GRAVEL) =====");

        for (Driver d : manager.getDrivers()) {
            RallyCar car = d.getCar();

            System.out.println(
                d.getName() + " driving " +
                car.getMake() + " " + car.getModel() +
                " -> Performance: " +
                car.calculatePerformance()
            );
        }

        //Car switch between races
        System.out.println("\n===== SWITCHING CARS FOR ASPHALT RACE =====");

        ogier.setCar(new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 1250));
        rovanpera.setCar(new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 1250));
        tanak.setCar(new AsphaltCar("Hyundai", "i20 N Rally1", 505, 1230));
        neuville.setCar(new AsphaltCar("Hyundai", "i20 N Rally1", 505, 1230));

        System.out.println("\nDrivers and their new cars:");

        System.out.println(ogier.getName() + " -> " + ogier.getCar().getModel());
        System.out.println(rovanpera.getName() + " -> " + rovanpera.getCar().getModel());
        System.out.println(tanak.getName() + " -> " + tanak.getCar().getModel());
        System.out.println(neuville.getName() + " -> " + neuville.getCar().getModel());

        System.out.println("\n===== NEW CAR PERFORMANCE (ASPHALT) =====");

        for (Driver d : manager.getDrivers()) {
            RallyCar car = d.getCar();

            System.out.println(
                d.getName() + " driving " +
                car.getMake() + " " + car.getModel() +
                " -> Performance: " +
                car.calculatePerformance()
            );
        }

        //Simulating race 2, with the same structure
        Map<Driver, Integer> race2 = new HashMap<>();
        race2.put(neuville, 25);
        race2.put(tanak, 18);
        race2.put(ogier, 15);
        race2.put(rovanpera, 12);

        manager.getRaceResults().recordResult("Monte Carlo Rally", race2);

        neuville.addPoints(25);
        tanak.addPoints(18);
        ogier.addPoints(15);
        rovanpera.addPoints(12);

        ChampionshipManager.totalRaces++;

        //Printing statistics
        System.out.println("\n===== CHAMPIONSHIP STANDINGS =====");

        // sort drivers by points descending
        List<Driver> standings = manager.getDrivers();

        standings.sort((d1, d2) -> Integer.compare(d2.getPoints(), d1.getPoints()));

        int position = 1;

        for (Driver d : standings) {
            System.out.println(position + ". " + d.getName() + " (" + d.getCountry() + "): "
                + d.getPoints() + " points");
            position++;
        }

        Driver leader = ChampionshipManager.getLeadingDriver(manager.getDrivers());

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points.");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.totalDrivers);
        System.out.println("Total Races: " + ChampionshipManager.totalRaces);
        System.out.println("Average Points per Driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints(manager.getDrivers()));

        System.out.println("\n===== RACE RESULTS =====");

        Map<String, Map<Driver, Integer>> allResults =
            manager.getRaceResults().getAllResults();

        for (String raceName : allResults.keySet()) {

            System.out.println("Race: " + raceName);

            Map<Driver, Integer> results = allResults.get(raceName);

            final int[] raceposition = {1};

            results.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(entry -> {
                    System.out.println("  Position " + raceposition[0] + ": "
                        + entry.getKey().getName()
                        + " - " + entry.getValue() + " points");
                    raceposition[0]++;
                });

            System.out.println();
        }
    }
}
