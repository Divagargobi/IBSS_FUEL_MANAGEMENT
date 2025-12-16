package com.ibss.model;

import java.math.BigDecimal;

public class Vessel {

    private int vesselID;
    private String vesselName;
    private String imoNumber;
    private BigDecimal fuelBalance;
    private BigDecimal capacity;

    public int getVesselID() {
        return vesselID;
    }

    public void setVesselID(int vesselID) {
        this.vesselID = vesselID;
    }

    public String getVesselName() {
        return vesselName;
    }

    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    public String getImoNumber() {
        return imoNumber;
    }

    public void setImoNumber(String imoNumber) {
        this.imoNumber = imoNumber;
    }

    public BigDecimal getFuelBalance() {
        return fuelBalance;
    }

    public void setFuelBalance(BigDecimal fuelBalance) {
        this.fuelBalance = fuelBalance;
    }

    public BigDecimal getCapacity() {
        return capacity;
    }

    public void setCapacity(BigDecimal capacity) {
        this.capacity = capacity;
    }
}
