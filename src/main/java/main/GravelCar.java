package main;

/**
 * Represents a rally car optimized for gravel surfaces.
 */

public class GravelCar extends RallyCar{
    
    private double suspensionTravel;
    /**
     * @param make
     * @param model
     * @param horsepower
     */
    public GravelCar(String make, String model, int horsepower, double suspensionTravel){
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
        
    }

    public double getSuspensionTravel(){
        return suspensionTravel;
    }
    //Calculates performance
    @Override
    public double calculatePerformance(){
        return horsepower * 1.25 + suspensionTravel * 0.5;
    }
}
