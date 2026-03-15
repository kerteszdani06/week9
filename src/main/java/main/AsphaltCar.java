package main;

/**
 * Represents a rally car optimized for asphalt surfaces.
 */

public class AsphaltCar extends RallyCar{
    
    /**
     * @param name
     * @param model
     * @param horsepower
     */
    public AsphaltCar(String name, String model, int horsepower){
        super(name, model, horsepower);
    }

    //Calculates performance
    @Override
    public double calculatePerformance(){
        return horsepower * 1.5;
    }
}
