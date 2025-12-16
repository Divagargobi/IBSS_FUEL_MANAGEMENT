package com.ibss.bean;

import com.ibss.dao.VoyageDAO;
import com.ibss.model.Voyage;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.List;

@ManagedBean(name = "voyageBean")
@RequestScoped
public class VoyageBean {

    private Voyage voyage = new Voyage();

    // ✅ REQUIRED FOR voyageList.xhtml
    private List<Voyage> voyages;

    public VoyageBean() {
        voyages = VoyageDAO.getAll();
    }

    public Voyage getVoyage() {
        return voyage;
    }

    public void setVoyage(Voyage voyage) {
        this.voyage = voyage;
    }

    // ✅ THIS IS WHAT JSF IS LOOKING FOR
    public List<Voyage> getVoyages() {
        return voyages;
    }

    public String save() {
        VoyageDAO.save(voyage);
        return "voyageList?faces-redirect=true";
    }
}
