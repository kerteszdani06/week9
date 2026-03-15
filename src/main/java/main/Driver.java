package main;

/**
 * Represents a rally driver participating in the championship.
 * Each driver has a name, country, total championship points,
 * and a rally car they are currently driving.
 */

public class Driver {
    
    private String name;
    private String country;
    private int totalPoints;
    private RallyCar car;

    //Constructs a new driver
    /**
     * @param name
     * @param country
     * @param car
     */
    public Driver(String name, String country, RallyCar car){
        this.name = name;
        this.country = country;
        this.car = car;
        this.totalPoints = 0;
    }

    //Get the driver's name
    public String getName(){
        return name;
    }

    //Get the driver's country
    public String getCountry(){
        return country;
    }

    //Get the driver's car
    public RallyCar getCar(){
        return car;
    }

    //Get the driver's points
    public int getPoints(){
        return totalPoints;
    }

    //Assign a car to the driver
    public void setCar(RallyCar car){
        this.car = car;
    }

    //Add points to the driver
    public void addPoints(int totalPoints){
        this.totalPoints += totalPoints;
    }

}
