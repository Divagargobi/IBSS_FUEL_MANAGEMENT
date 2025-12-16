package com.ibss.model;
import com.ibss.model.FuelType;

public class FuelType {

    private int fuelTypeID;
    private String fuelName;
    private Double density;
    public int getFuelTypeID() {
        return fuelTypeID;
    }
    public void setFuelTypeID(int fuelTypeID) {
        this.fuelTypeID = fuelTypeID;
    }
    public String getFuelName() {
        return fuelName;
    }
    public void setFuelName(String fuelName) {
        this.fuelName = fuelName;
    }
    public Double getDensity() {
        return density;
    }
    public void setDensity(Double density) {
        this.density = density;
    }

    // getters & setters
    
}
