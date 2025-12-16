package com.ibss.model;

import java.math.BigDecimal;
import java.util.Date;

public class Consumption {

    private int id;
    private int vesselID;
    private int voyageID;
    private int fuelTypeID;
    private String vesselName;
    private String fuelName;
    private BigDecimal consumptionQty;
    private Date consumptionDate;
    private String reportedBy;
    private String remarks;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getVesselID() {
        return vesselID;
    }
    public void setVesselID(int vesselID) {
        this.vesselID = vesselID;
    }
    public int getVoyageID() {
        return voyageID;
    }
    public void setVoyageID(int voyageID) {
        this.voyageID = voyageID;
    }
    public int getFuelTypeID() {
        return fuelTypeID;
    }
    public void setFuelTypeID(int fuelTypeID) {
        this.fuelTypeID = fuelTypeID;
    }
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
    public Date getConsumptionDate() {
        return consumptionDate;
    }
    public void setConsumptionDate(Date consumptionDate) {
        this.consumptionDate = consumptionDate;
    }
    public String getReportedBy() {
        return reportedBy;
    }
    public void setReportedBy(String reportedBy) {
        this.reportedBy = reportedBy;
    }
    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    

    // getters & setters
    
}
