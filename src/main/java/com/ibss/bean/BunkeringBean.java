package com.ibss.bean;

import com.ibss.dao.BunkeringDAO;
import com.ibss.model.BunkeringEvent;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.List;

@ManagedBean(name = "bunkeringBean")
@RequestScoped
public class BunkeringBean {

    // ✅ REQUIRED FOR DATATABLE
    private List<BunkeringEvent> bunkeringList;

    // ✅ Getter used by XHTML
    public List<BunkeringEvent> getBunkeringList() {
        if (bunkeringList == null) {
            bunkeringList = BunkeringDAO.getAll();
        }
        return bunkeringList;
    }
}
