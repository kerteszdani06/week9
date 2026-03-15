package main;

/**
 * Abstract class representing a generic rally car.
 * Different types of rally cars implement their own
 * performance calculation.
 */

public abstract class RallyCar {
    protected String make;
    protected String model;
    protected int horsepower;

    /**
     * @param make
     * @param model
     * @param horsepower
     */
    public RallyCar(String make, String model, int horsepower){
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    //Get the manufacturer of the car
    public String getMake(){
        return make;
    }

    //get the model of the car
    public String getModel(){
        return model;
    }

    //Get the horsepower of the car
    public int getHorsePower(){
        return horsepower;
    }

    //Calculates performance
    public abstract double calculatePerformance();
}
