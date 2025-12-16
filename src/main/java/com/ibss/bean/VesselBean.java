package com.ibss.bean;

import com.ibss.dao.VesselDAO;
import com.ibss.model.Vessel;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;
import java.util.List;

@ManagedBean(name = "vesselBean")
@ViewScoped
public class VesselBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Vessel> vessels;
    private Vessel vessel;          // for add/edit
    private boolean editMode;        // dialog mode

    @PostConstruct
    public void init() {
        loadVessels();
        vessel = new Vessel();
    }

    public void loadVessels() {
        vessels = VesselDAO.getAll();
    }

    // ================= CRUD =================

    public void newVessel() {
        vessel = new Vessel();
        editMode = false;
    }

    public void editVessel(Vessel v) {
        vessel = v;
        editMode = true;
    }

    public void save() {
        if (editMode) {
            VesselDAO.update(vessel);
        } else {
            VesselDAO.save(vessel);
        }
        loadVessels();
    }

    public void delete(int id) {
        try {
            VesselDAO.delete(id);
            loadVessels();
        } catch (RuntimeException e) {
            javax.faces.context.FacesContext.getCurrentInstance()
                .addMessage(null,
                    new javax.faces.application.FacesMessage(
                        javax.faces.application.FacesMessage.SEVERITY_ERROR,
                        e.getMessage(), null
                    ));
        }
    }
    

    // ================= GETTERS =================

    public List<Vessel> getVessels() {
        return vessels;
    }

    public Vessel getVessel() {
        return vessel;
    }

    public boolean isEditMode() {
        return editMode;
    }
}
