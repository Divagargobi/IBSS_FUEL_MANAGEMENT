package com.ibss.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.model.SelectItem;

import com.ibss.dao.ConsumptionDAO;
import com.ibss.dao.FuelTypeDAO;
import com.ibss.dao.VesselDAO;
import com.ibss.dao.VoyageDAO;
import com.ibss.model.Consumption;

@ManagedBean(name = "consumptionBean")
@ViewScoped
public class ConsumptionBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Consumption consumption;      // FOR ADD PAGE
    private List<Consumption> list;        // FOR LIST PAGE

    private BigDecimal fuelOnboard;
 


    private List<SelectItem> vessels;
    private List<SelectItem> fuelTypes;
    private List<SelectItem> voyages;      // ✅ THIS WAS MISSING

    @PostConstruct
    public void init() {
        consumption = new Consumption();
        list = ConsumptionDAO.getAll();
        vessels = VesselDAO.getVesselItems();
        fuelTypes = FuelTypeDAO.getFuelTypeItems();
        voyages = VoyageDAO.getVoyageItems(); // ✅ LOAD VOYAGES
    }

    // ===== GETTERS (JSF NEEDS THESE) =====

    public Consumption getConsumption() {
        return consumption;
    }

    public List<Consumption> getList() {
        return list;
    }

    public List<SelectItem> getVessels() {
        return vessels;
    }

    public List<SelectItem> getFuelTypes() {
        return fuelTypes;
    }

    public List<SelectItem> getVoyages() {   // ✅ REQUIRED
        return voyages;
    }

    public BigDecimal getFuelOnboard() {
        return fuelOnboard;
    }

    //setters

    public void setFuelOnboard(BigDecimal fuelOnboard) {
        this.fuelOnboard = fuelOnboard;
    }

    public void setConsumption(Consumption consumption) {
        this.consumption = consumption;
    }

    // ===== ACTIONS =====

 

    public void loadFuelOnboard() {
        if (consumption.getVesselID() > 0) {
            fuelOnboard = ConsumptionDAO.getFuelOnboard(consumption.getVesselID());
        }
    }
    

    public String save() {
        boolean success = ConsumptionDAO.save(consumption);
    
        if (!success) {
            javax.faces.context.FacesContext.getCurrentInstance()
                    .addMessage(null,
                            new javax.faces.application.FacesMessage(
                                    javax.faces.application.FacesMessage.SEVERITY_ERROR,
                                    "Insufficient fuel onboard!", null));
            return null;
        }
    
        return "/pages/consumptionList?faces-redirect=true";
    }
    

    public void delete(int id) {
        ConsumptionDAO.delete(id);
        list = ConsumptionDAO.getAll();
    }
}
