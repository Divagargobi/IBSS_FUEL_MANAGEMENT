package com.ibss.model;

import java.math.BigDecimal;
import java.util.Date;

public class BunkeringEvent {

    private String vesselName;
    private String fuelName;
    private BigDecimal quantity;
    private String port;
    private Date bunkerDate;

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

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public Date getBunkerDate() {
        return bunkerDate;
    }

    public void setBunkerDate(Date bunkerDate) {
        this.bunkerDate = bunkerDate;
    }
}
