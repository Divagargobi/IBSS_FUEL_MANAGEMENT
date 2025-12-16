package com.ibss.bean;

import com.ibss.dao.ReportDAO;
import com.ibss.model.Vessel;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.List;

@ManagedBean(name = "reportBean")
@RequestScoped
public class ReportBean {

    public List<Vessel> getFuelBalances() {
        return ReportDAO.getFuelBalance();
    }
}
