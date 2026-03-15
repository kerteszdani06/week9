package main;

/**
 * Represents a rally car optimized for asphalt surfaces.
 */

public class AsphaltCar extends RallyCar{
    
    private double downforce;
    /**
     * @param name
     * @param model
     * @param horsepower
     * @param downforce
     */
    public AsphaltCar(String name, String model, int horsepower, double downforce){
        super(name, model, horsepower);
        this.downforce = downforce;
    }

    //Get downforce
    public double getDownforce(){
        return downforce;
    }

    //Calculates performance
    @Override
    public double calculatePerformance(){
        return horsepower * 1.35 + downforce * 0.01;
    }
}
