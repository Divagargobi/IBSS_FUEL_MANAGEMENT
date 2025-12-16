package com.ibss.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CostRate {
    private int rateID;
    private int fuelTypeID;
    private BigDecimal pricePerMT;
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
    public int getRateID() {
        return rateID;
    }
    public void setRateID(int rateID) {
        this.rateID = rateID;
    }
    public int getFuelTypeID() {
        return fuelTypeID;
    }
    public void setFuelTypeID(int fuelTypeID) {
        this.fuelTypeID = fuelTypeID;
    }
    public BigDecimal getPricePerMT() {
        return pricePerMT;
    }
    public void setPricePerMT(BigDecimal pricePerMT) {
        this.pricePerMT = pricePerMT;
    }
    public LocalDateTime getEffectiveFrom() {
        return effectiveFrom;
    }
    public void setEffectiveFrom(LocalDateTime effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }
    public LocalDateTime getEffectiveTo() {
        return effectiveTo;
    }
    public void setEffectiveTo(LocalDateTime effectiveTo) {
        this.effectiveTo = effectiveTo;
    }

    // getters & setters
    
}
