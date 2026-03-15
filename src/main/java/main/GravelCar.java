package main;

/**
 * Represents a rally car optimized for gravel surfaces.
 */

public class GravelCar extends RallyCar{
    
    /**
     * @param make
     * @param model
     * @param horsepower
     */
    public GravelCar(String make, String model, int horsepower){
        super(make, model, horsepower);
    }

    //Calculates performance
    @Override
    public double calculatePerformance(){
        return horsepower * 1.35;
    }
}
