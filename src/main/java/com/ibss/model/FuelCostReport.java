package com.ibss.model;

import java.math.BigDecimal;

public class FuelCostReport {

    private String vesselName;
    private String fuelName;
    private BigDecimal consumptionQty;
    private BigDecimal pricePerMT;
    private BigDecimal totalCost;
    public String getVesselName() {
        return vesselName;
    }
    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }
    public String getFuelName() {
        return fuelName;
    }
    public void setFuelName(String fuelName) {
        this.fuelName = fuelName;
    }
    public BigDecimal getConsumptionQty() {
        return consumptionQty;
    }
    public void setConsumptionQty(BigDecimal consumptionQty) {
        this.consumptionQty = consumptionQty;
    }
    public BigDecimal getPricePerMT() {
        return pricePerMT;
    }
    public void setPricePerMT(BigDecimal pricePerMT) {
        this.pricePerMT = pricePerMT;
    }
    public BigDecimal getTotalCost() {
        return totalCost;
    }
    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    // getters & setters
    
}
